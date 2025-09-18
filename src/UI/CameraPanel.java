package UI;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferByte;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.LineBorder;

import org.opencv.core.Core;
import org.opencv.core.Mat;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.videoio.VideoCapture;

import com.mommoo.flat.layout.linear.LinearLayout;
import com.mommoo.flat.layout.linear.Orientation;
import com.mommoo.flat.layout.linear.constraints.LinearConstraints;
import com.mommoo.flat.layout.linear.constraints.LinearSpace;

import Const.Const;

public class CameraPanel extends JPanel {


	private JButton cameraBtn;
	private JLabel informLabel;
	private JButton homeBtn;
	private rCameraPanel cameraPanel2;
	private ShowCamera sc;
	public CameraPanel(){
		setBackground(Color.BLACK);
		LinearLayout linearLayout = new LinearLayout(Orientation.VERTICAL,0);
		setLayout(linearLayout);
		
		JPanel textPanel = new JPanel();
		textPanel.setLayout(new LinearLayout(Orientation.VERTICAL));
		textPanel.setBackground(Color.BLACK);
		
		JPanel spacePanel = new JPanel();
		spacePanel.setLayout(null);
		spacePanel.setBackground(Color.BLACK);
		JPanel spacePanel1 = new JPanel();
		spacePanel1.setLayout(null);
		spacePanel1.setBackground(Color.BLACK);
		
		JPanel cameraPanel = new JPanel();
		cameraPanel.setLayout(new LinearLayout(Orientation.VERTICAL));
		cameraPanel.setBackground(Color.BLACK);
		cameraPanel.setBorder(new LineBorder(Color.BLACK,10));
		
		cameraPanel2 = new rCameraPanel();
		cameraPanel2.setBackground(Color.BLACK);
//		cameraPanel2.setBorder(new LineBorder(Color.WHITE,2));
		cameraPanel.add(cameraPanel2,new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));
		
		JPanel buttonPanel = new JPanel();
		buttonPanel.setLayout(new LinearLayout(Orientation.VERTICAL));
		buttonPanel.setBackground(Color.BLACK);
		
		JPanel homebtnPanel = new JPanel();
		homebtnPanel.setLayout(new LinearLayout(Orientation.VERTICAL));
		homebtnPanel.setBackground(Color.BLACK);
		
		add(textPanel,new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));
		add(spacePanel,new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));
		add(cameraPanel,new LinearConstraints().setWeight(5).setLinearSpace(LinearSpace.MATCH_PARENT));
		add(buttonPanel,new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));
		add(spacePanel1,new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));
		add(homebtnPanel,new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));
		
		informLabel = new JLabel("<html>눈썹이 보이도록 머리를 정리하고<br>  시선은 카메라를 향해 바라봐 주세요</html>");		
		Font f = new Font("NanumBarunGothic",Font.PLAIN,40);
		informLabel.setFont(f);
		informLabel.setHorizontalAlignment(JLabel.CENTER);
		informLabel.setForeground(Color.WHITE);	
		//informLabel.setBorder(new LineBorder(Color.WHITE,2));
		textPanel.add(informLabel, new LinearConstraints().setWeight(5).setLinearSpace(LinearSpace.MATCH_PARENT));
		
		ImageIcon icon = new ImageIcon(Const.cameraIcon);
		Image img = icon.getImage();
		Image newimg = img.getScaledInstance( 150, 150,  Image.SCALE_SMOOTH ) ;
		icon = new ImageIcon( newimg );	
		cameraBtn = new JButton(icon);
		cameraBtn.setPreferredSize(new Dimension(150,150));
		cameraBtn.setBorderPainted(false);
		cameraBtn.setContentAreaFilled(false);
		cameraBtn.addActionListener(new MyActionListner());
		//cameraIcon.setFocusPainted(false);
		buttonPanel.add(cameraBtn, new LinearConstraints().setLinearSpace(LinearSpace.WRAP_CENTER_CONTENT));
		
		homeBtn = new JButton("Home");
		homeBtn.setForeground(Color.WHITE);
		Font f2 = new Font("ARial",Font.PLAIN,25);
		homeBtn.setBackground(Color.BLACK);
		homeBtn.setFont(f2);
		homeBtn.setBorder(BorderFactory.createLineBorder(Color.WHITE, 3));
		homeBtn.setPreferredSize(new Dimension(150,70));
		homebtnPanel.add(homeBtn, new LinearConstraints().setLinearSpace(LinearSpace.WRAP_CENTER_CONTENT));
		homeBtn.setFocusPainted(false);
		homeBtn.addActionListener(new MyActionListner());
		
		System.out.println("start gui");
		sc = new ShowCamera(cameraPanel2);
		
		sc.start();
	}
	
class Timer extends Thread{
	

	
	private JLabel label;
	public Timer(JLabel label)
	{
		this.label = label;
	}
	
	@Override
	public void run() {
		// TODO Auto-generated method stub

		for(int i = 3;i>0;i--){
			String time = "" + i;
			label.setText(time);
			Font font = new Font("ARial", Font.PLAIN,70);
			label.setFont(font);
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		Const.faceNumber++;
		if(Imgcodecs.imwrite(Const.faceCapture+"face.png", sc.getCapture())) {
			sc.interrupt();
			RootFrame.getInstance().change(new CapturedPanel());
		};
		
	}
		
}
	

	class MyActionListner implements ActionListener{
		@Override
		public void actionPerformed(ActionEvent e) {
			if(e.getSource() == cameraBtn)
			{
				cameraBtn.setVisible(false);
				Timer t = new Timer(informLabel);
				t.start();
								
			}
			else if(e.getSource() == homeBtn)
			{
				RootFrame.getInstance().change(new MHomePanel());
			}
		}
	}
	
	

}