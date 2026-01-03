package co.com.ancas.todosapi.restclient;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.test.web.servlet.client.RestTestClient;
import org.springframework.web.context.WebApplicationContext;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@SpringBootTest
public class TodoControllerContextTest {
    @Autowired
    private WebApplicationContext webApplicationContext;
    @Autowired
    private TodoService todoService;
    private RestTestClient restTestClient;

    @BeforeEach
    void setUp(WebApplicationContext context){
        restTestClient = RestTestClient.bindToApplicationContext(context).build();
    }

    @Test
    void testGetAllTodos(){
        List<Todo> todosFound=restTestClient.get()
                .uri("/todos")
                .exchange()
                .expectStatus()
                .isOk()
                .expectBody(new ParameterizedTypeReference<List<Todo>>() {})
                .returnResult()
                .getResponseBody();
        //Assert
        System.out.print(todosFound);
        assertNotNull(todosFound);
        assertTrue(todosFound.size()>1);

    }
}
