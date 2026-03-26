package exampt2;

import java.util.Scanner;
/**
 * here we display everything we need for the GUI and calculation class to run 
 * properly
 */
public class Main {

	BmrModel model;//holds our model
	
	Scanner scanner;//holds scanner to recieve info
    public static void main(String[] args) {
    	Scanner scanner = new Scanner(System.in); //creates scanner
    	BmrIndexFrame frame = new BmrIndexFrame(); //creates a new frame
    	
    	dataPrompter prompter = new dataPrompter(); //creates a prompter that
    	//asks the user for info via console, not necessary for the GUI 
  
        BmrModel model = new BmrModel(prompter.gender); 
        //object we use to hold all the values necessary to calculate BMR, as well as
        //the methods that calculate our BMR 
       
//      System.out.println("Your Basal Metabolic Rate (BMR) is: " + model.calc(prompter.pounds, prompter.inches, prompter.years, prompter.activity));
    }

}
