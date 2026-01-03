package co.com.ancas.todosapi.restclient;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.test.web.servlet.client.RestTestClient;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TodoControllerTest {

  @Mock
  private TodoService todoService;
  private RestTestClient client;
  private Todo todo;

    @BeforeEach
    void setUp(){
            client  = RestTestClient.bindToController(new TodoController(todoService)).build();
            todo = new Todo(1L,1L,"First ToDo", true);
    }

    @Test
    void testGetAllTodos(){
        //Arange
        when(todoService.getAllTodos()).thenReturn(List.of(todo));
        //Act
        List<Todo> todosFound=client.get()
                .uri("/todos")
                .exchange()
                .expectStatus()
                .isOk()
                .expectBody(new ParameterizedTypeReference<List<Todo>>() {})
                .returnResult()
                .getResponseBody();
        //Assert
        assertNotNull(todosFound);
        assertEquals(1, todosFound.size());
        assertEquals("First ToDo",todosFound.get(0).title());

    }


    @Test
    void testGetTodoById(){
        //Arrange
        when(todoService.getTodoById(anyLong())).thenReturn(todo);
        //Act
        Todo todoFound = client
                .get()
                .uri("/todos/1")
                .exchange()
                .expectStatus()
                .isOk()
                .expectBody(Todo.class)
                .isEqualTo(todo)
                .returnResult()
                .getResponseBody();
        //Assert
        assertNotNull(todoFound);
        assertEquals(1L,todoFound.id());
        assertTrue(todoFound.completed());
    }
}