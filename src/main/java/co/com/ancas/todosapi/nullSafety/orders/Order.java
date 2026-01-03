package co.com.ancas.todosapi.nullSafety.orders;

import jakarta.annotation.Nullable;

public record Order(
        String email,
        @Nullable
        String promoCode
) {
}
