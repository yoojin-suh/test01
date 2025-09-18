package MakeupItem;

import java.util.ArrayList;

import org.opencv.core.Point;

public class LipCoord {
	
	private static LipCoord lipCoord;

	public static LipCoord getInstance() {
		if (lipCoord == null) {
			lipCoord = new LipCoord();
		}
		return lipCoord;
	}

	
	private ArrayList<Point> Lip = new ArrayList<>();
	
	public LipCoord() {
//		
//	      Lip.add(new Point(5, 12));
//	      Lip.add(new Point(18, 5));//@
//	      Lip.add(new Point(29, 2));
//	      Lip.add(new Point(43, 7));
//	      Lip.add(new Point(50, 2));
//	      Lip.add(new Point(65, 4));//@
//	      Lip.add(new Point(82, 9));
////	      Lip.add(new Point(65, 12));
//	      Lip.add(new Point(76, 18));//@
//	      Lip.add(new Point(62, 28));
////	      Lip.add(new Point(56, 28));
////	      Lip.add(new Point(44, 15));
////	      Lip.add(new Point(42, 15));
//	      Lip.add(new Point(45, 29));
//	      Lip.add(new Point(26, 26));
//	      Lip.add(new Point(15, 24));//@
////	      Lip.add(new Point(32, 15));
////	      Lip.add(new Point(25, 13));
	      
	      
	      
	      Lip.add(new Point(8,17));
	      Lip.add(new Point(19,11));
	      Lip.add(new Point(32,7));
	      Lip.add(new Point(43,10));
	      Lip.add(new Point(55,7));
	      Lip.add(new Point(70,11));
	      Lip.add(new Point(81,17));
	      Lip.add(new Point(72,25));
	      Lip.add(new Point(56,29));
	      Lip.add(new Point(44,30));
	      Lip.add(new Point(31,29));
	      Lip.add(new Point(18,25));
		
	}

	public ArrayList<Point> getLip() {
		return Lip;
	}

	public void setLip(ArrayList<Point> lip) {
		Lip = lip;
	}
	
	
}
