package co.com.ancas.todosapi.restclient;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.client.RestTestClient;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

@WebMvcTest(TodoController.class)//This creates a spring context
public class TodoControllerMockMvcTest {

    @Autowired
    private  MockMvc mockMvc;
    @MockitoBean
    private TodoService todoService;
    private RestTestClient testClient;
    private Todo todo;

    @BeforeEach
    void setUp(){
        testClient = RestTestClient.bindTo(mockMvc).build();
        todo = new Todo(1L,1L,"First ToDo", true);
    }

    @Test
    void testGetAllTodos(){
        //Arange
        when(todoService.getAllTodos()).thenReturn(List.of(todo));
        //Act
        List<Todo> todosFound=testClient.get()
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
}
