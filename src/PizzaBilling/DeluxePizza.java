package PizzaBilling;

public class DeluxePizza extends RegularPizza {

    public DeluxePizza(boolean veg){
        super(veg);

        addExtraCheese();
        addExtraToppings();
    }
}
