package InfoSet;

import java.awt.Font;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;



public class TimeDate{
	
	private String dayStr = null;
	private String todayStr = null;
	private String timeStr = null;
	
	public TimeDate()
	{
	
		Date dt = new Date();
		
		
		
		SimpleDateFormat sdTime = new SimpleDateFormat("hh:mm a");
		SimpleDateFormat sdDate = new SimpleDateFormat("MM/dd");
		SimpleDateFormat sdDay = new SimpleDateFormat("E");
		switch(sdDay.format(dt)) {
		
		case "Sun":
			dayStr = "SUN";
			break;
		case "Mon" :
			dayStr = "MON";
			break;
		case "Tue" :
			dayStr = "TUE";
			break;
		case "Wed" :
			dayStr = "WED";
			break;
		case "Thu" :
			dayStr = "THU";
			break;
		case "Fri" :
			dayStr = "FRI";
			break;
		case "Sat" :
			dayStr = "SAT";
			break;
		}

		todayStr =  sdDate.format(dt);
	
		timeStr = sdTime.format(dt);
		
	}

	public String getDayStr() {
		return dayStr;
	}

	public void setDayStr(String dayStr) {
		this.dayStr = dayStr;
	}

	public String getTodayStr() {
		return todayStr;
	}

	public void setTodayStr(String todayStr) {
		this.todayStr = todayStr;
	}

	public String getTimeStr() {
		return timeStr;
	}

	public void setTimeStr(String timeStr) {
		this.timeStr = timeStr;
	}
	
}
