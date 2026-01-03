package co.com.ancas.todosapi.nullSafety.menu;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

@Service
public class MenuService {
    //Arrays with Null Safety

    public String[] getMenuCategories(){
        return new String[]{"Coffe", "Tea", "Pasteries"};
    }

    // Array that can contain nulls
    public @Nullable String[] getDailySpecials(){
        return new @Nullable String[]{
                "Pumpkin Spice Latte",
                null,
                "Blueberry Muffin",
                null,
                "happy Hour: 50% off pastries"
        };
    }

    //Alternative: Special menu items with possible gaps
    public @Nullable String[] getSeasonalMenuItems(){
        return new @Nullable String[]{
                "Summer Berry Smoothie",
                null,
                "Autumn Harvest Salad",
                null,
                "Winter Spice Chai"
        };
    }
}
