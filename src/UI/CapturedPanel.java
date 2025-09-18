package UI;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Panel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.print.attribute.standard.RequestingUserName;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.LineBorder;

import com.mommoo.flat.layout.linear.LinearLayout;
import com.mommoo.flat.layout.linear.Orientation;
import com.mommoo.flat.layout.linear.constraints.LinearConstraints;
import com.mommoo.flat.layout.linear.constraints.LinearSpace;

import Const.Const;
import FaceItem.CheekItem;
import UI.CameraPanel.Timer;
import testOpencv.FaceFeature;
import testOpencv.FacePP;

public class CapturedPanel extends JPanel {
	
	private JButton recaptureBtn;
	private JButton nextBtn;
	private JLabel informLabel;
	
	public CapturedPanel(){
		setBackground(Color.BLACK);
		LinearLayout linearLayout = new LinearLayout(Orientation.VERTICAL,0);
		setLayout(linearLayout);
		
		
		JPanel textPanel = new JPanel();
		textPanel.setLayout(new LinearLayout(Orientation.HORIZONTAL));
		textPanel.setBackground(Color.BLACK);
		
		
		JPanel cameraPanel = new JPanel();
		cameraPanel.setLayout(new LinearLayout(Orientation.HORIZONTAL));
		cameraPanel.setBackground(Color.BLACK);
		cameraPanel.setBorder(new LineBorder(Color.BLACK,10));
		
		//카메라 화면 들어갈 패널
		JPanel cameraPanel2 = new JPanel();
		cameraPanel2.setLayout(new LinearLayout(Orientation.HORIZONTAL));
		cameraPanel2.setBackground(Color.BLACK);
		cameraPanel2.setBorder(new LineBorder(Color.WHITE,2));
		cameraPanel.add(cameraPanel2,new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));

		
		JPanel blankPanel = new JPanel();
		blankPanel.setLayout(new LinearLayout(Orientation.VERTICAL));
		blankPanel.setBackground(Color.BLACK);
		
		JPanel buttonPanel = new JPanel();
		buttonPanel.setLayout(new LinearLayout(Orientation.HORIZONTAL,0));
		buttonPanel.setBackground(Color.BLACK);
		
		add(textPanel,new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));
		add(cameraPanel,new LinearConstraints().setWeight(7).setLinearSpace(LinearSpace.MATCH_PARENT));
		add(blankPanel,new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));
		add(buttonPanel,new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));
		
		JPanel recaptbtnPanel = new JPanel();
		recaptbtnPanel.setLayout(new LinearLayout(Orientation.VERTICAL));
		recaptbtnPanel.setBackground(Color.BLACK);
		buttonPanel.add(recaptbtnPanel,new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));
		
		
		JPanel nextbtnPanel = new JPanel();
		nextbtnPanel.setLayout(new LinearLayout(Orientation.VERTICAL));
		nextbtnPanel.setBackground(Color.BLACK);
		buttonPanel.add(nextbtnPanel,new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));
		

		informLabel = new JLabel("사진촬영이 완료되셨다면 다음버튼을 눌러주세요");		
		Font f = new Font("NanumBarunGothic",Font.PLAIN,40);
		informLabel.setFont(f);
		informLabel.setForeground(Color.WHITE);	
		informLabel.setHorizontalAlignment(JLabel.CENTER);
		textPanel.add(informLabel, new LinearConstraints().setWeight(5).setLinearSpace(LinearSpace.MATCH_PARENT));
		

		recaptureBtn = new JButton("재촬영");
		recaptureBtn.setForeground(Color.WHITE);
		Font f2 = new Font("NanumBarunGothic",Font.PLAIN,20);
		recaptureBtn.setBackground(Color.BLACK);
		recaptureBtn.setFont(f2);
		recaptureBtn.setBorder(BorderFactory.createLineBorder(Color.WHITE, 3));
		recaptureBtn.setPreferredSize(new Dimension(150,70));
		recaptbtnPanel.add(recaptureBtn, new LinearConstraints().setLinearSpace(LinearSpace.WRAP_CENTER_CONTENT));
		recaptureBtn.setFocusPainted(false);
		recaptureBtn.addActionListener(new MyActionListner());
		
		nextBtn = new JButton("다음");
		nextBtn.setForeground(Color.WHITE);
		nextBtn.setBackground(Color.BLACK);
		nextBtn.setFont(f2);
		nextBtn.setBorder(BorderFactory.createLineBorder(Color.WHITE, 3));
		nextBtn.setPreferredSize(new Dimension(150,70));
		nextbtnPanel.add(nextBtn, new LinearConstraints().setLinearSpace(LinearSpace.WRAP_CENTER_CONTENT));
		nextBtn.setFocusPainted(false);
		nextBtn.addActionListener(new MyActionListner());
		
		
		JLabel facePicLabel = new JLabel();
		ImageIcon faceImage = new ImageIcon(Const.faceCapture+"face.png");
		faceImage.setImage(faceImage.getImage().getScaledInstance(960, 720, Image.SCALE_SMOOTH));
		facePicLabel.setIcon(faceImage);
		facePicLabel.setHorizontalAlignment(SwingConstants.CENTER);
		facePicLabel.setVerticalAlignment(SwingConstants.CENTER);
		cameraPanel2.add(facePicLabel,new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));
		
	}
	
	class MyActionListner implements ActionListener{
		@Override
		public void actionPerformed(ActionEvent e) {
			if(e.getSource() == nextBtn)
			{
				Const.isLogin = true;
				//new FacePP(Const.tempFacePath+"face.jpg"); //init;
				
//				new FaceFeature().getFeature();

//				new FacePP(Const.faceCapture+"face.png"); //init;
//				new FacePP(Const.filePath);//안씀
//				new FaceFeature().getFeature(); //안씀
//				CheekItem.getInstance().getAll();
//				RootFrame.getInstance().change(new MHomePanel());
				//촬영화면
				Waiting wt = new Waiting();
				wt.start();
				informLabel.setText("사진 등록중입니다. 잠시만 기다려주세요.");
				nextBtn.setVisible(false);
				recaptureBtn.setVisible(false);
			}
			else if(e.getSource() == recaptureBtn)
			{
				RootFrame.getInstance().change(new CameraPanel());
			}
		}
		
	}
	
	public class Waiting extends Thread{
		
		public Waiting() {
			// TODO Auto-generated constructor stub
			
			
			
		}
		
		
		@Override
		public void run() {
			new FacePP(Const.faceCapture+"face.png");
			CheekItem.getInstance().getAll();
			RootFrame.getInstance().change(new MHomePanel());
		}
	}
	


}
