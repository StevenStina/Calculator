package ie.atu;

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {

        //Prompt the user for a second number
        //Display the total to the screen
        Scanner scan1 = new Scanner(System.in);
        //Please enter first number
        System.out.println("Please enter a number: ");
        double firstNum = scan1.nextDouble();
        System.out.println("You entered " + firstNum);

        //Please enter a second number
        System.out.println("Please enter a second number: ");
        double secondNum = scan1.nextDouble();
        System.out.println("You entered " + secondNum);

        System.out.println("Please enter an operation (add,subtract,multiply,divide): ");
        String operation = scan1.next();
        double result= switch (operation) {
            case "add" -> {
                yield firstNum + secondNum;
            }
            case "subtract" -> {
                yield firstNum - secondNum;
            }
            case "multiply" -> {
                yield firstNum * secondNum;
            }
            case"divide" -> {
                if(secondNum == 0){
                    System.out.println("You can not divide by zero");
                }
                yield firstNum / secondNum;
            }

            default -> {
                System.out.println("Invalid operation");
                yield 0; //yield in default case
            }
        };
        System.out.println("Result " + result);
    }
}