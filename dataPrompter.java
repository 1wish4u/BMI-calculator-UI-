package exampt2;

import java.util.Scanner;
/**
 * a very simple class which prompts the user with multiple questions printed
 * on console and recieves the users console input .
 */
public class dataPrompter {
	String gender,activity; //Holds the gender and activity
	int pounds,inches,years; //holds the users pounds,inches, and years
	Scanner scanner; //holds scanner to recieve input
	/**
	 * simply a bunch of console prints that asks the user for information
	 * updates the values we use to do calculations in BMRModel with 
	 * the users console Input
	 */
	public dataPrompter() {
		scanner = new Scanner(System.in);
		System.out.println("What is your weight in lbs?");
        pounds = scanner.nextInt();

        System.out.println("What is your Height in inches?");
      
        inches = scanner.nextInt();

        System.out.println("What is your age?");
  
        years = scanner.nextInt();
        
        scanner.nextLine();
        System.out.println("What is your gender? (Men/Women)");
   
        gender = scanner.nextLine();
        
        System.out.println("What's your activity level?");
        System.out.println("Sedentary = 1.2, Light exercise = 1.375, Moderate Exercise = 1.55, Intense Exercise = 1.725");
        activity = scanner.nextLine();
	}
}
