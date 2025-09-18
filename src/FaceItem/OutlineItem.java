package FaceItem;

import java.util.ArrayList;

public class OutlineItem {
	private static OutlineItem outlineItem;

	public static OutlineItem getInstance() {
		if (outlineItem == null) {
			outlineItem = new OutlineItem();
		}
		return outlineItem;
	}
	//contour landmark
	private XYItem contour_chin;
	private XYItem contour_left1;
	private XYItem contour_left2;
	private XYItem contour_left3;
	private XYItem contour_left4;
	private XYItem contour_left5;
	private XYItem contour_left6;
	private XYItem contour_left7;
	private XYItem contour_left8;
	private XYItem contour_left9;
	private XYItem contour_right1;
	private XYItem contour_right2;
	private XYItem contour_right3;
	private XYItem contour_right4;
	private XYItem contour_right5;
	private XYItem contour_right6;
	private XYItem contour_right7;
	private XYItem contour_right8;
	private XYItem contour_right9;

	public static OutlineItem getOutlineItem() {
		return outlineItem;
	}
	public static void setOutlineItem(OutlineItem outlineItem) {
		OutlineItem.outlineItem = outlineItem;
	}
	public XYItem getContour_chin() {
		return contour_chin;
	}
	public void setContour_chin(XYItem contour_chin) {
		this.contour_chin = contour_chin;
	}
	public XYItem getContour_left1() {
		return contour_left1;
	}
	public void setContour_left1(XYItem contour_left1) {
		this.contour_left1 = contour_left1;
	}
	public XYItem getContour_left2() {
		return contour_left2;
	}
	public void setContour_left2(XYItem contour_left2) {
		this.contour_left2 = contour_left2;
	}
	public XYItem getContour_left3() {
		return contour_left3;
	}
	public void setContour_left3(XYItem contour_left3) {
		this.contour_left3 = contour_left3;
	}
	public XYItem getContour_left4() {
		return contour_left4;
	}
	public void setContour_left4(XYItem contour_left4) {
		this.contour_left4 = contour_left4;
	}
	public XYItem getContour_left5() {
		return contour_left5;
	}
	public void setContour_left5(XYItem contour_left5) {
		this.contour_left5 = contour_left5;
	}
	public XYItem getContour_left6() {
		return contour_left6;
	}
	public void setContour_left6(XYItem contour_left6) {
		this.contour_left6 = contour_left6;
	}
	public XYItem getContour_left7() {
		return contour_left7;
	}
	public void setContour_left7(XYItem contour_left7) {
		this.contour_left7 = contour_left7;
	}
	public XYItem getContour_left8() {
		return contour_left8;
	}
	public void setContour_left8(XYItem contour_left8) {
		this.contour_left8 = contour_left8;
	}
	public XYItem getContour_left9() {
		return contour_left9;
	}
	public void setContour_left9(XYItem contour_left9) {
		this.contour_left9 = contour_left9;
	}
	public XYItem getContour_right1() {
		return contour_right1;
	}
	public void setContour_right1(XYItem contour_right1) {
		this.contour_right1 = contour_right1;
	}
	public XYItem getContour_right2() {
		return contour_right2;
	}
	public void setContour_right2(XYItem contour_right2) {
		this.contour_right2 = contour_right2;
	}
	public XYItem getContour_right3() {
		return contour_right3;
	}
	public void setContour_right3(XYItem contour_right3) {
		this.contour_right3 = contour_right3;
	}
	public XYItem getContour_right4() {
		return contour_right4;
	}
	public void setContour_right4(XYItem contour_right4) {
		this.contour_right4 = contour_right4;
	}
	public XYItem getContour_right5() {
		return contour_right5;
	}
	public void setContour_right5(XYItem contour_right5) {
		this.contour_right5 = contour_right5;
	}
	public XYItem getContour_right6() {
		return contour_right6;
	}
	public void setContour_right6(XYItem contour_right6) {
		this.contour_right6 = contour_right6;
	}
	public XYItem getContour_right7() {
		return contour_right7;
	}
	public void setContour_right7(XYItem contour_right7) {
		this.contour_right7 = contour_right7;
	}
	public XYItem getContour_right8() {
		return contour_right8;
	}
	public void setContour_right8(XYItem contour_right8) {
		this.contour_right8 = contour_right8;
	}
	public XYItem getContour_right9() {
		return contour_right9;
	}
	public void setContour_right9(XYItem contour_right9) {
		this.contour_right9 = contour_right9;
	}
	
	
	public ArrayList<XYItem> getAll(){
		ArrayList<XYItem> allList = new ArrayList<>();
		allList.add(contour_chin);
		allList.add(contour_left1);
		allList.add(contour_left2);
		allList.add(contour_left3);
		allList.add(contour_left4);
		allList.add(contour_left5);
		allList.add(contour_left6);
		allList.add(contour_left7);
		allList.add(contour_left8);
		allList.add(contour_left9);
		allList.add(contour_right1);
		allList.add(contour_right2);
		allList.add(contour_right3);
		allList.add(contour_right4);
		allList.add(contour_right5);
		allList.add(contour_right6);
		allList.add(contour_right7);
		allList.add(contour_right8);
		allList.add(contour_right9);
		
		CheekItem.getInstance().setLeftCheek_1(contour_left2);
		CheekItem.getInstance().setLeftCheek_2(contour_left4);
		CheekItem.getInstance().setRightCheek_1(contour_right2);
		CheekItem.getInstance().setRightCheek_2(contour_right4);
		
		return allList;
	}
	

}
