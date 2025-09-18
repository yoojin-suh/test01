package InfoSet;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class Weather {

	private String sTemp = null;
	private String sHum = null;
	private String sWind = null;
	private String sWeather = null;

	public Weather() {
		try {
			String lon = "126.633490"; // 浵
			String lat = "37.374458"; //

			// OpenAPI call ϴ URL
			String urlstr = "http://api.openweathermap.org/data/2.5/weather?" + "lat=" + lat + "&lon=" + lon
					+ "&appid=9feac67b37fb4b403fad12f9e6e08d28"; // Ű
			URL url = new URL(urlstr);
			BufferedReader bf;
			String line;
			String result = "";

			bf = new BufferedReader(new InputStreamReader(url.openStream()));

			while ((line = bf.readLine()) != null) {
				result = result.concat(line);

			}

			// JSON
			JSONParser jsonParser = new JSONParser();
			JSONObject jsonObj = (JSONObject) jsonParser.parse(result);

			JSONArray weatherArray = (JSONArray) jsonObj.get("weather");
			JSONObject obj1 = (JSONObject) weatherArray.get(0);
			sWeather = (String) obj1.get("main");


			JSONObject mainArray1 = (JSONObject) jsonObj.get("main");
			double ktemp = Double.parseDouble(mainArray1.get("temp").toString());
			double temp = (ktemp - 273.15);
			double temp2 = Double.parseDouble(String.format("%.1f", temp));
			sTemp = String.valueOf(temp2);


			//
			JSONObject mainArray2 = (JSONObject) jsonObj.get("main");
			double hum = Double.parseDouble(mainArray2.get("humidity").toString());
			double hum2 = Double.parseDouble(String.format("%.0f", hum));
			sHum = String.valueOf(hum2);


			JSONObject mainArray3 = (JSONObject) jsonObj.get("wind");
			double wind = Double.parseDouble(mainArray3.get("speed").toString());
			double wind2 = Double.parseDouble(String.format("%.1f", wind));
			sWind = String.valueOf(wind2);

			bf.close();

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	public String getsTemp() {
		return sTemp;
	}

	public void setsTemp(String sTemp) {
		this.sTemp = sTemp;
	}

	public String getsHum() {
		return sHum;
	}

	public void setsHum(String sHum) {
		this.sHum = sHum;
	}

	public String getsWind() {
		return sWind;
	}

	public void setsWind(String sWind) {
		this.sWind = sWind;
	}

	public String getsWeather() {
		return sWeather;
	}

	public void setsWeather(String sWeather) {
		this.sWeather = sWeather;
	}

}
