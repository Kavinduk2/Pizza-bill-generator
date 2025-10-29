//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    
        

        Scanner scanner = new Scanner(System.in);
        boolean isRunning = true;
        while(isRunning){
            System.out.println("1.Normal pizza\n2.Deluxe pizza\nWhat kind of pizza do you want(Enter the number(1/2)) : ");
            int choice = scanner.nextInt();
            if(choice == 1){
                System.out.println("1.Veg pizza\n 2.Non veg pizza \nDo you want veg or non veg : ");
                int vegChoice = scanner.nextInt();
                if (vegChoice == 1){
                    Pizza pz = new Pizza(false);
                    System.out.println("Do you want to add extra cheese(Enter 1 if Yes,If not Enter 2) : ");
                    int extraCheeseChoice = scanner.nextInt();
                    if(extraCheeseChoice == 1 ){
                        pz.addExtraCheese();
                    }else if(extraCheeseChoice == 2){
                        System.out.println("No Extra Cheese added.");
                    }else{
                        System.out.println("Wrong choice");
                    }
                    System.out.println("Do you want to add extra toppings(Enter 1 if Yes,If not Enter 2) : ");
                    int extraToppingsChoice = scanner.nextInt();
                    if(extraToppingsChoice == 1 ){
                        pz.addExtraToppings();
                    }else if(extraToppingsChoice == 2){
                        System.out.println("No Extra Cheese added.");
                    }else{
                        System.out.println("Wrong choice");
                    }
                    System.out.println("Do you want to Take away(Enter 1 if Yes,If not Enter 2) : ");
                    int takeAwayChoice = scanner.nextInt();
                    if(takeAwayChoice == 1 ){
                        pz.takeAway();
                        pz.printBill();
                    }else if(takeAwayChoice == 2){
                        pz.printBill();
                    }else{
                        System.out.println("Wrong choice");
                    }
                } else if (vegChoice == 2){
                    Pizza pz = new Pizza(true);
                    System.out.println("Do you want to add extra cheese(Enter 1 if Yes,If not Enter 2) : ");
                    int extraCheeseChoice = scanner.nextInt();
                    if(extraCheeseChoice == 1 ){
                        pz.addExtraCheese();
                    }else if(extraCheeseChoice == 2){
                        System.out.println("No Extra Cheese added.");
                    }else{
                        System.out.println("Wrong choice");
                    }
                    System.out.println("Do you want to add extra toppings(Enter 1 if Yes,If not Enter 2) : ");
                    int extraToppingsChoice = scanner.nextInt();
                    if(extraToppingsChoice == 1 ){
                        pz.addExtraToppings();
                    }else if(extraToppingsChoice == 2){
                        System.out.println("No Extra Cheese added.");
                    }else{
                        System.out.println("Wrong choice");
                    }
                    System.out.println("Do you want to Take away(Enter 1 if Yes,If not Enter 2) : ");
                    int takeAwayChoice = scanner.nextInt();
                    if(takeAwayChoice == 1 ){
                        pz.takeAway();
                        pz.printBill();
                    }else if(takeAwayChoice == 2){
                        pz.printBill();
                    }else{
                        System.out.println("Wrong choice");
                    }
                } else{
                    System.out.println("Wrong choice");
                }
            }
            else if (choice == 2){
                System.out.println("1.Veg pizza \n2.Non veg pizza \nDo you want veg or non veg (1 for veg 2 for Non veg) : ");
                int vegChoice = scanner.nextInt();
                if (vegChoice == 1){
                    DeluxePizza dp = new DeluxePizza(false);
                    System.out.println("Do you want to Take away(Enter 1 if Yes,If not Enter 2) : ");
                    int takeAwayChoice = scanner.nextInt();
                    if(takeAwayChoice == 1 ){
                        dp.takeAway();
                        dp.printBill();
                    }else if(takeAwayChoice == 2){
                        dp.printBill();
                    }else{
                        System.out.println("Wrong choice");
                    }
                }else if (vegChoice == 2){
                    DeluxePizza dp = new DeluxePizza(true);
                    System.out.println("Do you want to Take away(Enter 1 if Yes,If not Enter 2) : ");
                    int takeAwayChoice = scanner.nextInt();
                    if(takeAwayChoice == 1 ){
                        dp.takeAway();
                        dp.printBill();
                    }else if(takeAwayChoice == 2){
                        dp.printBill();
                    }else{
                        System.out.println("Wrong choice!");
                    }
                }    
                else{
                    System.out.println("Wrong choice!");
                }
            }
        


        
        
        }
    }
}
