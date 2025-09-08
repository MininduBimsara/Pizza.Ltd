import Pizza.*;
import PizzaFactory.PizzaFactory;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        int pieces;
        int totalPieces = 0;

        System.out.println("Hello and welcome to  Pizza Ltd\n!");

        Scanner sc = new Scanner(System.in);

        System.out.println("Please enter the no. of people in the group");
        int people = sc.nextInt();

        System.out.println("Please enter How many pieces each person will eat (ex: person1 : 2 pieces, person2 : 3 pieces etc..)");

        for (int i = people; i > 0; i--) {

            System.out.print("Person " + (people - i + 1) + " : \n");
            pieces = sc.nextInt();

            if (pieces <= 0) {
                System.out.println("Invalid input, please enter a positive number");
                i--;
                continue;
            }

            totalPieces += pieces;
        }


        PizzaFactory pizzaFactory = new PizzaFactory();
        Pizza pizza = pizzaFactory.createPizza(totalPieces);

    }

}
