package PizzaBilling;

public class Cafe {
    public static void main(String[] args) {

        //Regular Veg pizza

        RegularPizza p1=new RegularPizza(true);
        p1.addExtraCheese();
        p1.addExtraToppings();
        p1.takeAway();

        p1.getBill();

        System.out.println();

        //Deluxe Non-veg Pizza
        DeluxePizza p2=new DeluxePizza(false);
        p2.getBill();
    }
}