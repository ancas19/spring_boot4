package co.com.ancas.todosapi.restclient;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class TraditionalTodoService {
    private final RestClient restClient;

    public TraditionalTodoService(RestClient.Builder builder) {
        this.restClient = builder.baseUrl("https://jsonplaceholder.typicode.com").build();
    }

    public List<Todo> getAllTodos(){
        return restClient.get()
                .uri("/todos")
                .retrieve()
                .body(new ParameterizedTypeReference<List<Todo>>() {});
    }

    public Todo getTodoById(Long id){
        return restClient.get()
                .uri("/todos/{id}", id)
                .retrieve()
                .body(new ParameterizedTypeReference<Todo>() {});
    }

    public List<Todo> getTodosByUserId(Long userId){
        return restClient.get()
                .uri("/todos?userId={userId}", userId)
                .retrieve()
                .body(new ParameterizedTypeReference<List<Todo>>() {});
    }

    public Todo createTodo(Todo todo){
        return restClient.post()
                .uri("/todo")
                .contentType(MediaType.APPLICATION_JSON)
                .body(todo)
                .retrieve()
                .body(new ParameterizedTypeReference<Todo>() {});

    }
}
