package MakeupItem;

import java.util.ArrayList;

import org.opencv.core.Point;

public class EyeBrowCoord {
	
	public ArrayList<Point> eyebrow_1_1 = new ArrayList<>();
	public ArrayList<Point> eyebrow_1_2 = new ArrayList<>();
	public ArrayList<Point> eyebrow_2_1 = new ArrayList<>();
	public ArrayList<Point> eyebrow_2_2 = new ArrayList<>();
	public ArrayList<Point> eyebrow_3_1 = new ArrayList<>();
	public ArrayList<Point> eyebrow_3_2 = new ArrayList<>();
	public ArrayList<Point> eyebrow_4_1 = new ArrayList<>();
	public ArrayList<Point> eyebrow_4_2 = new ArrayList<>();
	
	public EyeBrowCoord(){
		eyebrow_1_1.add(new Point(58, 12));
	    eyebrow_1_1.add(new Point(47, 4));
	    eyebrow_1_1.add(new Point(29, 2));
	    eyebrow_1_1.add(new Point(18, 2));
	    eyebrow_1_1.add(new Point(2, 12));
	    eyebrow_1_1.add(new Point(17, 7));
	    eyebrow_1_1.add(new Point(30, 6));
	    eyebrow_1_1.add(new Point(40, 10));
	    
	    eyebrow_1_2.add(new Point(0, 11));
	    eyebrow_1_2.add(new Point(13, 3));
	    eyebrow_1_2.add(new Point(30, 0));
	    eyebrow_1_2.add(new Point(48, 4));
	    eyebrow_1_2.add(new Point(59, 14));
	    eyebrow_1_2.add(new Point(45, 9));
	    eyebrow_1_2.add(new Point(31, 7));
	    eyebrow_1_2.add(new Point(13, 11));
	    

	    eyebrow_2_1.add(new Point(55, 10));
	    eyebrow_2_1.add(new Point(46, 5));
	    eyebrow_2_1.add(new Point(27, 0));
	    eyebrow_2_1.add(new Point(12, 3));
	    eyebrow_2_1.add(new Point(1, 10));
	    eyebrow_2_1.add(new Point(14, 8));
	    eyebrow_2_1.add(new Point(27, 7));
	    eyebrow_2_1.add(new Point(40, 9));
	
	    eyebrow_2_2.add(new Point(1, 10));
	    eyebrow_2_2.add(new Point(13, 5));
	    eyebrow_2_2.add(new Point(28, 1));
	    eyebrow_2_2.add(new Point(43, 2));
	    eyebrow_2_2.add(new Point(57, 11));
	    eyebrow_2_2.add(new Point(46, 8));
	    eyebrow_2_2.add(new Point(31, 7));
	    eyebrow_2_2.add(new Point(15, 9));
	
//	    eyebrow_3_1.add(new Point(57, 11));
//	    eyebrow_3_1.add(new Point(47, 4));
//	    eyebrow_3_1.add(new Point(32, 2));
//	    eyebrow_3_1.add(new Point(19, 2));
//	    eyebrow_3_1.add(new Point(2, 7));
//	    eyebrow_3_1.add(new Point(21, 7));
//	    eyebrow_3_1.add(new Point(34, 8));
//	    eyebrow_3_1.add(new Point(48, 10));  
//	    
//	    eyebrow_3_2.add(new Point(2, 11));
//	    eyebrow_3_2.add(new Point(12, 4));
//	    eyebrow_3_2.add(new Point(26, 2));
//	    eyebrow_3_2.add(new Point(40, 3));
//	    eyebrow_3_2.add(new Point(57, 7));
//	    eyebrow_3_2.add(new Point(39, 7));
//	    eyebrow_3_2.add(new Point(24, 8));
//	    eyebrow_3_2.add(new Point(12, 10));
	    
	    eyebrow_3_1.add(new Point(61,12));
	    eyebrow_3_1.add(new Point(49,6));
	    eyebrow_3_1.add(new Point(33,8));
	    eyebrow_3_1.add(new Point(20,9));
	    eyebrow_3_1.add(new Point(3,14));
	    eyebrow_3_1.add(new Point(20,14));
	    eyebrow_3_1.add(new Point(33,14));
	    eyebrow_3_1.add(new Point(49,14));
	    

	    eyebrow_3_2.add(new Point(5,13));
	    eyebrow_3_2.add(new Point(17,6));
	    eyebrow_3_2.add(new Point(33,8));
	    eyebrow_3_2.add(new Point(46,9));
	    eyebrow_3_2.add(new Point(62,13));
	    eyebrow_3_2.add(new Point(47,14));
	    eyebrow_3_2.add(new Point(33,13));
	    eyebrow_3_2.add(new Point(17,14));
	    
	    
	
	    eyebrow_4_1.add(new Point(56, 13));
	    eyebrow_4_1.add(new Point(45, 4));
	    eyebrow_4_1.add(new Point(30, 2));
	    eyebrow_4_1.add(new Point(17, 1));
	    eyebrow_4_1.add(new Point(1, 10));
	    eyebrow_4_1.add(new Point(18, 8));
	    eyebrow_4_1.add(new Point(31, 10));
	    eyebrow_4_1.add(new Point(45, 12));
	  
	    eyebrow_4_2.add(new Point(3, 13));
	    eyebrow_4_2.add(new Point(15, 4));
	    eyebrow_4_2.add(new Point(29, 2));
	    eyebrow_4_2.add(new Point(42, 1));
	    eyebrow_4_2.add(new Point(57, 11));
	    eyebrow_4_2.add(new Point(41, 8));
	    eyebrow_4_2.add(new Point(28, 10));
	    eyebrow_4_2.add(new Point(14, 12));

	}


}
