package exampt2;

import static org.junit.Assert.*;

import org.junit.Test;

import static org.junit.Assert.*;
import org.junit.Before;
/**
 * here we simply run our JUNIT tests to look for possible bugs, and debug them
 * 
 */
public class BmrModelTest {
    private BmrModel model;

    //scratched previous testing overthought it
    @Test
    public void testCalc() {
    	model = new BmrModel("Men");
    	double result = model.calc(120, 60, 18,"Sedentary");	
    	assertEquals(1649.28,result,0.1);
    }
    
    @Test
    public void testFactor() {
    	model = new BmrModel("Women");
    	double result = model.factor("Light exercise");
    	assertEquals(1.375,result,0.1);
    }
    
 
    
}

