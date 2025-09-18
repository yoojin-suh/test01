package UI;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.Toolkit;
import java.awt.dnd.MouseDragGestureRecognizer;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import Const.Const;

public class RootFrame extends JFrame {

	private JPanel contentPane;
	private static RootFrame rootFrame;
	
	public static RootFrame getInstance(){
		if(rootFrame == null){
			rootFrame = new RootFrame();
		}
		return rootFrame;
	}

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					getInstance().setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public RootFrame() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.getContentPane().setBackground(Color.BLACK);
		//프레임
    	setUndecorated(true);
    	
    	Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    	Const.screenWidth = (int)screenSize.getWidth();
    	Const.screenHeight = (int)screenSize.getHeight();
    	
    	setBounds(0,0,(int)Const.screenWidth,(int)Const.screenHeight);//임시

		change(new MHomePanel());
		System.out.println("main Gui start");
	}
	
	public void change(JPanel panel){
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					getContentPane().removeAll();
					getContentPane().add(panel);
					
					repaint();
			        revalidate();
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

}
