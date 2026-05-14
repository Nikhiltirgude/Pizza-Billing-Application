package PizzaBilling;

public class RegularPizza {

        private int price;
        private boolean veg;

        private boolean extraCheeseAdded=false;
        private boolean extraToppingAdded=false;
        private boolean takeawayAdded=false;

        private int extraCheesePrice=80;
        private int extraToppingPrice;
        private int takeawayPrice=20;

        private int basePrice;

        public RegularPizza(boolean veg) {
        this.veg = veg;

        if(veg){
            basePrice=300;
            extraToppingPrice=70;
        }
        else{
            basePrice=400;
            extraToppingPrice=120;
        }
        price=basePrice;
        }

        public void addExtraCheese(){
            if(!extraCheeseAdded){
                price+=extraCheesePrice;
                extraCheeseAdded=true;
            }
        }

        public void addExtraToppings(){
            if(!extraToppingAdded){
                price+=extraToppingPrice;
                extraToppingAdded=true;
            }
        }

        public void takeAway(){
            if(!takeawayAdded){
                price+=takeawayPrice;
                takeawayAdded=true;
            }
        }

        public void getBill(){
            System.out.println("Base Price of the Pizza : "+basePrice);

            if(extraCheeseAdded){
                System.out.println("Extra Cheese Added : "+extraCheesePrice);
            }

            if(extraToppingAdded){
                System.out.println("Extra Toppings Added : " +extraToppingPrice);
            }

            if(takeawayAdded){
                System.out.println("PaperBag Added : "+takeawayPrice);
            }

            System.out.println("Total Price : "+price);
        }

}
