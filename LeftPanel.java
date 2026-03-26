package exampt2;

import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.border.TitledBorder;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
/**
 * 
 * LeftPanel holds all the GUI components and updates our variables to properly 
 * calculate data and output them visually on our Panel
 * we implement ActionListener,ChangeListener,DocumentListener 
 * to make the buttons properly work 
 * 
 */
public class LeftPanel extends JPanel implements ActionListener,ChangeListener,DocumentListener{

	JPanel p1,p2,p3,title; //we create panel components, each panel will hold 
	//gui components 
	
	JRadioButton men,women; //buttons which will be displayed for user to select gender
	ButtonGroup group; //groups the buttons for men and women
	
	JTextField years,height,weight,activity; // textfields which allow user to input data
	JLabel ageLabel,ageRange,heightLabel,weightLabel,activityLabel;
	JLabel results,titleDesc,desc2,space,space2;
	//labels which display certain data so user can understand it 

	JButton calculate;
	//Button which calculates everything 

	//Layouts to organize the GUI, grid, flow, and box
	GridLayout grid;
	FlowLayout flow;
	BoxLayout box;
	
	BmrModel myModel = new BmrModel("");
	//We create a model so that all the info thats input by the user is able to be 
	//properly calculated
	
	/**
	 * Constructor which initializes and creates every aspect of our Panel,
	 * sets visuals like Borders, the layout for each panel, and adda all components
	 * so that they appear visually
	 * @param model
	 */
	public LeftPanel(BmrModel model) {
		myModel = model;
		box = new BoxLayout(this,BoxLayout.Y_AXIS); //Box layout to properly set up the panels 
		this.setLayout(box); //box layout 
		

		//initializing the Panels, layout, etc  ! 
		title = new JPanel();
		p1 = new JPanel();
		p2 = new JPanel();
		p3 = new JPanel();
		
		//creates and sets up our border so our GUI looks a little cleaner and organized
		title.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(),"| Calculate your BMR |",TitledBorder.CENTER,TitledBorder.TOP));
		p1.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(),"| Age and Gender |",TitledBorder.CENTER,TitledBorder.TOP));
		p2.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(),"| Height | Weight | Activity | ",TitledBorder.CENTER,TitledBorder.TOP));
		p3.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(),"| Results |",TitledBorder.CENTER,TitledBorder.TOP));
		
		
		//----------------------------
		//we create the title, description, and adding them to the panel
		titleDesc = new JLabel("You burn calories even when resting through basic life-sustaining functions like breathing,");
		desc2 = new JLabel("circulation, nutrient processing, and cell production. This is known as basal metabolic rate (BMR).");
		title.add(titleDesc);
		title.add(desc2);
		//----------------------------
		//creates the flow
		flow = new FlowLayout();
		
		//------------------------------
		ageLabel = new JLabel("Age"); 
		//initializes the gaeLabel
		years = new JTextField(2);
		//intiializes the Textfield 
		ageRange = new JLabel("Ages 15 - 80");
		//creates a notice for the age range preference 
		//------------------------------
		men = new JRadioButton("Men");
		//initializes our radio button to showcase men
		women = new JRadioButton("Women");
		//initializes our radio button to showcase women
		group = new ButtonGroup();
		//creates group button
		group.add(men);
		group.add(women);
		//adds the group to men and women so we can only select 1 at a time
		//------------------------------
		
		//creating the text fields and labels for height and weight and activity
		height = new JTextField(5);
		weight = new JTextField(5);
		heightLabel = new JLabel("Height");
		weightLabel = new JLabel("Weight");
		
		activity = new JTextField(5);
		activityLabel = new JLabel("Activity Range");
		//------------------------------
		//creating the button which prints the results after data is collected
		calculate = new JButton("Calculate");
		results = new JLabel("Your BMR is :");
		String resultString = ("" + myModel.calc(myModel.bmrPounds, myModel.bmrInches,myModel.bmrYears, myModel.bmrActivity));
		results.setText(resultString);
		//------------------------------
		space = new JLabel("                   ");
		//------------------------------
		//here we simply setlayout for the panels, add all our components which we 
		//initialized above and displays them on the proper panels
		p1.setLayout(flow);
		p1.add(ageLabel);
		p1.add(years);
		p1.add(ageRange);
		
		p1.add(men);
		p1.add(women);
		
		//adds panel 2
		p2.add(heightLabel);
		p2.add(height);
		
		p2.add(weightLabel);
		p2.add(weight);
		
		p2.add(activityLabel);
		p2.add(activity);
		//------------------------------
		//adds to panel 3 and sets layout
		p3.add(space);
		p3.add(calculate);
		p3.add(results);
		grid = new GridLayout(3,2);
		p2.setLayout(grid);
		
		//sets visibility to true so we see everything, background to white,
		//and adds all the panels which we initialized in our constructor above
		this.setVisible(true);
		this.add(title);
		this.add(p1);
		this.add(p2);
		this.add(p3);
		this.setBackground(Color.white);
		//sets border for our panel
		this.setBorder(BorderFactory.createLineBorder(Color.black));

		
		//adds action listeners to all our buttons which makes them work and
		//properly recieve user inputs and runs calculations..
		//when e is clicked, it does the proper method we created below
		men.addActionListener(e -> maleClicked());
		women.addActionListener(e -> femaleClicked());
		years.addActionListener(e -> ageUpdated());
		height.addActionListener(e -> heightUpdated());
		weight.addActionListener(e -> weightUpdated());
		activity.addActionListener(e -> activityUpdated());
		calculate.addActionListener(e -> calculateButton());
		
	}
	
	/**
	 * when calculate button is clicked, it simply runs the calculation 
	 * and then reveals the results with the proper calculation outputs.
	 * we also run a null checker for activity because it threw errors for being
	 * "null"
	 */
	public void calculateButton() {
		if(myModel.bmrActivity != null) {
			double factor = myModel.factor(myModel.bmrActivity);
		}
		myModel.calc(myModel.bmrPounds, myModel.bmrInches,myModel.bmrYears, myModel.bmrActivity);
		System.out.println(myModel.calc(myModel.bmrPounds, myModel.bmrInches,myModel.bmrYears, myModel.bmrActivity));
		results.setText("Your BMR is : " + myModel.calc(myModel.bmrPounds, myModel.bmrInches,myModel.bmrYears, myModel.bmrActivity));
	}

/**
 * We create an updated info string that recieves user input,
 * we then assign the updated info to the models activity variable
 *
 */
	
	public void activityUpdated() {
		String activityUpdated = activity.getText();
		myModel.bmrActivity = activityUpdated;
		System.out.println(myModel.bmrActivity);//we also print out to verify that its updating
	}
	

/**
 * We create an updated weight string that recieves user input,
 * we then assign the updated info to the models pounds variable
 * we also need to parse the String we create to an integer so that it 
 * is able to properly update the pounds variable
 */

	public void weightUpdated() {
		String weightUpdated = weight.getText();
		myModel.bmrPounds = Integer.parseInt(weightUpdated);
		System.out.println(myModel.bmrPounds);//we also print out to verify that its updating
	}

/**
 * We create an updated height string that recieves user input,
 * we then assign the updated info to the models inches variable
 * we also need to parse the String we create to an integer so that it 
 * is able to properly update the height variable
 */
	public void heightUpdated() {
		String heightUpdated = height.getText();
		myModel.bmrInches = Integer.parseInt(heightUpdated);
		System.out.println(myModel.bmrInches); //we also print out to verify that its updating
	}
	/**
	 * We create an updated info string that recieves user input,
	 * we then assign the updated info to the models year variable
	 * we also need to parse the String we create to an integer so that it 
	 * is able to properly update the years variable
	 * 
	 */
	public void ageUpdated() {
		String updatedInfo = years.getText();
		myModel.bmrYears = Integer.parseInt(updatedInfo);
		System.out.println(myModel.bmrYears); //we also print out to verify that its updating
	}
	/**
	 * Method that simply updates our gender selection to men if 
	 * the radio button "men" is clicked
	 * we also print out to verify that its updating
	 */
	public void maleClicked() {
		if(men.isSelected()) {
			myModel.bmrGender = "Men";
		}
		System.out.println(myModel.bmrGender);
	}
	/**
	 * method that simply updates our gender selection to women if
	 * the radio button "women" is clicked
	 * we also print out to verify that its updating
	 */
	public void femaleClicked() {
		if(women.isSelected()) {
			myModel.bmrGender = "Women";
			
		}
		System.out.println(myModel.bmrGender);
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void insertUpdate(DocumentEvent e) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void removeUpdate(DocumentEvent e) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void changedUpdate(DocumentEvent e) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void stateChanged(ChangeEvent e) {
		// TODO Auto-generated method stub
		
	}
}
