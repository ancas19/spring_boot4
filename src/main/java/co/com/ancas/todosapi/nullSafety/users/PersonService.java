package co.com.ancas.todosapi.nullSafety.users;

import jakarta.annotation.Nullable;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PersonService {
    private final List<Person> people = new ArrayList<>();

    public @Nullable Person findPersonByEmail(String email){
        return people.stream().filter(person -> person.email().equals(email)).findFirst().orElse(null);
    }

    @PostConstruct
    void init(){
        for(Long i=0L; i<20L; i++){
            people.add(
                    new Person(
                            i,
                            "name %s".formatted(i),
                            "lastname %s".formatted(i),
                            "user%s@email.com".formatted(i)
                    )
            );
        }
    }
}
