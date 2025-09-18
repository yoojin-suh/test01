package FaceItem;

import java.util.ArrayList;

public class EyeItem {
	
	private static EyeItem eyeItem;

	public static EyeItem getInstance() {
		if (eyeItem == null) {
			eyeItem = new EyeItem();
		}
		return eyeItem;
	}
	
	// eye landmark
	private XYItem left_eye_bottom;
	private XYItem left_eye_center;
	private XYItem left_eye_left_corner;
	private XYItem left_eye_lower_left_quarter;
	private XYItem left_eye_lower_right_quarter;
	private XYItem left_eye_pupil;
	private XYItem left_eye_right_corner;
	private XYItem left_eye_top;
	private XYItem left_eye_upper_left_quarter;
	private XYItem left_eye_upper_right_quarter;
	
	private XYItem right_eye_bottom;
	private XYItem right_eye_center;
	private XYItem right_eye_left_corner;
	private XYItem right_eye_lower_left_quarter;
	private XYItem right_eye_lower_right_quarter;
	private XYItem right_eye_pupil;
	private XYItem right_eye_right_corner;
	private XYItem right_eye_top;
	private XYItem right_eye_upper_left_quarter;
	private XYItem right_eye_upper_right_quarter;

	public static EyeItem getEyeItem() {
		return eyeItem;
	}
	public static void setEyeItem(EyeItem eyeItem) {
		EyeItem.eyeItem = eyeItem;
	}
	public XYItem getLeft_eye_bottom() {
		return left_eye_bottom;
	}
	public void setLeft_eye_bottom(XYItem left_eye_bottom) {
		this.left_eye_bottom = left_eye_bottom;
	}
	public XYItem getLeft_eye_center() {
		return left_eye_center;
	}
	public void setLeft_eye_center(XYItem left_eye_center) {
		this.left_eye_center = left_eye_center;
	}
	public XYItem getLeft_eye_left_corner() {
		return left_eye_left_corner;
	}
	public void setLeft_eye_left_corner(XYItem left_eye_left_corner) {
		this.left_eye_left_corner = left_eye_left_corner;
	}
	public XYItem getLeft_eye_lower_left_quarter() {
		return left_eye_lower_left_quarter;
	}
	public void setLeft_eye_lower_left_quarter(XYItem left_eye_lower_left_quarter) {
		this.left_eye_lower_left_quarter = left_eye_lower_left_quarter;
	}
	public XYItem getLeft_eye_lower_right_quarter() {
		return left_eye_lower_right_quarter;
	}
	public void setLeft_eye_lower_right_quarter(XYItem left_eye_lower_right_quarter) {
		this.left_eye_lower_right_quarter = left_eye_lower_right_quarter;
	}
	public XYItem getLeft_eye_pupil() {
		return left_eye_pupil;
	}
	public void setLeft_eye_pupil(XYItem left_eye_pupil) {
		this.left_eye_pupil = left_eye_pupil;
	}
	public XYItem getLeft_eye_right_corner() {
		return left_eye_right_corner;
	}
	public void setLeft_eye_right_corner(XYItem left_eye_right_corner) {
		this.left_eye_right_corner = left_eye_right_corner;
	}
	public XYItem getLeft_eye_top() {
		return left_eye_top;
	}
	public void setLeft_eye_top(XYItem left_eye_top) {
		this.left_eye_top = left_eye_top;
	}
	public XYItem getLeft_eye_upper_left_quarter() {
		return left_eye_upper_left_quarter;
	}
	public void setLeft_eye_upper_left_quarter(XYItem left_eye_upper_left_quarter) {
		this.left_eye_upper_left_quarter = left_eye_upper_left_quarter;
	}
	public XYItem getLeft_eye_upper_right_quarter() {
		return left_eye_upper_right_quarter;
	}
	public void setLeft_eye_upper_right_quarter(XYItem left_eye_upper_right_quarter) {
		this.left_eye_upper_right_quarter = left_eye_upper_right_quarter;
	}
	public XYItem getRight_eye_bottom() {
		return right_eye_bottom;
	}
	public void setRight_eye_bottom(XYItem right_eye_bottom) {
		this.right_eye_bottom = right_eye_bottom;
	}
	public XYItem getRight_eye_center() {
		return right_eye_center;
	}
	public void setRight_eye_center(XYItem right_eye_center) {
		this.right_eye_center = right_eye_center;
	}
	public XYItem getRight_eye_left_corner() {
		return right_eye_left_corner;
	}
	public void setRight_eye_left_corner(XYItem right_eye_left_corner) {
		this.right_eye_left_corner = right_eye_left_corner;
	}
	public XYItem getRight_eye_lower_left_quarter() {
		return right_eye_lower_left_quarter;
	}
	public void setRight_eye_lower_left_quarter(XYItem right_eye_lower_left_quarter) {
		this.right_eye_lower_left_quarter = right_eye_lower_left_quarter;
	}
	public XYItem getRight_eye_lower_right_quarter() {
		return right_eye_lower_right_quarter;
	}
	public void setRight_eye_lower_right_quarter(XYItem right_eye_lower_right_quarter) {
		this.right_eye_lower_right_quarter = right_eye_lower_right_quarter;
	}
	public XYItem getRight_eye_pupil() {
		return right_eye_pupil;
	}
	public void setRight_eye_pupil(XYItem right_eye_pupil) {
		this.right_eye_pupil = right_eye_pupil;
	}
	public XYItem getRight_eye_right_corner() {
		return right_eye_right_corner;
	}
	public void setRight_eye_right_corner(XYItem right_eye_right_corner) {
		this.right_eye_right_corner = right_eye_right_corner;
	}
	public XYItem getRight_eye_top() {
		return right_eye_top;
	}
	public void setRight_eye_top(XYItem right_eye_top) {
		this.right_eye_top = right_eye_top;
	}
	public XYItem getRight_eye_upper_left_quarter() {
		return right_eye_upper_left_quarter;
	}
	public void setRight_eye_upper_left_quarter(XYItem right_eye_upper_left_quarter) {
		this.right_eye_upper_left_quarter = right_eye_upper_left_quarter;
	}
	public XYItem getRight_eye_upper_right_quarter() {
		return right_eye_upper_right_quarter;
	}
	public void setRight_eye_upper_right_quarter(XYItem right_eye_upper_right_quarter) {
		this.right_eye_upper_right_quarter = right_eye_upper_right_quarter;
	}

	
	public ArrayList<XYItem> getAll(){
		ArrayList<XYItem> allList = new ArrayList<>();

		allList.add(left_eye_right_corner);
		allList.add(left_eye_upper_right_quarter);
		allList.add(left_eye_top);
		allList.add(left_eye_upper_left_quarter);
		allList.add(left_eye_left_corner);
		
//		allList.add(left_eye_bottom);
//		allList.add(left_eye_center);
//		allList.add(left_eye_lower_left_quarter);
//		allList.add(left_eye_lower_right_quarter);
//		allList.add(left_eye_pupil);
		
		
		
		allList.add(right_eye_left_corner);
		allList.add(right_eye_upper_left_quarter);
		allList.add(right_eye_top);
		allList.add(right_eye_upper_right_quarter);
		allList.add(right_eye_right_corner);
		
//		allList.add(right_eye_bottom);
//		allList.add(right_eye_center);
//		allList.add(right_eye_lower_left_quarter);
//		allList.add(right_eye_lower_right_quarter);
//		allList.add(right_eye_pupil);

		
		return allList;
	}

}
