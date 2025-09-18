package FaceItem;

import java.util.ArrayList;

public class EyebrowItem {
	
	private static EyebrowItem eyebrowItem;

	public static EyebrowItem getInstance() {
		if (eyebrowItem == null) {
			eyebrowItem = new EyebrowItem();
		}
		return eyebrowItem;
	}
	
	private XYItem left_eyebrow_right_corner;
	private XYItem left_eyebrow_upper_right_quarter;
	private XYItem left_eyebrow_upper_middle;
	private XYItem left_eyebrow_upper_left_quarter;
	private XYItem left_eyebrow_left_corner;
	private XYItem left_eyebrow_lower_left_quarter;
	private XYItem left_eyebrow_lower_middle;
	private XYItem left_eyebrow_lower_right_quarter;
	
	
	private XYItem right_eyebrow_left_corner;
	private XYItem right_eyebrow_upper_left_quarter;
	private XYItem right_eyebrow_upper_middle;
	private XYItem right_eyebrow_upper_right_quarter;
	private XYItem right_eyebrow_right_corner;
	private XYItem right_eyebrow_lower_right_quarter;
	private XYItem right_eyebrow_lower_middle;
	private XYItem right_eyebrow_lower_left_quarter;

	public static EyebrowItem getEyebrowItem() {
		return eyebrowItem;
	}
	public static void setEyebrowItem(EyebrowItem eyebrowItem) {
		EyebrowItem.eyebrowItem = eyebrowItem;
	}
	public XYItem getLeft_eyebrow_left_corner() {
		return left_eyebrow_left_corner;
	}
	public void setLeft_eyebrow_left_corner(XYItem left_eyebrow_left_corner) {
		this.left_eyebrow_left_corner = left_eyebrow_left_corner;
	}
	public XYItem getLeft_eyebrow_lower_left_quarter() {
		return left_eyebrow_lower_left_quarter;
	}
	public void setLeft_eyebrow_lower_left_quarter(XYItem left_eyebrow_lower_left_quarter) {
		this.left_eyebrow_lower_left_quarter = left_eyebrow_lower_left_quarter;
	}
	public XYItem getLeft_eyebrow_lower_middle() {
		return left_eyebrow_lower_middle;
	}
	public void setLeft_eyebrow_lower_middle(XYItem left_eyebrow_lower_middle) {
		this.left_eyebrow_lower_middle = left_eyebrow_lower_middle;
	}
	public XYItem getLeft_eyebrow_lower_right_quarter() {
		return left_eyebrow_lower_right_quarter;
	}
	public void setLeft_eyebrow_lower_right_quarter(XYItem left_eyebrow_lower_right_quarter) {
		this.left_eyebrow_lower_right_quarter = left_eyebrow_lower_right_quarter;
	}
	public XYItem getLeft_eyebrow_right_corner() {
		return left_eyebrow_right_corner;
	}
	public void setLeft_eyebrow_right_corner(XYItem left_eyebrow_right_corner) {
		this.left_eyebrow_right_corner = left_eyebrow_right_corner;
	}
	public XYItem getLeft_eyebrow_upper_left_quarter() {
		return left_eyebrow_upper_left_quarter;
	}
	public void setLeft_eyebrow_upper_left_quarter(XYItem left_eyebrow_upper_left_quarter) {
		this.left_eyebrow_upper_left_quarter = left_eyebrow_upper_left_quarter;
	}
	public XYItem getLeft_eyebrow_upper_middle() {
		return left_eyebrow_upper_middle;
	}
	public void setLeft_eyebrow_upper_middle(XYItem left_eyebrow_upper_middle) {
		this.left_eyebrow_upper_middle = left_eyebrow_upper_middle;
	}
	public XYItem getLeft_eyebrow_upper_right_quarter() {
		return left_eyebrow_upper_right_quarter;
	}
	public void setLeft_eyebrow_upper_right_quarter(XYItem left_eyebrow_upper_right_quarter) {
		this.left_eyebrow_upper_right_quarter = left_eyebrow_upper_right_quarter;
	}
	public XYItem getRight_eyebrow_left_corner() {
		return right_eyebrow_left_corner;
	}
	public void setRight_eyebrow_left_corner(XYItem right_eyebrow_left_corner) {
		this.right_eyebrow_left_corner = right_eyebrow_left_corner;
	}
	public XYItem getRight_eyebrow_lower_left_quarter() {
		return right_eyebrow_lower_left_quarter;
	}
	public void setRight_eyebrow_lower_left_quarter(XYItem right_eyebrow_lower_left_quarter) {
		this.right_eyebrow_lower_left_quarter = right_eyebrow_lower_left_quarter;
	}
	public XYItem getRight_eyebrow_lower_middle() {
		return right_eyebrow_lower_middle;
	}
	public void setRight_eyebrow_lower_middle(XYItem right_eyebrow_lower_middle) {
		this.right_eyebrow_lower_middle = right_eyebrow_lower_middle;
	}
	public XYItem getRight_eyebrow_lower_right_quarter() {
		return right_eyebrow_lower_right_quarter;
	}
	public void setRight_eyebrow_lower_right_quarter(XYItem right_eyebrow_lower_right_quarter) {
		this.right_eyebrow_lower_right_quarter = right_eyebrow_lower_right_quarter;
	}
	public XYItem getRight_eyebrow_right_corner() {
		return right_eyebrow_right_corner;
	}
	public void setRight_eyebrow_right_corner(XYItem right_eyebrow_right_corner) {
		this.right_eyebrow_right_corner = right_eyebrow_right_corner;
	}
	public XYItem getRight_eyebrow_upper_left_quarter() {
		return right_eyebrow_upper_left_quarter;
	}
	public void setRight_eyebrow_upper_left_quarter(XYItem right_eyebrow_upper_left_quarter) {
		this.right_eyebrow_upper_left_quarter = right_eyebrow_upper_left_quarter;
	}
	public XYItem getRight_eyebrow_upper_middle() {
		return right_eyebrow_upper_middle;
	}
	public void setRight_eyebrow_upper_middle(XYItem right_eyebrow_upper_middle) {
		this.right_eyebrow_upper_middle = right_eyebrow_upper_middle;
	}
	public XYItem getRight_eyebrow_upper_right_quarter() {
		return right_eyebrow_upper_right_quarter;
	}
	public void setRight_eyebrow_upper_right_quarter(XYItem right_eyebrow_upper_right_quarter) {
		this.right_eyebrow_upper_right_quarter = right_eyebrow_upper_right_quarter;
	}
	
	public ArrayList<XYItem> getAll(){
		ArrayList<XYItem> allList = new ArrayList<>();
		
		
		allList.add(left_eyebrow_right_corner);
		allList.add(left_eyebrow_upper_right_quarter);
		allList.add(left_eyebrow_upper_middle);
		allList.add(left_eyebrow_upper_left_quarter);
		allList.add(left_eyebrow_left_corner);
		allList.add(left_eyebrow_lower_left_quarter);
		allList.add(left_eyebrow_lower_middle);
		allList.add(left_eyebrow_lower_right_quarter);
		
		
		allList.add(right_eyebrow_left_corner);
		allList.add(right_eyebrow_upper_left_quarter);
		allList.add(right_eyebrow_upper_middle);
		allList.add(right_eyebrow_upper_right_quarter);
		allList.add(right_eyebrow_right_corner);
		allList.add(right_eyebrow_lower_right_quarter);
		allList.add(right_eyebrow_lower_middle);
		allList.add(right_eyebrow_lower_left_quarter);
		
//		for(int i = 0 ; i < allList.size() ; i++){
//			System.out.println(allList.get(i).toString() + "-   x : "+allList.get(i).x + "  , y : "+allList.get(i).y);
//		}
		return allList;
	}
	

}
