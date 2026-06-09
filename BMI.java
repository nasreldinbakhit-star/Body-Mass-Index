

package vu.bmi;

import java.util.Scanner;
public class BMI {

    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);

        
        System.out.print("Enter weight in BMI: ");
        double bmi = input.nextDouble();

        
        //double bmi = (weight /height);

        System.out.print("Interpretation: ");
        if (bmi < 18.5) {
            System.out.println("Underweight");
        } else if (bmi < 25.0) {
            System.out.println("Normal");
        } else if (bmi < 30.0) {
            System.out.println("Overweight");
        }
        else 
            System.out.println("Obese");
        }

       
    
}
    


