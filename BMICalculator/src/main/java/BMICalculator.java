/****************************************************************
 * 6 September 2025
 * BMI calculator
 * By Sabelo Mojapelo
 */
import java.util.Scanner;

public class BMICalculator {

    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in); //create new scanner with the name input
        System.out.print("Would you like to calculate your BMI using kilograms or pounds? \"type pounds/kilograms\": ");
        String choice = input.next();
        
        if (choice.equalsIgnoreCase("kilograms")) {
            
            System.out.print("Enter weight in kilograms: ");
            double weight = input.nextDouble();
            System.out.print("Enter height in metres: ");
            double height = input.nextDouble();
            double BMI = ((weight)/(height*height));
            System.out.printf("Your BMI is, %.2f%n", BMI);
            
            if (BMI > 30) {
                System.out.print("You are obese!");
            } else if (BMI > 25) {
                System.out.print("You are overweight!");
            } else if (BMI > 18.5){
                System.out.print("Your weight BMI is in the normal range!");
            } else
                System.out.print("You are underwieght!");
            
        } else if (choice.equalsIgnoreCase("pounds")) {
            
            System.out.print("Enter weight in pounds: ");
            double weight = input.nextInt();
            System.out.print("Enter height in inches: ");
            double height = input.nextInt();
            double BMI = ((weight * 703)/(height*height));
            System.out.printf("Your BMI is, %.2f%n", BMI);
            
            if (BMI > 30) {
                System.out.print("You are obese!");
            } else if (BMI > 25) {
                System.out.print("You are overweight!");
            } else if (BMI > 18.5){
                System.out.print("Your weight BMI is in the normal range!");
            } else
                System.out.print("You are underwieght!");
        } else
            System.out.print("Error please restart the program and retype your input");
        
        
    }
}
