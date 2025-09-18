package UI;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferByte;

import javax.imageio.ImageIO;
import javax.swing.JPanel;

import org.opencv.core.Core;
import org.opencv.core.Mat;
import org.opencv.core.Size;
import org.opencv.imgproc.Imgproc;
import org.opencv.videoio.VideoCapture;
import org.opencv.videoio.Videoio;

import Const.Const;

public class ShowCamera extends Thread{
	
	static {
		System.loadLibrary(Core.NATIVE_LIBRARY_NAME);
	}
	
	private Mat image;
	private rCameraPanel frame;
	private VideoCapture cap;
	public ShowCamera(rCameraPanel rcp) {
		
		cap = new VideoCapture(0); // video capture from default cam
		if(!cap.isOpened())
		{
			System.exit(-1);
		}
		image= new Mat();
		cap.set(Videoio.CAP_PROP_FRAME_WIDTH, Const.resX); 
		cap.set(Videoio.CAP_PROP_FRAME_HEIGHT, Const.resY);
		frame = rcp;
	}
	
	public Mat getCapture()
	{
		Mat temp = new Mat();
		temp = image.clone();
		Core.flip(image, temp, 1);
		return temp;
	}
	
	@Override
	public void run() {
		System.out.println("webcam start");
		while(!Thread.currentThread().interrupted())
		{
			cap.read(image);
			if(!image.empty())
			{
				Mat temp = new Mat();
				temp = image.clone();
				Core.flip(image, temp, 1);
				Mat temp1 = new Mat();
				double rate = (double)frame.getWidth()/(double)Const.webCamWidth;
				Imgproc.resize(temp, temp1, new Size(frame.getWidth(),((int)(Const.webCamHeight*rate))));
				frame.render(temp1);
			}
			else
			{
				System.out.println("No captured frame -- camera disconnected");
			}
		}
		cap.release();
		
	}

}
