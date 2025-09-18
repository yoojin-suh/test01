package MakeupItem;

import java.util.ArrayList;

import org.opencv.core.Point;

public class EyeCoord {

	public ArrayList<Point> eye_1 = new ArrayList<>();
	public ArrayList<Point> eye_1_1 = new ArrayList<>();
	public ArrayList<Point> eye_2 = new ArrayList<>();
	public ArrayList<Point> eye_2_1 = new ArrayList<>();
	public ArrayList<Point> eye_3 = new ArrayList<>();
	public ArrayList<Point> eye_3_1 = new ArrayList<>();
	public ArrayList<Point> eye_4 = new ArrayList<>();
	public ArrayList<Point> eye_4_1 = new ArrayList<>();

	public EyeCoord() {
		 eye_1.add(new Point(283, 68));
		 eye_1.add(new Point(228, 39));
		 eye_1.add(new Point(166, 27));
		 eye_1.add(new Point(105, 43));
		 eye_1.add(new Point(67, 78));
		 
		 eye_1_1.add(new Point(15, 69));
		 eye_1_1.add(new Point(70, 40));
		 eye_1_1.add(new Point(133, 27));
		 eye_1_1.add(new Point(192, 43));
		 eye_1_1.add(new Point(239, 83));
		 
		 eye_2.add(new Point(286, 71));
		 eye_2.add(new Point(238, 44));
		 eye_2.add(new Point(185, 31));
		 eye_2.add(new Point(117, 49));
		 eye_2.add(new Point(72,78));
		 
		 eye_2_1.add(new Point(13, 72));
		 eye_2_1.add(new Point(64, 44));
		 eye_2_1.add(new Point(120, 31));
		 eye_2_1.add(new Point(180, 47));
		 eye_2_1.add(new Point(225, 76));
		 
		 eye_3.add(new Point(284, 76));
		 eye_3.add(new Point(235, 46));
		 eye_3.add(new Point(180, 31));
		 eye_3.add(new Point(121, 47));
		 eye_3.add(new Point(77, 74));
		 
		 eye_3_1.add(new Point(16, 75));
		 eye_3_1.add(new Point(64, 42));
		 eye_3_1.add(new Point(135, 31));
		 eye_3_1.add(new Point(190, 50));
		 eye_3_1.add(new Point(228, 77));
		 
		 eye_4.add(new Point(291, 72));
		 eye_4.add(new Point(239, 40));
		 eye_4.add(new Point(180, 26));
		 eye_4.add(new Point(115, 42));
		 eye_4.add(new Point(77, 73));
		 
		 eye_4_1.add(new Point(7, 72));
		 eye_4_1.add(new Point(58, 40));
		 eye_4_1.add(new Point(120, 26));
		 eye_4_1.add(new Point(189, 44));
		 eye_4_1.add(new Point(224, 74));
	}
}
