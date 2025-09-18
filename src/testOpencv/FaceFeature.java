package testOpencv;

import java.awt.Color;
import java.awt.Container;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Panel;
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import Const.Const;
import FaceItem.EyeItem;
import FaceItem.EyebrowItem;
import FaceItem.MouthItem;
import FaceItem.NoseItem;
import FaceItem.OutlineItem;
import FaceItem.XYItem;

public class FaceFeature {

	public FaceFeature(){

	}

	public void getFeature(){

		JFrame frm = new JFrame("faceFeature");

		ImageIcon ic  = new ImageIcon(Const.faceCapture+"face.jpg");
		JPanel background = new JPanel(){
			public void paintComponent(Graphics g) {
				// Approach 1: Dispaly image at at full size
				g.drawImage(toBufferedImage(ic.getImage()), 0, 0, null);
				g.setColor(Color.GREEN);
				// Approach 2: Scale image to size of component
				// Dimension d = getSize();
				// g.drawImage(icon.getImage(), 0, 0, d.width, d.height, null);
				// Approach 3: Fix the image position in the scroll pane
				// Point p = scrollPane.getViewport().getViewPosition();
				// g.drawImage(icon.getImage(), p.x, p.y, null);
				ArrayList<XYItem> mouthList = MouthItem.getInstance().getAll();
				for(int i = 0 ; i< mouthList.size();i++){
					g.drawRect(mouthList.get(i).x-1, mouthList.get(i).y-1, 2, 2);
				}
				ArrayList<XYItem> contourList = OutlineItem.getInstance().getAll();
				for(int i = 0 ; i< contourList.size();i++){
					g.drawRect(contourList.get(i).x-1, contourList.get(i).y-1, 2, 2);
				}
				ArrayList<XYItem> eyebrowList = EyebrowItem.getInstance().getAll();
				for(int i = 0 ; i< eyebrowList.size();i++){
					g.drawRect(eyebrowList.get(i).x-1, eyebrowList.get(i).y-1, 2, 2);
				}
				ArrayList<XYItem> eyeList = EyeItem.getInstance().getAll();
				for(int i = 0 ; i< eyeList.size();i++){
					g.drawRect(eyeList.get(i).x-1, eyeList.get(i).y-1, 2, 2);
				}
				ArrayList<XYItem> noseList = NoseItem.getInstance().getAll();
				for(int i = 0 ; i< noseList.size();i++){
					g.drawRect(noseList.get(i).x-1, noseList.get(i).y-1, 2, 2);
				}
				setOpaque(false); //그림을 표시하게 설정,투명하게 조절
				super.paintComponent(g);
				g.dispose();
				repaint();
			}
		};
		
//		BufferedImage image = new BufferedImage(
//				ic.getIconWidth(),  ic.getIconHeight(), BufferedImage.TYPE_INT_RGB);
//	        Graphics g = image.getGraphics();
//	        g.drawImage(toBufferedImage(ic.getImage()), 0, 0, null);
//	        g.dispose();
//	        
//	        
//		try {
//			ImageIO.write( image, "jpg", new File(Const.faceCapture+"face1.jpg"));
//		} catch (IOException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
		
		frm.setContentPane(background);
		frm.setVisible(true);
		frm.setBounds(0, 0, ic.getIconWidth(), ic.getIconHeight());
		frm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);



	}
	
	public static BufferedImage toBufferedImage(Image img)
	{
	    if (img instanceof BufferedImage)
	    {
	        return (BufferedImage) img;
	    }

	    // Create a buffered image with transparency
	    BufferedImage bimage = new BufferedImage(img.getWidth(null), img.getHeight(null), BufferedImage.TYPE_INT_ARGB);

	    // Draw the image on to the buffered image
	    Graphics2D bGr = bimage.createGraphics();
	    bGr.drawImage(img, 0, 0, null);
	    bGr.dispose();

	    // Return the buffered image
	    return bimage;
	}

	private void getPicture(){

	}
}
