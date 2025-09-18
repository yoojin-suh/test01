package UI;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.LineBorder;

import com.mommoo.flat.layout.linear.LinearLayout;
import com.mommoo.flat.layout.linear.Orientation;
import com.mommoo.flat.layout.linear.constraints.LinearConstraints;
import com.mommoo.flat.layout.linear.constraints.LinearSpace;

import Const.Const;

public class SkinTypePanel extends JPanel {
	
	JButton dryBtn;
	JButton oilyBtn;
	JButton sensitivityBtn;
	JButton complexityBtn;
	
	
	public SkinTypePanel(){
		setBackground(Color.BLACK);
		LinearLayout linearLayout = new LinearLayout(Orientation.VERTICAL,0);
		setLayout(linearLayout);
		
		
		JPanel topPanel = new JPanel();
		topPanel.setLayout(new LinearLayout(Orientation.VERTICAL));
		topPanel.setBackground(Color.BLACK);
		
		JLabel emptyLabel = new JLabel();
		emptyLabel.setBackground(Color.BLACK);
		
		JLabel informLabel = new JLabel("피부타입을 선택해주세요");		
		Font f = new Font("NanumBarunGothic",Font.PLAIN,40);
		informLabel.setFont(f);
		informLabel.setHorizontalAlignment(JLabel.CENTER);
		informLabel.setForeground(Color.WHITE);	
		//informLabel.setBorder(new LineBorder(Color.WHITE,2));
		topPanel.add(emptyLabel, new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));
		topPanel.add(informLabel, new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));
		
		
		JPanel middlePanel = new JPanel();
		middlePanel.setLayout(new LinearLayout(Orientation.VERTICAL));
		middlePanel.setBackground(Color.BLACK);
		middlePanel.setBorder(BorderFactory.createEmptyBorder(50, 150, 300, 150));
		
		JPanel emptyPanel = new JPanel();
		emptyPanel.setLayout(new LinearLayout(Orientation.HORIZONTAL));
		emptyPanel.setBackground(Color.BLACK);
		
		
		JPanel skinTypePanel = new JPanel();
		skinTypePanel.setLayout(new LinearLayout(Orientation.VERTICAL,0));
		skinTypePanel.setBackground(Color.BLACK);
		skinTypePanel.setBorder(new LineBorder(Color.WHITE,5));
		
		middlePanel.add(skinTypePanel,new LinearConstraints().setWeight(4).setLinearSpace(LinearSpace.MATCH_PARENT));
		middlePanel.add(emptyPanel,new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));
		
		
		JPanel upPanel = new JPanel();
		upPanel.setLayout(new LinearLayout(Orientation.HORIZONTAL,0));
		upPanel.setBackground(Color.BLACK);
		
		JPanel downPanel = new JPanel();
		downPanel.setLayout(new LinearLayout(Orientation.HORIZONTAL,0));
		downPanel.setBackground(Color.BLACK);
		
		skinTypePanel.add(upPanel,new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));
		skinTypePanel.add(downPanel,new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));
		
		JPanel dryPanel = new JPanel();
		dryPanel.setLayout(new LinearLayout(Orientation.HORIZONTAL,0));
		dryPanel.setBackground(Color.BLUE);
		dryPanel.setBorder(new LineBorder(Color.WHITE,5));
		
		dryBtn = new JButton("건성");
		Font btnF = new Font("NanumBarunGothic",Font.PLAIN,50); 
		dryBtn.setFont(btnF);
		dryBtn.setBackground(Color.BLACK);
		dryBtn.setForeground(Color.WHITE);
		dryPanel.add(dryBtn,  new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));
		dryBtn.setFocusPainted(false);
		dryBtn.addActionListener(new MyActionListner());
		
		JPanel oilyPanel = new JPanel();
		oilyPanel.setLayout(new LinearLayout(Orientation.VERTICAL,0));
		oilyPanel.setBackground(Color.ORANGE);
		oilyPanel.setBorder(new LineBorder(Color.WHITE,5));
		
		oilyBtn = new JButton("지성");
		oilyBtn.setFont(btnF);
		oilyBtn.setBackground(Color.BLACK);
		oilyBtn.setForeground(Color.WHITE);
		oilyPanel.add(oilyBtn,  new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));
		oilyBtn.setFocusPainted(false);
		oilyBtn.addActionListener(new MyActionListner());
		
		upPanel.add(dryPanel,new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));
		upPanel.add(oilyPanel,new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));
		
		JPanel neuterPanel = new JPanel();
		neuterPanel.setLayout(new LinearLayout(Orientation.VERTICAL,0));
		neuterPanel.setBackground(Color.DARK_GRAY);
		neuterPanel.setBorder(new LineBorder(Color.WHITE,5));
		
		sensitivityBtn = new JButton("민감성");
		sensitivityBtn.setFont(btnF);
		sensitivityBtn.setBackground(Color.BLACK);
		sensitivityBtn.setForeground(Color.WHITE);
		neuterPanel.add(sensitivityBtn,  new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));
		sensitivityBtn.setFocusPainted(false);
		sensitivityBtn.addActionListener(new MyActionListner());
		
		JPanel complexityPanel = new JPanel();
		complexityPanel.setLayout(new LinearLayout(Orientation.VERTICAL,0));
		complexityPanel.setBackground(Color.GREEN);
		complexityPanel.setBorder(new LineBorder(Color.WHITE,5));
		
		complexityBtn = new JButton("복합성");
		complexityBtn.setFont(btnF);
		complexityBtn.setBackground(Color.BLACK);
		complexityBtn.setForeground(Color.WHITE);
		complexityPanel.add(complexityBtn,  new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));
		complexityBtn.setFocusPainted(false);
		complexityBtn.addActionListener(new MyActionListner());
		

		downPanel.add(neuterPanel,new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));
		downPanel.add(complexityPanel,new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));
		
		
		JPanel bottomPanel = new JPanel();
		bottomPanel.setLayout(null);
		bottomPanel.setBackground(Color.BLACK);
		
		
		add(topPanel,new LinearConstraints().setWeight(2).setLinearSpace(LinearSpace.MATCH_PARENT));
		add(middlePanel,new LinearConstraints().setWeight(7).setLinearSpace(LinearSpace.MATCH_PARENT));
		add(bottomPanel,new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));
	}
	
	class MyActionListner implements ActionListener{
		@Override
		public void actionPerformed(ActionEvent e) {
			if(e.getSource() == dryBtn)
			{
				Const.skinType = "dry";
			}
			else if(e.getSource() == oilyBtn)
			{
				Const.skinType = "oily";
			}
			else if(e.getSource() == sensitivityBtn)
			{
				Const.skinType = "sens";
			}
			else
			{
				Const.skinType = "complex";
			}
			
			RootFrame.getInstance().change(new CameraPanel());
		}
	}
	
	

}
