package co.istad.springcoffeehw;

import org.springframework.stereotype.Repository;
import java.util.ArrayList;

@Repository
public class CoffeeRepository {

    private final ArrayList<Coffee> coffees;

    public CoffeeRepository(ArrayList<Coffee> coffees) {
        this.coffees = coffees;
    }

    public ArrayList<Coffee> getAllCoffees() {
        return coffees;
    }
}