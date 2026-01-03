package co.com.ancas.todosapi.nullSafety.users;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Objects;

@RestController
@RequestMapping("/api/people")
public class PersonController {
    private final PersonService personService;

    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    @GetMapping("/find-by-email")
    public Person findPersonByEmail(@RequestParam String email){
        Person personFound=this.personService.findPersonByEmail(email);
        if(Objects.nonNull(personFound) &&  "10".contains(personFound.firstName())){
            System.out.println("Person 10 is here let's get this man an Iced Latte");
        }
        return personFound;
    }
}
