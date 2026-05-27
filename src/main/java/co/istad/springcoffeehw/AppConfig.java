package co.istad.springcoffeehw;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.ArrayList;

@Configuration
public class AppConfig {

    @Bean("coffee1")
    public Coffee coffee1() {
        return new Coffee("C001", "Espresso", 2.50, true);
    }

    @Bean("coffee2")
    public Coffee coffee2() {
        return new Coffee("C002", "Latte", 3.50, true);
    }

    @Bean("coffee3")
    public Coffee coffee3() {
        return new Coffee("C003", "Cold Brew", 4.00, false);
    }

    @Bean
    public ArrayList<Coffee> coffeeList(Coffee coffee1, Coffee coffee2, Coffee coffee3) {
        ArrayList<Coffee> list = new ArrayList<>();
        list.add(coffee1);
        list.add(coffee2);
        list.add(coffee3);
        return list;
    }
}