package co.com.ancas.todosapi.jackson3;

import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Component;
import tools.jackson.core.JacksonException;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {
    private static final Logger log= LoggerFactory.getLogger(DataLoader.class);
    private static final String DONUTS_JSON_PATH="classpath:/data/donuts-menu.json";
    private final JsonMapper jsonMapper;
    private final ResourceLoader resourceLoader;
    private List<Donut> donuts;
    public DataLoader(JsonMapper jsonMapper, ResourceLoader resourceLoader) {
        this.jsonMapper = jsonMapper;
        this.resourceLoader = resourceLoader;
    }

    @Override
    public void run(String... args) throws Exception {
        log.info("Loading Donuts \uD83C\uDF69");
        try{
            Resource resource= resourceLoader.getResource(DONUTS_JSON_PATH);
            if(!resource.exists()){
                log.error("File not Found {}", DONUTS_JSON_PATH);
                return;
            }
            donuts=jsonMapper.readValue(resource.getInputStream(), new TypeReference<List<Donut>>() {});
            donuts.forEach(donut -> log.info("{}",donut));
            validateSerialization(donuts);
        }catch (Exception exception){
            log.error("Error loading donuts {} {}", exception.getMessage(), exception.getStackTrace());
        }
    }

    private void validateSerialization(List<Donut> donuts) {
        try{
            String donut=jsonMapper.writeValueAsString(donuts.getFirst());
            log.info("Serialized Donut: {}", donut);
        }catch (Exception exception ){
            log.error("Error serialization donut {}", exception.getMessage() );
        }
    }


    public @Nullable List<Donut> getDonuts(){
        return donuts;
    }
}
