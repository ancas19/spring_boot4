package co.com.ancas.todosapi.nullSafety.menu;

import jakarta.annotation.Nullable;

public class Coffee {
    private final String type;
    private final String size;
    @Nullable
    private final String customization;

    public Coffee(String type, String size, @Nullable String customization) {
        this.type = type;
        this.size = size;
        this.customization = customization;
    }

    public String getType() {
        return type;
    }

    public String getSize() {
        return size;
    }

    @Nullable
    public String getCustomization() {
        return customization;
    }
}
