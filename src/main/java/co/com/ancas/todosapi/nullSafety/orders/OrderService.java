package co.com.ancas.todosapi.nullSafety.orders;

import jakarta.annotation.Nullable;

import java.util.Objects;

public class OrderService {
    public Order createOrder(String email, @Nullable  String promoCode){
        sendEmailConfirmation(email);
        if(Objects.nonNull(promoCode))applyDisccount(promoCode);
        return new Order(email,promoCode);
    }

    private void applyDisccount(String promoCode) {
        System.out.printf("Applying discount for promo code: %s%n", promoCode);
    }

    private void sendEmailConfirmation(String email) {
        System.out.printf("Sending email confirmation for email %s%n", email);
    }
}
