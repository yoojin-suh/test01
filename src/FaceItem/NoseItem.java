package FaceItem;

import java.util.ArrayList;

public class NoseItem {
	
	private static NoseItem noseItem;

	public static NoseItem getInstance() {
		if (noseItem == null) {
			noseItem = new NoseItem();
		}
		return noseItem;
	}

	private XYItem nose_contour_left1;
	private XYItem nose_contour_left2;
	private XYItem nose_contour_left3;
	private XYItem nose_contour_lower_middle;
	private XYItem nose_contour_right1;
	private XYItem nose_contour_right2;
	private XYItem nose_contour_right3;
	private XYItem nose_left;
	private XYItem nose_right;
	private XYItem nose_tip;

	public static NoseItem getNoseItem() {
		return noseItem;
	}
	public static void setNoseItem(NoseItem noseItem) {
		NoseItem.noseItem = noseItem;
	}
	public XYItem getNose_contour_left1() {
		return nose_contour_left1;
	}
	public void setNose_contour_left1(XYItem nose_contour_left1) {
		this.nose_contour_left1 = nose_contour_left1;
	}
	public XYItem getNose_contour_left2() {
		return nose_contour_left2;
	}
	public void setNose_contour_left2(XYItem nose_contour_left2) {
		this.nose_contour_left2 = nose_contour_left2;
	}
	public XYItem getNose_contour_left3() {
		return nose_contour_left3;
	}
	public void setNose_contour_left3(XYItem nose_contour_left3) {
		this.nose_contour_left3 = nose_contour_left3;
	}
	public XYItem getNose_contour_lower_middle() {
		return nose_contour_lower_middle;
	}
	public void setNose_contour_lower_middle(XYItem nose_contour_lower_middle) {
		this.nose_contour_lower_middle = nose_contour_lower_middle;
	}
	public XYItem getNose_contour_right1() {
		return nose_contour_right1;
	}
	public void setNose_contour_right1(XYItem nose_contour_right1) {
		this.nose_contour_right1 = nose_contour_right1;
	}
	public XYItem getNose_contour_right2() {
		return nose_contour_right2;
	}
	public void setNose_contour_right2(XYItem nose_contour_right2) {
		this.nose_contour_right2 = nose_contour_right2;
	}
	public XYItem getNose_contour_right3() {
		return nose_contour_right3;
	}
	public void setNose_contour_right3(XYItem nose_contour_right3) {
		this.nose_contour_right3 = nose_contour_right3;
	}
	public XYItem getNose_left() {
		return nose_left;
	}
	public void setNose_left(XYItem nose_left) {
		this.nose_left = nose_left;
	}
	public XYItem getNose_right() {
		return nose_right;
	}
	public void setNose_right(XYItem nose_right) {
		this.nose_right = nose_right;
	}
	public XYItem getNose_tip() {
		return nose_tip;
	}
	public void setNose_tip(XYItem nose_tip) {
		this.nose_tip = nose_tip;
	}


	
	public ArrayList<XYItem> getAll(){
		ArrayList<XYItem> allList = new ArrayList<>();
		allList.add(nose_contour_left1);
		allList.add(nose_contour_left2);
		allList.add(nose_contour_left3);
		allList.add(nose_contour_lower_middle);
		allList.add(nose_contour_right1);
		allList.add(nose_contour_right2);
		allList.add(nose_contour_right3);
		allList.add(nose_left);
		allList.add(nose_right);
		allList.add(nose_tip);

		return allList;
	}

}
