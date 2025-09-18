package testOpencv;

import java.awt.Frame;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Toolkit;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class GraphicsTest {
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//GUI guiObj = new GUI();
	}
	
	class GUI extends Frame{
		int res;//store screen resolution here
		  static final int ds = 72;//default scale, 72 units/inch
		  
		  GUI(){//constructor
		    //Get screen resolution
		    res = Toolkit.getDefaultToolkit().
		                           getScreenResolution();
		 
		    //Set Frame size to four-inches by four-inches
		    this.setSize(res,res);
		    this.setVisible(true);
		    this.setTitle("Copyright 1999, R.G.Baldwin");
		       
		    //Window listener to terminate program.
		    this.addWindowListener(new WindowAdapter(){
		      public void windowClosing(WindowEvent e){
		        System.exit(0);}});
		  }//end constructor
		  
		  public void paint(Graphics g){
			  Graphics2D g2 = (Graphics2D)g;
		  
		  
			  System.out.println("Default Transform");
			  //displayMatrix(g2.getTransform());    

		  }

	}

}
