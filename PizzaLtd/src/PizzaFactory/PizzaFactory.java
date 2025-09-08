package PizzaFactory;

import Pizza.*;

public class PizzaFactory {
    public static Pizza createPizza(int totalPieces) {

        Pizza pizza = null;
        if(totalPieces<=4){

             pizza = new LittlePizza("5 inch",3,4);
            System.out.println("For the Lowest cost Order a "+pizza.getName()+" pizza for $"+pizza.getPrice());
        }
        else if(totalPieces<=6){

             pizza = new SmallPizza("7 inch",5,6);
            System.out.println("For the Lowest cost Order a "+pizza.getName()+" pizza for $"+pizza.getPrice());
        }
        else if(totalPieces<=10){

             pizza = new MediumPizza("10 inch",8,10);
            System.out.println("For the Lowest cost Order a "+pizza.getName()+" pizza for $"+pizza.getPrice());
        }
        else if(totalPieces<=15){

             pizza = new LargePizza("15 inch",12,15);
            System.out.println("For the Lowest cost Order a "+pizza.getName()+" pizza for $"+pizza.getPrice());
        }
        else if(totalPieces<=24){

             pizza = new ExtraLargePizza("24 inch",18,24);
            System.out.println("For the Lowest cost Order a "+pizza.getName()+" pizza for $"+pizza.getPrice());
        }

        return pizza;
    }


}
