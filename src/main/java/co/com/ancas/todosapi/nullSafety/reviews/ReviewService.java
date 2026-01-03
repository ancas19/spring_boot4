package co.com.ancas.todosapi.nullSafety.reviews;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
public class ReviewService {

    //Collections with Nullable Elements
    // List itself is non-null
    // customer might skip some questionss
    public  List<@Nullable String> getResponses(){
        List<@Nullable String> responses = new ArrayList<>();
        responses.add("Excellent Service");
        responses.add(null);
        responses.add("Coffe was too hot");
        responses.add(null);
        responses.add("Would visit again!");
        return responses;
    }


    public int calculateResponseRate(List<@Nullable String> responses){
        Long answered = responses.stream()
                .filter(Objects::nonNull)
                .count();
        return (int) ((answered*100)/responses.size());
    }
}
