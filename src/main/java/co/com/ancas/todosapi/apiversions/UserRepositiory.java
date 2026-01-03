package co.com.ancas.todosapi.apiversions;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UserRepositiory {
    private final List<User> users = new ArrayList<>();

    @PostConstruct
    public void init() {
        for (int i = 1; i <= 20; i++) {
            users.add(new User(
                    (long) i,
                    "User %s".formatted(i),
                    "user%s@example.com".formatted(i),
                    "user%s.com.co".formatted(i)
            ));
        }
    }

    public List<User> findAl(){
        return users;
    }

    public User findById(Long id){
        return users.stream().filter(user -> user.id().equals(id)).findFirst().orElse(null);
    }

}
