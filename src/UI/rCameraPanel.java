package UI;

import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Insets;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferByte;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;

import org.opencv.core.Mat;

public class rCameraPanel extends JPanel {
	
	MyCamPanel panel;
	public rCameraPanel() {
		setLayout(null);
		//setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		panel = new MyCamPanel();
		add(panel);
		
		setVisible(true);
		System.out.println("camera frame start");
	}
	
	public void render(Mat image)
	{
		Image i = toBufferedImage(image);
		panel.setImage(i);
		panel.repaint();
	}
	
	public static Image toBufferedImage(Mat m) {
		int type = BufferedImage.TYPE_BYTE_GRAY;
		if(m.channels() > 1)
		{
			type = BufferedImage.TYPE_3BYTE_BGR;
		}
		
		int bufferSize = m.channels()*m.cols()*m.rows();
		byte [] b=new byte[bufferSize];
		m.get(0, 0,b);
		BufferedImage image = new BufferedImage(m.cols(), m.rows(), type);
		final byte[] targetPixels = ((DataBufferByte)image.getRaster().getDataBuffer()).getData();
		System.arraycopy(b, 0, targetPixels, 0,b.length);
		return image;
	}

}
