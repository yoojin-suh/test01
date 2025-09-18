package UI;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

import org.opencv.core.Core;
import org.opencv.core.Mat;
import org.opencv.core.Size;
import org.opencv.imgproc.Imgproc;

import com.mommoo.flat.layout.linear.LinearLayout;
import com.mommoo.flat.layout.linear.Orientation;
import com.mommoo.flat.layout.linear.constraints.LinearConstraints;
import com.mommoo.flat.layout.linear.constraints.LinearSpace;

import Const.Const;
import InfoSet.Comment;
import InfoSet.TimeDate;
import InfoSet.Weather;
import UI.CapturedPanel.MyActionListner;

class MHomePanel extends JPanel {

    private JLabel timeText;
    private JLabel dateText;
    private JLabel weatherIcon;
    private JLabel tempLabel;
    private JLabel humLabel;
    private JLabel windLabel;
    private JLabel commentLabel;
    private JButton logoutBtn;
    private JButton makeupBtn;
    private JButton logInBtn;
    private Weather wt;
    private TimeThread tt;  
    private Comment cm;

    public MHomePanel() {
        setBackground(Color.BLACK);
        LinearLayout linearLayout = new LinearLayout(Orientation.VERTICAL, 0);
        linearLayout.setOrientation(Orientation.VERTICAL);
        setLayout(linearLayout);

        JPanel topPanel = new JPanel();
        topPanel.setLayout(new LinearLayout(Orientation.HORIZONTAL, 0));
        //topPanel.setBorder(new LineBorder(Color.BLACK, 20));
        topPanel.setBorder(new EmptyBorder(20, 20, 0, 0));
        topPanel.setBackground(Color.BLACK);

        JPanel middlePanel = new JPanel();
        middlePanel.setLayout(new LinearLayout(Orientation.HORIZONTAL, 0));
        middlePanel.setBackground(Color.BLACK);

        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new LinearLayout(Orientation.VERTICAL, 0));
        bottomPanel.setBackground(Color.BLACK);

        add(topPanel, new LinearConstraints().setWeight(2).setLinearSpace(LinearSpace.MATCH_PARENT));
        add(middlePanel, new LinearConstraints().setWeight(7).setLinearSpace(LinearSpace.MATCH_PARENT));
        add(bottomPanel, new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));

        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new LinearLayout(Orientation.VERTICAL, 0));
        infoPanel.setBackground(Color.BLACK);
        JPanel todayCommentPanel = new JPanel();
        todayCommentPanel.setLayout(new LinearLayout(Orientation.VERTICAL, 0));
        todayCommentPanel.setBackground(Color.BLACK);
       // todayCommentPanel.setBorder(new EmptyBorder(0, 70, 0, 0));

        topPanel.add(infoPanel, new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));
        topPanel.add(todayCommentPanel, new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));

        JPanel timedatePanel = new JPanel();
        timedatePanel.setLayout(new LinearLayout(Orientation.HORIZONTAL, 0));
        timedatePanel.setBackground(Color.BLACK);
        JPanel statusPanel = new JPanel();
        statusPanel.setLayout(new LinearLayout(Orientation.HORIZONTAL, 0));
        statusPanel.setBorder(new EmptyBorder(0, 0, 150, 50));
        statusPanel.setBackground(Color.BLACK);

        infoPanel.add(timedatePanel, new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));
        infoPanel.add(statusPanel, new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));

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
//        tempLabel.setText("22");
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
//        humLabel.setText("12%");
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

        commentLabel = new JLabel();
        ImageIcon commentIconImage = new ImageIcon(Const.commentIcon);
        commentIconImage.setImage(commentIconImage.getImage().getScaledInstance(450, 130, Image.SCALE_SMOOTH));
        commentLabel.setIcon(commentIconImage);
        commentLabel.setBorder(new EmptyBorder(50, 50, 50, 50));
        commentLabel.setVerticalTextPosition(SwingConstants.CENTER);
        commentLabel.setHorizontalTextPosition(SwingConstants.CENTER);
        commentLabel.setFont(new Font("HY헤드라인M", Font.BOLD, 16));
        commentLabel.setForeground(Color.WHITE);
        JLabel faceIconLabel = new JLabel();
        ImageIcon faceIconImage = new ImageIcon(Const.shock_faceIcon);
        faceIconImage.setImage(faceIconImage.getImage().getScaledInstance(90, 90, Image.SCALE_SMOOTH));
        faceIconLabel.setIcon(faceIconImage);
        faceIconLabel.setBorder(new EmptyBorder(0, 0, 100, 0));

        todayCommentPanel.add(commentLabel, new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));
        todayCommentPanel.add(faceIconLabel, new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.MATCH_PARENT));

        todayCommentPanel.setVisible(Const.isLogin);
        todayCommentPanel.setEnabled(Const.isLogin);

        ////////////////bottom panel
        if(Const.isLogin == false){
	        logInBtn = new JButton("Login");
	        logInBtn.setForeground(Color.WHITE);
	        Font f2 = new Font("ARial", Font.PLAIN, 25);
	        logInBtn.setBackground(Color.BLACK);
	        logInBtn.setFont(f2);
	        logInBtn.setBorder(BorderFactory.createLineBorder(Color.WHITE, 3));
	        logInBtn.setPreferredSize(new Dimension(150, 70));
	        logInBtn.setFocusPainted(false);
	        logInBtn.addActionListener(new MyActionListner());
	        bottomPanel.add(logInBtn, new LinearConstraints().setLinearSpace(LinearSpace.WRAP_CENTER_CONTENT));
        }
        else
        {
        	bottomPanel.setLayout(new LinearLayout(Orientation.HORIZONTAL, 0));
        	
       		JPanel makeupPanel = new JPanel();
        	bottomPanel.add(makeupPanel,new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.WRAP_CENTER_CONTENT));
        	makeupPanel.setBackground(Color.BLACK);
    		makeupBtn = new JButton("Make Up");
    		makeupBtn.setForeground(Color.WHITE);
    		makeupBtn.setBackground(Color.BLACK);
    		Font f2 = new Font("ARial",Font.PLAIN,20);
    		makeupBtn.setFont(f2);
    		makeupBtn.setBorder(BorderFactory.createLineBorder(Color.WHITE, 3));
    		makeupBtn.setPreferredSize(new Dimension(150,70));
    		makeupPanel.add(makeupBtn, new LinearConstraints().setLinearSpace(LinearSpace.WRAP_CENTER_CONTENT));
    		makeupBtn.setFocusPainted(false);
    		makeupBtn.addActionListener(new MyActionListner());
        	
    		
        	JPanel logoutPanel = new JPanel();
        	bottomPanel.add(logoutPanel,new LinearConstraints().setWeight(1).setLinearSpace(LinearSpace.WRAP_CENTER_CONTENT));
        	logoutPanel.setBackground(Color.BLACK);
        	logoutBtn = new JButton("Log Out");
        	logoutBtn.setForeground(Color.WHITE);
    		logoutBtn.setBackground(Color.BLACK);
    		logoutBtn.setFont(f2);
    		logoutBtn.setBorder(BorderFactory.createLineBorder(Color.WHITE, 3));
    		logoutBtn.setPreferredSize(new Dimension(150,70));
    		logoutPanel.add(logoutBtn, new LinearConstraints().setLinearSpace(LinearSpace.WRAP_CENTER_CONTENT));
    		logoutBtn.setFocusPainted(false);
    		logoutBtn.addActionListener(new MyActionListner());
        }

        viewInit();
    }

    private void viewInit() {
    	tt = new TimeThread();
    	tt.start();
    	wt = new Weather();
    	cm = new Comment();
    	String fontfamily = commentLabel.getFont().getFamily();
    	
        setWeatherIcon(wt.getsWeather());
        setTemp(wt.getsTemp());
        setHumidity(wt.getsHum()+"%");
        setWind(wt.getsWind()+"m/s");
        setComment("<html>"+ cm.getComment() + "</b></html>");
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

    private void setComment(String comment) {
        commentLabel.setText(comment);
    }

    class MyActionListner implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
        	tt.interrupt();
			if(e.getSource() == logoutBtn)
			{
				//ë¡œê·¸ì�¸ ì•¡ì…˜
				Const.isLogin = false;
				RootFrame.getInstance().change(new MHomePanel());
			}
			else if(e.getSource() == logInBtn)
			{
				RootFrame.getInstance().change(new SkinTypePanel());
			}
			else if(e.getSource() == makeupBtn)
			{
				RootFrame.getInstance().change(new MakeUpPanel());
			}
        }
    }
    
    public class TimeThread extends Thread{
    	
    	
    	@Override
    	public void run() {
    		while(!Thread.currentThread().interrupted())
    		{
    			TimeDate t = new TimeDate();
    			setTime(t.getTimeStr());
    			setDate("<html>"+t.getTodayStr()+"<br>"+t.getDayStr()+"</html>");
    			try {
					Thread.sleep(1000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
    		}
    	}						
    
    }
	
}

