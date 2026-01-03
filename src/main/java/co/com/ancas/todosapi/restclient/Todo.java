package co.com.ancas.todosapi.restclient;

public record Todo(
        Long id,
        Long userId,
        String title,
        Boolean completed
) {
}
