package FaceItem;

import java.util.ArrayList;

public class MouthItem {
	
	private static MouthItem mouthItem;

	public static MouthItem getInstance() {
		if (mouthItem == null) {
			mouthItem = new MouthItem();
		}
		return mouthItem;
	}
	
	private XYItem mouth_left_corner;
	private XYItem mouth_lower_lip_bottom;
	private XYItem mouth_lower_lip_left_contour1;
	private XYItem mouth_lower_lip_left_contour2;
	private XYItem mouth_lower_lip_left_contour3;
	private XYItem mouth_lower_lip_right_contour1;
	private XYItem mouth_lower_lip_right_contour2;
	private XYItem mouth_lower_lip_right_contour3;
	private XYItem mouth_lower_lip_top;
	private XYItem mouth_right_corner;
	private XYItem mouth_upper_lip_bottom;
	private XYItem mouth_upper_lip_left_contour1;
	private XYItem mouth_upper_lip_left_contour2;
	private XYItem mouth_upper_lip_left_contour3;
	private XYItem mouth_upper_lip_right_contour1;
	private XYItem mouth_upper_lip_right_contour2;
	private XYItem mouth_upper_lip_right_contour3;
	private XYItem mouth_upper_lip_top;

	public static MouthItem getMouthItem() {
		return mouthItem;
	}
	public static void setMouthItem(MouthItem mouthItem) {
		MouthItem.mouthItem = mouthItem;
	}
	public XYItem getMouth_left_corner() {
		return mouth_left_corner;
	}
	public void setMouth_left_corner(XYItem mouth_left_corner) {
		this.mouth_left_corner = mouth_left_corner;
	}
	public XYItem getMouth_lower_lip_bottom() {
		return mouth_lower_lip_bottom;
	}
	public void setMouth_lower_lip_bottom(XYItem mouth_lower_lip_bottom) {
		this.mouth_lower_lip_bottom = mouth_lower_lip_bottom;
	}
	public XYItem getMouth_lower_lip_left_contour1() {
		return mouth_lower_lip_left_contour1;
	}
	public void setMouth_lower_lip_left_contour1(XYItem mouth_lower_lip_left_contour1) {
		this.mouth_lower_lip_left_contour1 = mouth_lower_lip_left_contour1;
	}
	public XYItem getMouth_lower_lip_left_contour2() {
		return mouth_lower_lip_left_contour2;
	}
	public void setMouth_lower_lip_left_contour2(XYItem mouth_lower_lip_left_contour2) {
		this.mouth_lower_lip_left_contour2 = mouth_lower_lip_left_contour2;
	}
	public XYItem getMouth_lower_lip_left_contour3() {
		return mouth_lower_lip_left_contour3;
	}
	public void setMouth_lower_lip_left_contour3(XYItem mouth_lower_lip_left_contour3) {
		this.mouth_lower_lip_left_contour3 = mouth_lower_lip_left_contour3;
	}
	public XYItem getMouth_lower_lip_right_contour1() {
		return mouth_lower_lip_right_contour1;
	}
	public void setMouth_lower_lip_right_contour1(XYItem mouth_lower_lip_right_contour1) {
		this.mouth_lower_lip_right_contour1 = mouth_lower_lip_right_contour1;
	}
	public XYItem getMouth_lower_lip_right_contour2() {
		return mouth_lower_lip_right_contour2;
	}
	public void setMouth_lower_lip_right_contour2(XYItem mouth_lower_lip_right_contour2) {
		this.mouth_lower_lip_right_contour2 = mouth_lower_lip_right_contour2;
	}
	public XYItem getMouth_lower_lip_right_contour3() {
		return mouth_lower_lip_right_contour3;
	}
	public void setMouth_lower_lip_right_contour3(XYItem mouth_lower_lip_right_contour3) {
		this.mouth_lower_lip_right_contour3 = mouth_lower_lip_right_contour3;
	}
	public XYItem getMouth_lower_lip_top() {
		return mouth_lower_lip_top;
	}
	public void setMouth_lower_lip_top(XYItem mouth_lower_lip_top) {
		this.mouth_lower_lip_top = mouth_lower_lip_top;
	}
	public XYItem getMouth_right_corner() {
		return mouth_right_corner;
	}
	public void setMouth_right_corner(XYItem mouth_right_corner) {
		this.mouth_right_corner = mouth_right_corner;
	}
	public XYItem getMouth_upper_lip_bottom() {
		return mouth_upper_lip_bottom;
	}
	public void setMouth_upper_lip_bottom(XYItem mouth_upper_lip_bottom) {
		this.mouth_upper_lip_bottom = mouth_upper_lip_bottom;
	}
	public XYItem getMouth_upper_lip_left_contour1() {
		return mouth_upper_lip_left_contour1;
	}
	public void setMouth_upper_lip_left_contour1(XYItem mouth_upper_lip_left_contour1) {
		this.mouth_upper_lip_left_contour1 = mouth_upper_lip_left_contour1;
	}
	public XYItem getMouth_upper_lip_left_contour2() {
		return mouth_upper_lip_left_contour2;
	}
	public void setMouth_upper_lip_left_contour2(XYItem mouth_upper_lip_left_contour2) {
		this.mouth_upper_lip_left_contour2 = mouth_upper_lip_left_contour2;
	}
	public XYItem getMouth_upper_lip_left_contour3() {
		return mouth_upper_lip_left_contour3;
	}
	public void setMouth_upper_lip_left_contour3(XYItem mouth_upper_lip_left_contour3) {
		this.mouth_upper_lip_left_contour3 = mouth_upper_lip_left_contour3;
	}
	public XYItem getMouth_upper_lip_right_contour1() {
		return mouth_upper_lip_right_contour1;
	}
	public void setMouth_upper_lip_right_contour1(XYItem mouth_upper_lip_right_contour1) {
		this.mouth_upper_lip_right_contour1 = mouth_upper_lip_right_contour1;
	}
	public XYItem getMouth_upper_lip_right_contour2() {
		return mouth_upper_lip_right_contour2;
	}
	public void setMouth_upper_lip_right_contour2(XYItem mouth_upper_lip_right_contour2) {
		this.mouth_upper_lip_right_contour2 = mouth_upper_lip_right_contour2;
	}
	public XYItem getMouth_upper_lip_right_contour3() {
		return mouth_upper_lip_right_contour3;
	}
	public void setMouth_upper_lip_right_contour3(XYItem mouth_upper_lip_right_contour3) {
		this.mouth_upper_lip_right_contour3 = mouth_upper_lip_right_contour3;
	}
	public XYItem getMouth_upper_lip_top() {
		return mouth_upper_lip_top;
	}
	public void setMouth_upper_lip_top(XYItem mouth_upper_lip_top) {
		this.mouth_upper_lip_top = mouth_upper_lip_top;
	}

	public ArrayList<XYItem> getAll(){
		ArrayList<XYItem> allList = new ArrayList<>();
		allList.add(mouth_left_corner);
		allList.add(mouth_upper_lip_left_contour2);//@
		allList.add(mouth_upper_lip_left_contour1);
		allList.add(mouth_upper_lip_top);
		allList.add(mouth_upper_lip_right_contour1);
		allList.add(mouth_upper_lip_right_contour2);//@
		allList.add(mouth_right_corner);
//		allList.add(mouth_lower_lip_right_contour1);
		allList.add(mouth_lower_lip_right_contour2);//@
		allList.add(mouth_lower_lip_right_contour3);
//		allList.add(mouth_upper_lip_right_contour3);
//		allList.add(mouth_upper_lip_bottom);
//		allList.add(mouth_lower_lip_top);
		allList.add(mouth_lower_lip_bottom);
		allList.add(mouth_lower_lip_left_contour3);
		allList.add(mouth_lower_lip_left_contour2);//@
//		allList.add(mouth_upper_lip_left_contour3);
//		allList.add(mouth_lower_lip_left_contour1);
		
		
		return allList;
	}

}
