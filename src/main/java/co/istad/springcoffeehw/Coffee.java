package co.istad.springcoffeehw;

import lombok.*;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Coffee {
    private String code;
    private String name;
    private double price;
    private boolean isAvailable;
}