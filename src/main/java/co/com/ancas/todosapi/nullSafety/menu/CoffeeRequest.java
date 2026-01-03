package co.com.ancas.todosapi.nullSafety.menu;

import jakarta.annotation.Nullable;

public record CoffeeRequest(
        String email,
        String coffeeType,
        String size,
        @Nullable String milk,
        @Nullable String syrup
) {
    public CoffeeRequest{
        if(email.isEmpty()){
            throw new IllegalArgumentException("Email is required");
        }

        if(coffeeType.isEmpty()){
            throw new IllegalArgumentException("Coffe type is required");
        }
    }
}
