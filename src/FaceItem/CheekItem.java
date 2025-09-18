package FaceItem;

import java.util.ArrayList;

public class CheekItem {
	
	private static CheekItem cheekItem;

	public static CheekItem getInstance() {
		if (cheekItem == null) {
			cheekItem = new CheekItem();
		}
		return cheekItem;
	}
	
	
	private XYItem leftCheek_1;	// contour_left_2
	private XYItem leftCheek_2;	// contour_left_4
	private XYItem leftCheek_3;	// nose_contour_left_2
	private XYItem leftCheek_4;	// nose_left
	
	private XYItem rightCheek_1;	// contour_right_2
	private XYItem rightCheek_2;	// contour_right_4
	private XYItem rightCheek_3;	// nose_contour_right_2
	private XYItem rightCheek_4;	// nose_right
	
	
	
	
	
	
	public XYItem getLeftCheek_1() {
		return leftCheek_1;
	}






	public void setLeftCheek_1(XYItem leftCheek_1) {
		this.leftCheek_1 = leftCheek_1;
	}






	public XYItem getLeftCheek_2() {
		return leftCheek_2;
	}






	public void setLeftCheek_2(XYItem leftCheek_2) {
		this.leftCheek_2 = leftCheek_2;
	}






	public XYItem getLeftCheek_3() {
		return leftCheek_3;
	}






	public void setLeftCheek_3(XYItem leftCheek_3) {
		this.leftCheek_3 = leftCheek_3;
	}






	public XYItem getLeftCheek_4() {
		return leftCheek_4;
	}






	public void setLeftCheek_4(XYItem leftCheek_4) {
		this.leftCheek_4 = leftCheek_4;
	}






	public XYItem getRightCheek_1() {
		return rightCheek_1;
	}






	public void setRightCheek_1(XYItem rightCheek_1) {
		this.rightCheek_1 = rightCheek_1;
	}






	public XYItem getRightCheek_2() {
		return rightCheek_2;
	}






	public void setRightCheek_2(XYItem rightCheek_2) {
		this.rightCheek_2 = rightCheek_2;
	}






	public XYItem getRightCheek_3() {
		return rightCheek_3;
	}






	public void setRightCheek_3(XYItem rightCheek_3) {
		this.rightCheek_3 = rightCheek_3;
	}






	public XYItem getRightCheek_4() {
		return rightCheek_4;
	}






	public void setRightCheek_4(XYItem rightCheek_4) {
		this.rightCheek_4 = rightCheek_4;
	}






	public ArrayList<XYItem> getAll(){
		ArrayList<XYItem> allList = new ArrayList<>();
		leftCheek_1 = OutlineItem.getInstance().getContour_left2();
		leftCheek_2 = OutlineItem.getInstance().getContour_left4();
		leftCheek_3 = NoseItem.getInstance().getNose_contour_left2();
		leftCheek_4 = NoseItem.getInstance().getNose_left();
		rightCheek_1 = OutlineItem.getInstance().getContour_right2();
		rightCheek_2 = OutlineItem.getInstance().getContour_right4();
		rightCheek_3 = NoseItem.getInstance().getNose_contour_right2();
		rightCheek_4 = NoseItem.getInstance().getNose_right();
		
		allList.add(leftCheek_1);
		allList.add(leftCheek_2);
		allList.add(leftCheek_3);
		allList.add(leftCheek_4);
		allList.add(rightCheek_1);
		allList.add(rightCheek_2);
		allList.add(rightCheek_3);
		allList.add(rightCheek_4);


		
		return allList;
	}
	
	
	

}
