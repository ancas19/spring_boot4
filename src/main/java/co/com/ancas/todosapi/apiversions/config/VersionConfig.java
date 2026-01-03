package co.com.ancas.todosapi.apiversions.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ApiVersionConfigurer;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class VersionConfig implements WebMvcConfigurer {


    /**
     * path-segmant /v1/users
     * request header
     * query param
     * medya type param
     * @param configurer
     */
    @Override
    public void configureApiVersioning(ApiVersionConfigurer configurer) {
        configurer.addSupportedVersions("1.0","2.0","3.0","1.1")
                .setDefaultVersion("1.0")
                //.usePathSegment(1)
                .useRequestHeader("X-API-Version")
                .setVersionParser(new CustomApiVersionParser());
    }

}
