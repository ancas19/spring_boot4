package co.com.ancas.todosapi.apiversions;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class UserController {
    private final UserRepositiory userRepositiory;
    private final UserMapper userMapper;

    public UserController(UserRepositiory userRepositiory, UserMapper userMapper) {
        this.userRepositiory = userRepositiory;
        this.userMapper = userMapper;
    }


    @GetMapping(value = "/{version}/users", version = "1.0")
    public List<UserDTOV1> getAll(){
       return userRepositiory.findAl()
               .stream()
               .map(this.userMapper::toUserDTOV1)
               .toList();
    }

    @GetMapping(value = "/users", version = "1.1")
    public List<UserDTOV1> finsAllUsers1_1(){
        return userRepositiory.findAl()
                .stream()
                .map(this.userMapper::toUserDTOV1)
                .toList();
    }

    @GetMapping(value = "/{version}/users", version = "2.0")
    public List<UserDTOV2> getAllV2(){
        return userRepositiory.findAl()
                .stream()
                .map(this.userMapper::toUserDTOV2)
                .toList();
    }



}
