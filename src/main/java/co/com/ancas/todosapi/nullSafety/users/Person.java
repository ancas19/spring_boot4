package co.com.ancas.todosapi.nullSafety.users;

public record Person(
        Long id,
        String firstName,
        String lastName,
        String email
) {
}
