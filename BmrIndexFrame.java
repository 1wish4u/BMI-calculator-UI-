package exampt2;

import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.swing.JFrame;
/**
 * The frame which holds our leftPanel that displays all its gui components
 * we initialize the widht,height at a single point of maintence 
 */
public class BmrIndexFrame extends JFrame{

final int WIDTH = 700;
final int HEIGHT = 370;

LeftPanel panel; //holds panel
BmrModel model; //holds model

/**
 * here we create the JFrame, and add the panel to properly display it 
 * alongside assign the borderLayout so that it is centered properly
 */
	public BmrIndexFrame() {
		super("Basal Metabolic Rate Calculator ");
		//we initialize the model
		this.model =  new BmrModel("");
		panel = new LeftPanel(model);
		//creates and assigns the border to the JFrame
		BorderLayout border = new BorderLayout();
		this.setLayout(border);
		//assigns it to the center
		this.add(panel,BorderLayout.CENTER);
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setVisible(true); //sets visibility
		this.setPreferredSize(new Dimension(WIDTH,HEIGHT)); //sets size
		
		this.pack();
	
	}
}
