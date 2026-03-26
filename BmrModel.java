package exampt2;

import java.util.Scanner;

import java.util.Scanner;
/**
 * 
 * the BMR model holds all values and methods we need to properly calculate the BMR
 * holds all values we use to do such calculation 
 * 
 */
public class BmrModel {
   String bmrGender,bmrActivity; //holds our gender and activity, which is updated by user
   int bmrPounds,bmrInches,bmrYears; //pounds,inches,years which are updated by user
   /**
    * Constructor for the BmrModel here we initialize the Gender to equal the
    * parameter and nothing more.
    * @param genderStr
    */
    public BmrModel(String genderStr) {
        this.bmrGender = genderStr;
    }
    /**
     * The factor method returns a double "Factor"
     * the purpose of this method is to simply reflect factor with 
     * the proper value that it needs, so sedentary = 1.2; etc..
     * @param activity
     * @return
     */
    public double factor(String activity) {
    	double factor = 0;
    	if(activity != null) {
    		if (activity.equals("Sedentary")) {
                factor = 1.2;
            } else if (activity.equals("Light exercise")) {
                factor = 1.375;
            } else if (activity.equals("Moderate Exercise")) {
                factor = 1.55;
            } else if (activity.equals("Intense Exercise")) {
                factor = 1.725;
            }
    	}
		return factor;
    }
    /**
     * The calculator method returns a double "finalBMR" 
     * we begin a if loop that determines if the user selection is Men 
     * or female, then we calculate the pBMR, which is later multiplied by the 
     * properly reflected factor that is calculated by the factor method. 
     * @param pounds 
     * @param inches
     * @param years
     * @param activity
     * @return
     */
    public double calc(int pounds, int inches, int years, String activity) {
    	double finalBMR = 0;
    	double pBMR = 0;
        if (bmrGender.equals("Men")) {
            pBMR = 655 + (4.35 * pounds) + (4.7 * inches) - (4.7 * years);
        } else if (bmrGender.equals("Women")) {
            pBMR = 66 + (6.23 * pounds) + (12.7 * inches) - (6.8 * years);
        }
        finalBMR = pBMR * this.factor(activity);
        return finalBMR; 
    }
    
    //Getters and setters
    
	public String getGender() {
		return bmrGender;
	}

	public void setGender(String gender) {
		this.bmrGender = gender;
	}
}
