package UI;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;

import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

public class MyCamPanel extends JPanel {

	
	private Image img;
	
	public MyCamPanel() {
		setBorder(new LineBorder(Color.WHITE,2));
		

//		setBorder(new EmptyBorder(200,0,0,0));
	}
	public void setImage(Image img)
	{
		this.img = img;
		Dimension size = new Dimension(img.getWidth(null), img.getHeight(null));
		setPreferredSize(size);
		setMinimumSize(size);
		setMaximumSize(size);
		setSize(size);
		setLayout(null);
	}
	
	@Override
	public void paintComponent(Graphics g)
	{
		g.drawImage(img,0,0,null);
		
	}
	
}
