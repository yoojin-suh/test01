package UI;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Panel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

import org.opencv.calib3d.Calib3d;
import org.opencv.core.Mat;
import org.opencv.core.MatOfPoint2f;
import org.opencv.core.Point;
import org.opencv.core.Size;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.Imgproc;

import com.mommoo.flat.layout.linear.LinearLayout;
import com.mommoo.flat.layout.linear.Orientation;
import com.mommoo.flat.layout.linear.constraints.LinearConstraints;
import com.mommoo.flat.layout.linear.constraints.LinearSpace;

import Const.Const;
import FaceItem.EyebrowItem;
import FaceItem.MouthItem;
import InfoSet.TimeDate;
import InfoSet.Weather;
import MakeUp.MakeUp;
import MakeupItem.EyeBrowCoord;
import MakeupItem.LipCoord;
import UI.CapturedPanel.MyActionListner;
import UI.MHomePanel.TimeThread;

public class MakeUpPanel extends JPanel {
	private JLabel timeText;
	private JLabel dateText;
	private JLabel weatherIcon;
	private JLabel tempLabel;
	private JLabel humLabel;
	private JLabel windLabel;
	private JButton homeBtn;
	private JButton eyebrowBtn;
	private JButton eyeBtn;
	private JButton cheekBtn;
	private JButton lipBtn;
	private JButton closeBtn;
	private JPanel eyebrowPanel;
	private JPanel eyePanel;
	private JPanel cheekPanel;
	private JPanel lipPanel;
	private JPanel mirrorPanel;
	private JButton eyebrow1;
	private JButton eyebrow2;
	private JButton eyebrow3;
	private JButton eyebrow4;
	private JButton eye1;
	private JButton eye2;
	private JButton eye3;
	private JButton eye4;
	private JButton cheek1;
	private JButton cheek2;
	private JButton cheek3;
	private JButton cheek4;
	private JButton lip1;
	private JButton lip2;
	private JButton lip3;
	private JButton lip4;
	private JPanel picturePanel;
	private JPanel facePicPanel;
	private Weather wt;
	private TimeThread tt;
	private JButton eyebrowColor1;
	private JButton eyebrowColor2;
	private JButton eyebrowColor3;
	private JButton eyebrowColor4;
	private ImageIcon eyebrowImg1;
	private ImageIcon eyebrowImg2;
	private ImageIcon eyebrowImg3;
	private ImageIcon eyebrowImg4;

	public MakeUpPanel() {
		setBackground(Color.BLACK);
		LinearLayout linearLayout = new LinearLayout(Orientation.VERTICAL, 0);
		linearLayout.setOrientation(Orientation.VERTICAL);
		setLayout(linearLayout);

		JPanel topPanel = new JPanel();
		topPanel.setLayout(new LinearLayout(Orientation.HORIZONTAL, 0));
		// topPanel.setBorder(new LineBorder(Color.BLACK, 20));
		topPanel.setBorder(new EmptyBorder(20, 20, 0, 0));
		topPanel.setBackground(Color.BLACK);

		JPanel middlePanel = new JPanel();
		middlePanel.setLayout(new LinearLayout(Orientation.HORIZONTAL, 0));
		middlePanel.setBackground(Color.BLACK);
		middlePanel.setBorder(new EmptyBorder(20, 50, 300, 30));

		JPanel bottomPanel = new JPanel();
		bottomPanel.setLayout(new LinearLayout(Orientation.VERTICAL, 0));
		bottomPanel.setBackground(Color.BLACK);

		add(topPanel, new LinearConstraints().setWeight(3).setLinearSpace(LinearSpace.MATCH_PARENT));
		add(middlePanel, new LinearConstraints().setWeight(6).setLinearSpace(LinearSpace.MATCH_PARENT));
		add(bottomPanel, new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));

		////////////// top panel
		JPanel infoPanel = new JPanel();
		infoPanel.setLayout(new LinearLayout(Orientation.VERTICAL, 0));
		infoPanel.setBackground(Color.BLACK);
		infoPanel.setBorder(new EmptyBorder(0, 0, 10, 0));
		facePicPanel = new JPanel();
		facePicPanel.setLayout(new LinearLayout(Orientation.HORIZONTAL, 0));
		facePicPanel.setBackground(Color.BLACK);
		facePicPanel.setBorder(new EmptyBorder(70, 0, 0, 20));
		topPanel.add(infoPanel, new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));
		topPanel.add(facePicPanel, new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));

		/////////// info panel
		JPanel timedatePanel = new JPanel();
		timedatePanel.setLayout(new LinearLayout(Orientation.HORIZONTAL, 0));
		timedatePanel.setBackground(Color.BLACK);
		JPanel statusPanel = new JPanel();
		statusPanel.setLayout(new LinearLayout(Orientation.HORIZONTAL, 0));
		statusPanel.setBackground(Color.BLACK);
		statusPanel.setBorder(new EmptyBorder(0, 0, 150, 50));
		JPanel emptyPanel = new JPanel();
		emptyPanel.setLayout(null);
		emptyPanel.setBackground(Color.BLACK);

		infoPanel.add(timedatePanel, new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));
		infoPanel.add(statusPanel, new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));
		infoPanel.add(emptyPanel, new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));

		/////////// status panel
		timeText = new JLabel();
		timeText.setForeground(Color.WHITE);
		timeText.setFont(new Font("Arial", Font.PLAIN, 90));
		timedatePanel.add(timeText, new LinearConstraints().setWeight(3).setLinearSpace(LinearSpace.MATCH_PARENT));
		dateText = new JLabel();
		dateText.setForeground(Color.WHITE);
		dateText.setFont(new Font("Arial", Font.PLAIN, 35));
		timedatePanel.add(timeText, new LinearConstraints().setWeight(3).setLinearSpace(LinearSpace.MATCH_PARENT));
		timedatePanel.add(dateText, new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));

		weatherIcon = new JLabel();
		weatherIcon.setBackground(Color.BLACK);
		weatherIcon.setHorizontalAlignment(SwingConstants.CENTER);
		weatherIcon.setVerticalAlignment(SwingConstants.CENTER);

		tempLabel = new JLabel();
		tempLabel.setOpaque(true);
		tempLabel.setBackground(Color.BLACK);
		ImageIcon celIconImage = new ImageIcon(Const.celsiusIcon);
		celIconImage.setImage(celIconImage.getImage().getScaledInstance(35, 35, Image.SCALE_SMOOTH));
//		tempLabel.setText("22");
		tempLabel.setFont(new Font("Arial", Font.PLAIN, 30));
		tempLabel.setForeground(Color.WHITE);
		tempLabel.setHorizontalTextPosition(SwingConstants.LEFT);
		tempLabel.setIcon(celIconImage);
		tempLabel.setHorizontalAlignment(SwingConstants.CENTER);
		tempLabel.setVerticalAlignment(SwingConstants.CENTER);

		humLabel = new JLabel();
		humLabel.setOpaque(true);
		humLabel.setBackground(Color.BLACK);
		ImageIcon humIconImage = new ImageIcon(Const.humidityIcon);
		humIconImage.setImage(humIconImage.getImage().getScaledInstance(35, 35, Image.SCALE_SMOOTH));
//		humLabel.setText("12%");
		humLabel.setFont(new Font("Arial", Font.PLAIN, 30));
		humLabel.setForeground(Color.WHITE);
		humLabel.setHorizontalTextPosition(SwingConstants.RIGHT);
		humLabel.setIcon(humIconImage);
		humLabel.setHorizontalAlignment(SwingConstants.CENTER);
		humLabel.setVerticalAlignment(SwingConstants.CENTER);

		windLabel = new JLabel();
		windLabel.setOpaque(true);
		windLabel.setBackground(Color.BLACK);
		ImageIcon windIconImage = new ImageIcon(Const.windIcon);
		windIconImage.setImage(windIconImage.getImage().getScaledInstance(35, 35, Image.SCALE_SMOOTH));
		windLabel.setFont(new Font("Arial", Font.PLAIN, 30));
		windLabel.setForeground(Color.WHITE);
		windLabel.setHorizontalTextPosition(SwingConstants.RIGHT);
		windLabel.setIcon(windIconImage);
		windLabel.setHorizontalAlignment(SwingConstants.CENTER);
		windLabel.setVerticalAlignment(SwingConstants.CENTER);

		statusPanel.add(weatherIcon, new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));
		statusPanel.add(tempLabel, new LinearConstraints().setWeight(2).setLinearSpace(LinearSpace.MATCH_PARENT));
		statusPanel.add(humLabel, new LinearConstraints().setWeight(2).setLinearSpace(LinearSpace.MATCH_PARENT));
		statusPanel.add(windLabel, new LinearConstraints().setWeight(2).setLinearSpace(LinearSpace.MATCH_PARENT));

		//////////// picture panel

		picturePanel = new JPanel() {
			@Override
			public void paint(Graphics g) {
				// TODO Auto-generated method stub
				super.paint(g);
				File if_ = new File(Const.faceCapture + "face.png");
				BufferedImage ic = null;
				BufferedImage subIc = null;
				try {
					ic = ImageIO.read(if_);

				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				subIc = MakeUpPanel.this.resize(ic, 600, 520);
				g.drawImage(subIc, 0, 0, null);

				if (Const.eyeBrowIdx != 0) {
					File leftEyeBrowif_ = new File(Const.faceCapture + "tempLeftEyeBrow.png");
					BufferedImage icleftEyeBrow = null;
					try {
						icleftEyeBrow = ImageIO.read(leftEyeBrowif_);
					} catch (IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					File rightEyeBrowif_ = new File(Const.faceCapture + "tempRightEyeBrow.png");
					BufferedImage icrightEyeBrow = null;
					try {
						icrightEyeBrow = ImageIO.read(rightEyeBrowif_);
					} catch (IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					g.drawImage(MakeUpPanel.this.resize(icleftEyeBrow, 600, 520), 0, 0, null);
					g.drawImage(MakeUpPanel.this.resize(icrightEyeBrow, 600, 520), 0, 0, null);

				}
				if (Const.eyeLineIdx != 0) {
					File leftEyeLineif_ = new File(Const.faceCapture + "tempLeftEyeLine.png");
					BufferedImage icleftEyeLine = null;
					try {
						icleftEyeLine = ImageIO.read(leftEyeLineif_);
					} catch (IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					File rightEyeLineif_ = new File(Const.faceCapture + "tempRightEyeLine.png");
					BufferedImage icrightEyeLine = null;
					try {
						icrightEyeLine = ImageIO.read(rightEyeLineif_);
					} catch (IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}

					g.drawImage(MakeUpPanel.this.resize(icleftEyeLine, 600, 520), 0, 0, null);
					g.drawImage(MakeUpPanel.this.resize(icrightEyeLine, 600, 520), 0, 0, null);

				}
				if (Const.CheekIdx != 0) {
					// TODO 볼터치 덮어그리기 추가.
					File leftCheekif_ = new File(Const.faceCapture + "tempLeftCheek.png");
					BufferedImage icleftCheek = null;
					try {
						icleftCheek = ImageIO.read(leftCheekif_);
					} catch (IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					File rightCheekif_ = new File(Const.faceCapture + "tempRightCheek.png");
					BufferedImage icrightCheek = null;
					try {
						icrightCheek = ImageIO.read(rightCheekif_);
					} catch (IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					g.drawImage(MakeUpPanel.this.resize(icleftCheek, 600, 520), 0, 0, null);
					g.drawImage(MakeUpPanel.this.resize(icrightCheek, 600, 520), 0, 0, null);

				}
				if (Const.LipIdx != 0) {
					File lipif_ = new File(Const.faceCapture + "tempLip.png");
					BufferedImage iclip = null;
					try {
						iclip = ImageIO.read(lipif_);
					} catch (IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					g.drawImage(MakeUpPanel.this.resize(iclip, 600, 520), 0, 0, null);

				}
			}
		};

		picturePanel.setLayout(new LinearLayout(Orientation.HORIZONTAL));
		picturePanel.setBackground(Color.BLACK);
		facePicPanel.add(picturePanel, new LinearConstraints().setWeight(2).setLinearSpace(LinearSpace.MATCH_PARENT));

		/////////////////// middle panel

		mirrorPanel = new JPanel();
		mirrorPanel.setLayout(new LinearLayout(Orientation.VERTICAL, 0));
		mirrorPanel.setBackground(Color.BLACK);
		// mirrorPanel.setBorder(new EmptyBorder(20, 20, 20, 0));
		middlePanel.add(mirrorPanel, new LinearConstraints().setWeight(8).setLinearSpace(LinearSpace.MATCH_PARENT));

		//// mirror panel
		eyebrowPanel = new JPanel();
		eyebrowPanel.setLayout(new LinearLayout(Orientation.HORIZONTAL));
		eyebrowPanel.setBackground(Color.BLACK);
		eyebrowPanel.setBorder(new EmptyBorder(10, 50, 10, 0));
		mirrorPanel.add(eyebrowPanel, new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));

		
		eyebrowImg1 = new ImageIcon(Const.eyebrowIcon1);
		eyebrowImg1.setImage(eyebrowImg1.getImage().getScaledInstance(100, 20, Image.SCALE_SMOOTH));
		eyebrow1 = new JButton(eyebrowImg1);
		eyebrow1.setName("1");
		eyebrow1.setBackground(new Color(255, 228, 196));
		eyebrow1.setFocusPainted(false);
		eyebrow1.addActionListener(new makeUpClickListner());

		
		eyebrowImg2 = new ImageIcon(Const.eyebrowIcon2);
		eyebrowImg2.setImage(eyebrowImg2.getImage().getScaledInstance(100, 20, Image.SCALE_SMOOTH));
		eyebrow2 = new JButton(eyebrowImg2);
		eyebrow2.setName("2");
		eyebrow2.setBackground(new Color(255, 228, 196));
		eyebrow2.setFocusPainted(false);
		eyebrow2.addActionListener(new makeUpClickListner());
		
		eyebrowImg3 = new ImageIcon(Const.eyebrowIcon3);
		eyebrowImg3.setImage(eyebrowImg3.getImage().getScaledInstance(100, 20, Image.SCALE_SMOOTH));
		eyebrow3 = new JButton(eyebrowImg3);
		eyebrow3.setName("3");
		eyebrow3.setBackground(new Color(255, 228, 196));
		eyebrow3.setFocusPainted(false);
		eyebrow3.addActionListener(new makeUpClickListner());
	
		eyebrowImg4 = new ImageIcon(Const.eyebrowIcon4);
		eyebrowImg4.setImage(eyebrowImg4.getImage().getScaledInstance(100, 20, Image.SCALE_SMOOTH));
		eyebrow4 = new JButton(eyebrowImg4);
		eyebrow4.setName("4");
		eyebrow4.setBackground(new Color(255, 228, 196));
		eyebrow4.setFocusPainted(false);
		eyebrow4.addActionListener(new makeUpClickListner());


		eyebrowPanel.add(eyebrow1, new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));
		eyebrowPanel.add(eyebrow2, new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));
		eyebrowPanel.add(eyebrow3, new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));
		eyebrowPanel.add(eyebrow4, new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));

		eyePanel = new JPanel();
		eyePanel.setLayout(new LinearLayout(Orientation.HORIZONTAL));
		eyePanel.setBackground(Color.BLACK);
		eyePanel.setBorder(new EmptyBorder(10, 50, 10, 0));
		mirrorPanel.add(eyePanel, new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));

		ImageIcon eyeImg1 = new ImageIcon(Const.eyeIcon1);
		eyeImg1.setImage(eyeImg1.getImage().getScaledInstance(100, 20, Image.SCALE_SMOOTH));
		eye1 = new JButton(eyeImg1);
		eye1.setName("1");
		eye1.setBackground(new Color(255, 228, 196));
		eye1.setFocusPainted(false);
		eye1.addActionListener(new makeUpClickListner());

		ImageIcon eyeImg2 = new ImageIcon(Const.eyeIcon2);
		eyeImg2.setImage(eyeImg2.getImage().getScaledInstance(100, 20, Image.SCALE_SMOOTH));
		eye2 = new JButton(eyeImg2);
		eye2.setName("2");
		eye2.setBackground(new Color(255, 228, 196));
		eye2.setFocusPainted(false);
		eye2.addActionListener(new makeUpClickListner());

		ImageIcon eyeImg3 = new ImageIcon(Const.eyeIcon3);
		eyeImg3.setImage(eyeImg3.getImage().getScaledInstance(100, 20, Image.SCALE_SMOOTH));
		eye3 = new JButton(eyeImg3);
		eye3.setName("3");
		eye3.setBackground(new Color(255, 228, 196));
		eye3.setFocusPainted(false);
		eye3.addActionListener(new makeUpClickListner());

		ImageIcon eyeImg4 = new ImageIcon(Const.eyeIcon4);
		eyeImg4.setImage(eyeImg4.getImage().getScaledInstance(100, 20, Image.SCALE_SMOOTH));
		eye4 = new JButton(eyeImg4);
		eye4.setName("4");
		eye4.setBackground(new Color(255, 228, 196));
		eye4.setFocusPainted(false);
		eye4.addActionListener(new makeUpClickListner());

		eyePanel.add(eye1, new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));
		eyePanel.add(eye2, new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));
		eyePanel.add(eye3, new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));
		eyePanel.add(eye4, new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));

		cheekPanel = new JPanel();
		cheekPanel.setLayout(new LinearLayout(Orientation.HORIZONTAL));
		cheekPanel.setBackground(Color.BLACK);
		cheekPanel.setBorder(new EmptyBorder(10, 50, 10, 0));
		mirrorPanel.add(cheekPanel, new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));

		cheek1 = new JButton();
		cheek1.addActionListener(new makeUpClickListner());
		cheek1.setName("1");
		cheek1.setBackground(new Color(254, 168, 219));
		cheek2 = new JButton();
		cheek2.setName("2");
		cheek2.addActionListener(new makeUpClickListner());
		cheek2.setBackground(new Color(255, 185, 35));
		cheek3 = new JButton();
		cheek3.setName("3");
		cheek3.addActionListener(new makeUpClickListner());
		cheek3.setBackground(new Color(255, 183, 241));
		cheek4 = new JButton();
		cheek4.setName("4");
		cheek4.addActionListener(new makeUpClickListner());
		cheek4.setBackground(new Color(255, 116, 88));

		cheekPanel.add(cheek1, new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));
		cheekPanel.add(cheek2, new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));
		cheekPanel.add(cheek3, new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));
		cheekPanel.add(cheek4, new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));

		lipPanel = new JPanel();
		lipPanel.setLayout(new LinearLayout(Orientation.HORIZONTAL));
		lipPanel.setBackground(Color.BLACK);
		lipPanel.setBorder(new EmptyBorder(10, 50, 10, 0));
		mirrorPanel.add(lipPanel, new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));

		lip1 = new JButton();
		lip1.setName("1");
		lip1.setBackground(new Color(250, 155, 43));
		lip1.addActionListener(new makeUpClickListner());
		lip2 = new JButton();
		lip2.setName("2");
		lip2.addActionListener(new makeUpClickListner());
		lip2.setBackground(new Color(247, 109, 171));
		lip3 = new JButton();
		lip3.setName("3");
		lip3.addActionListener(new makeUpClickListner());
		lip3.setBackground(new Color(255, 140, 84));
		lip4 = new JButton();
		lip4.setName("4");
		lip4.addActionListener(new makeUpClickListner());
		lip4.setBackground(new Color(155, 0, 0));
		lipPanel.add(lip1, new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));
		lipPanel.add(lip2, new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));
		lipPanel.add(lip3, new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));
		lipPanel.add(lip4, new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));

		JPanel closeMenuPanel = new JPanel();
		closeMenuPanel.setLayout(new LinearLayout(Orientation.VERTICAL));
		closeMenuPanel.setBackground(Color.BLACK);
		mirrorPanel.add(closeMenuPanel, new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));

		//// makeup panel
		JPanel makeupSelectPanel = new JPanel();
		makeupSelectPanel.setLayout(new LinearLayout(Orientation.VERTICAL, 0));
		// makeupSelectPanel.setBorder(new EmptyBorder(20 ,0 ,20 ,20));
		// makeupSelectPanel.setBorder(BorderFactory.createTitledBorder("1 - 2"));
		makeupSelectPanel.setBackground(Color.WHITE);
		middlePanel.add(makeupSelectPanel,
				new LinearConstraints().setWeight(2).setLinearSpace(LinearSpace.MATCH_PARENT));

		ImageIcon eyebrowImg = new ImageIcon(Const.eyebrowIcon);
		eyebrowImg.setImage(eyebrowImg.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH));
		eyebrowBtn = new JButton(eyebrowImg);
		eyebrowBtn.setPreferredSize(new Dimension(100, 100));
		// eyebrowBtn.setBorderPainted(false);
		eyebrowBtn.setBorder(new LineBorder(Color.BLACK, 10));
		eyebrowBtn.setContentAreaFilled(false);
		eyebrowBtn.addActionListener(new MyActionListner());

		ImageIcon eyeImg = new ImageIcon(Const.eyeIcon);
		eyeImg.setImage(eyeImg.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH));
		eyeBtn = new JButton(eyeImg);
		eyeBtn.setBackground(Color.BLACK);
		eyeBtn.setPreferredSize(new Dimension(100, 100));
		// eyeBtn.setBorderPainted(false);
		eyeBtn.setBorder(new LineBorder(Color.BLACK, 10));
		eyeBtn.setContentAreaFilled(false);
		eyeBtn.addActionListener(new MyActionListner());

		ImageIcon cheekImg = new ImageIcon(Const.cheekIcon);
		cheekImg.setImage(cheekImg.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH));
		cheekBtn = new JButton(cheekImg);
		cheekBtn.setBackground(Color.BLACK);
		cheekBtn.setPreferredSize(new Dimension(100, 100));
		// cheekBtn.setBorderPainted(false);
		cheekBtn.setBorder(new LineBorder(Color.BLACK, 10));
		cheekBtn.setContentAreaFilled(false);
		cheekBtn.addActionListener(new MyActionListner());

		ImageIcon lipImg = new ImageIcon(Const.lipIcon);
		lipImg.setImage(lipImg.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH));
		lipBtn = new JButton(lipImg);
		lipBtn.setBackground(Color.BLACK);
		lipBtn.setPreferredSize(new Dimension(100, 100));
		// lipBtn.setBorderPainted(false);
		lipBtn.setBorder(new LineBorder(Color.BLACK, 10));
		lipBtn.setContentAreaFilled(false);
		lipBtn.addActionListener(new MyActionListner());

		closeBtn = new JButton("되돌리기");
		closeBtn.setFont(new Font("HY헤드라인M", Font.PLAIN, 30));
		closeBtn.setBackground(Color.BLACK);
		closeBtn.setForeground(Color.WHITE);
		closeBtn.setBorderPainted(false);
		closeBtn.setPreferredSize(new Dimension(90, 90));
		closeBtn.setBorder(new LineBorder(Color.BLACK, 10));
		closeBtn.addActionListener(new MyActionListner());

		makeupSelectPanel.add(eyebrowBtn,
				new LinearConstraints().setWeight(2).setLinearSpace(LinearSpace.MATCH_PARENT));
		makeupSelectPanel.add(eyeBtn, new LinearConstraints().setWeight(2).setLinearSpace(LinearSpace.MATCH_PARENT));
		makeupSelectPanel.add(cheekBtn, new LinearConstraints().setWeight(2).setLinearSpace(LinearSpace.MATCH_PARENT));
		makeupSelectPanel.add(lipBtn, new LinearConstraints().setWeight(2).setLinearSpace(LinearSpace.MATCH_PARENT));
		makeupSelectPanel.add(closeBtn, new LinearConstraints().setWeight(2).setLinearSpace(LinearSpace.MATCH_PARENT));

		//////////////// bottom panel
		homeBtn = new JButton("Home");
		homeBtn.setForeground(Color.WHITE);
		Font f2 = new Font("ARial", Font.PLAIN, 25);
		homeBtn.setBackground(Color.BLACK);
		homeBtn.setFont(f2);
		homeBtn.setBorder(BorderFactory.createLineBorder(Color.WHITE, 3));
		homeBtn.setPreferredSize(new Dimension(150, 70));
		homeBtn.setFocusPainted(false);
		homeBtn.addActionListener(new MyActionListner());
		bottomPanel.add(homeBtn, new LinearConstraints().setLinearSpace(LinearSpace.WRAP_CENTER_CONTENT));

		viewInit();
	}

	private void viewInit() {
		// TODO: 시간, 날짜 ,날씨 , 등등을 받아서 여기서 세팅해라.
		tt = new TimeThread();
		tt.start();
		wt = new Weather();
		setWeatherIcon(wt.getsWeather());
		setTemp(wt.getsTemp());
		setHumidity(wt.getsHum() + "%");
		setWind(wt.getsWind() + "m/s");
		closeButtons();
	}

	private void setTime(String time) {
		timeText.setText(time);
	}

	private void setDate(String date) {
		dateText.setText(date);
	}

	private void setWeatherIcon(String weather) {

		String weatherIconPath = "";

		switch (weather) {
		case "Clear":
			weatherIconPath = Const.sunnyIcon;
			break;
		case "Clouds":
			weatherIconPath = Const.cloudyIcon;
			break;
		case "Rain":
			weatherIconPath = Const.rainyIcon;
			break;
		case "Snow":
			weatherIconPath = Const.snowIcon;
			break;
		default:
			weatherIconPath = Const.sunnyIcon;
			break;
		}

		ImageIcon weatherIconImage = new ImageIcon(weatherIconPath);
		weatherIconImage.setImage(weatherIconImage.getImage().getScaledInstance(35, 35, Image.SCALE_SMOOTH));
		weatherIcon.setIcon(weatherIconImage);
	}

	private void setTemp(String temp) {
		tempLabel.setText(temp);
	}

	private void setHumidity(String hum) {
		humLabel.setText(hum);
	}

	private void setWind(String wind) {
		windLabel.setText(wind);
	}

	private void closeButtons() {
		eyebrowPanel.setVisible(false);
		eyePanel.setVisible(false);
		cheekPanel.setVisible(false);
		lipPanel.setVisible(false);
	}

	class MyActionListner implements ActionListener {
		@Override
		public void actionPerformed(ActionEvent e) {
			if (e.getSource() == homeBtn) {
				Const.eyeBrowIdx = 0;
				Const.eyeLineIdx = 0;
				Const.CheekIdx = 0;
				Const.LipIdx = 0;
				tt.interrupt();
				RootFrame.getInstance().change(new MHomePanel());
			} else if (e.getSource() == closeBtn) {
				Const.eyeBrowIdx = 0;
				Const.eyeLineIdx = 0;
				Const.CheekIdx = 0;
				Const.LipIdx = 0;
				makeUpFace();
			} else if (e.getSource() == eyebrowBtn) {
				if (eyebrowPanel.isVisible()) {
					eyebrowPanel.setVisible(false);
				} else {
					closeButtons();
					eyebrowPanel.setVisible(true);
				}

			} else if (e.getSource() == eyeBtn) {
				if (eyePanel.isVisible()) {
					eyePanel.setVisible(false);
				} else {
					closeButtons();
					eyePanel.setVisible(true);
				}
			}

			else if (e.getSource() == cheekBtn) {
				if (cheekPanel.isVisible()) {
					cheekPanel.setVisible(false);
				} else {
					closeButtons();
					cheekPanel.setVisible(true);
				}
			}

			else if (e.getSource() == lipBtn) {
				if (lipPanel.isVisible()) {
					lipPanel.setVisible(false);
				} else {
					closeButtons();
					lipPanel.setVisible(true);
				}
			}

		}

	}



	class makeUpClickListner implements ActionListener {
		@Override
		public void actionPerformed(ActionEvent e) {
			int idx = Integer.parseInt(((JButton) e.getSource()).getName());
			if (eyebrowPanel.isVisible()) {
				Const.eyeBrowIdx = Const.eyeBrowIdx == idx?0:idx;
			} else if (eyePanel.isVisible()) {
				Const.eyeLineIdx = Const.eyeLineIdx == idx?0:idx;
			} else if (cheekPanel.isVisible()) {
				Const.CheekIdx = Const.CheekIdx == idx?0:idx;
			} else if (lipPanel.isVisible()) {
				Const.LipIdx = Const.LipIdx == idx?0:idx;
			}
			new MakeUp().makeUp();
			makeUpFace();

		}

	}

	private void makeUpFace() {
		picturePanel.repaint();
		picturePanel.revalidate();
	}

	public class TimeThread extends Thread {

		@Override
		public void run() {
			while (!Thread.currentThread().interrupted()) {
				TimeDate t = new TimeDate();
				setTime(t.getTimeStr());
				setDate("<html>" + t.getTodayStr() + "<br>" + t.getDayStr() + "</html>");
				try {
					Thread.sleep(1000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}

	}

	public BufferedImage resize(BufferedImage img, int newW, int newH) {
		Image tmp = img.getScaledInstance(newW, newH, Image.SCALE_SMOOTH);
		BufferedImage dimg = new BufferedImage(newW, newH, img.getType());

		Graphics2D g2d = dimg.createGraphics();
		g2d.drawImage(tmp, 0, 0, null);
		g2d.dispose();

		return dimg;
	}

}
