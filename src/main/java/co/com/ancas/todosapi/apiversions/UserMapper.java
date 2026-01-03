package co.com.ancas.todosapi.apiversions;

import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    // Convert User entity to UserDTOV1
    public UserDTOV1 toUserDTOV1(User user) {
        if (user == null) {
            return null;
        }
        return new UserDTOV1(
                user.id(),
                user.name(),
                user.email(),
                user.website()
        );
    }

    // Convert User entity to UserDTOV2
    public UserDTOV2 toUserDTOV2(User user) {
        if (user == null) {
            return null;
        }
        String firstName = "";
        String lastName = "";

        if (user.name() != null && !user.name().isEmpty()) {
            String[] nameParts = user.name().trim().split("\\s+", 2);
            firstName = nameParts[0];
            if (nameParts.length > 1) {
                lastName = nameParts[1];
            }
        }

        return new UserDTOV2(
                user.id(),
                firstName,
                lastName,
                user.email()
        );
    }


}
