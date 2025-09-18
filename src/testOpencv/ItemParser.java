package testOpencv;

import org.json.simple.JSONObject;

import FaceItem.CheekItem;
import FaceItem.EyeItem;
import FaceItem.EyebrowItem;
import FaceItem.MouthItem;
import FaceItem.NoseItem;
import FaceItem.OutlineItem;
import FaceItem.XYItem;

public class ItemParser {
	
	private JSONObject itemObject;
	
	public ItemParser(JSONObject itemObject) {
		this.itemObject = itemObject;
	}
	
	public void parser(String objectName) {
		OutlineItem outlineItem = OutlineItem.getInstance();
		EyeItem eyeItem = EyeItem.getInstance();
		EyebrowItem eyebrowItem = EyebrowItem.getInstance();
		MouthItem mouthItem = MouthItem.getInstance();
		NoseItem noseItem = NoseItem.getInstance();
		CheekItem cheekItem = CheekItem.getInstance();
		
		outlineItem.setContour_chin(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("contour_chin")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("contour_chin")).get("y").toString())
				)
		);
		outlineItem.setContour_left1(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("contour_left1")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("contour_left1")).get("y").toString())
				)
		);
		outlineItem.setContour_left2(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("contour_left2")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("contour_left2")).get("y").toString())
				)
		);
		outlineItem.setContour_left3(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("contour_left3")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("contour_left3")).get("y").toString())
				)
		);
		outlineItem.setContour_left4(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("contour_left4")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("contour_left4")).get("y").toString())
				)
		);
		outlineItem.setContour_left5(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("contour_left5")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("contour_left5")).get("y").toString())
				)
		);
		outlineItem.setContour_left6(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("contour_left6")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("contour_left6")).get("y").toString())
				)
		);
		outlineItem.setContour_left7(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("contour_left7")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("contour_left7")).get("y").toString())
				)
		);
		outlineItem.setContour_left8(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("contour_left8")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("contour_left8")).get("y").toString())
				)
		);
		outlineItem.setContour_left9(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("contour_left9")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("contour_left9")).get("y").toString())
				)
		);
		outlineItem.setContour_right1(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("contour_right1")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("contour_right1")).get("y").toString())
				)
		);
		outlineItem.setContour_right2(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("contour_right2")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("contour_right2")).get("y").toString())
				)
		);
		outlineItem.setContour_right3(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("contour_right3")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("contour_right3")).get("y").toString())
				)
		);
		outlineItem.setContour_right4(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("contour_right4")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("contour_right4")).get("y").toString())
				)
		);
		outlineItem.setContour_right5(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("contour_right5")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("contour_right5")).get("y").toString())
				)
		);
		outlineItem.setContour_right6(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("contour_right6")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("contour_right6")).get("y").toString())
				)
		);
		outlineItem.setContour_right7(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("contour_right7")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("contour_right7")).get("y").toString())
				)
		);
		outlineItem.setContour_right8(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("contour_right8")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("contour_right8")).get("y").toString())
				)
		);
		outlineItem.setContour_right9(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("contour_right9")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("contour_right9")).get("y").toString())
				)
		);
	
		
		
		//eye item
		eyeItem.setLeft_eye_bottom(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("left_eye_bottom")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("left_eye_bottom")).get("y").toString())
				)
		);
		eyeItem.setLeft_eye_center(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("left_eye_center")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("left_eye_center")).get("y").toString())
				)
		);
		eyeItem.setLeft_eye_left_corner(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("left_eye_left_corner")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("left_eye_left_corner")).get("y").toString())
				)
		);
		eyeItem.setLeft_eye_lower_left_quarter(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("left_eye_lower_left_quarter")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("left_eye_lower_left_quarter")).get("y").toString())
				)
		);
		eyeItem.setLeft_eye_lower_right_quarter(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("left_eye_lower_right_quarter")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("left_eye_lower_right_quarter")).get("y").toString())
				)
		);
		eyeItem.setLeft_eye_pupil(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("left_eye_pupil")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("left_eye_pupil")).get("y").toString())
				)
		);
		eyeItem.setLeft_eye_right_corner(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("left_eye_right_corner")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("left_eye_right_corner")).get("y").toString())
				)
		);
		eyeItem.setLeft_eye_top(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("left_eye_top")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("left_eye_top")).get("y").toString())
				)
		);
		eyeItem.setLeft_eye_upper_left_quarter(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("left_eye_upper_left_quarter")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("left_eye_upper_left_quarter")).get("y").toString())
				)
		);
		eyeItem.setLeft_eye_upper_right_quarter(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("left_eye_upper_right_quarter")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("left_eye_upper_right_quarter")).get("y").toString())
				)
		);
		eyeItem.setRight_eye_bottom(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("right_eye_bottom")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("right_eye_bottom")).get("y").toString())
				)
		);
		eyeItem.setRight_eye_center(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("right_eye_center")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("right_eye_center")).get("y").toString())
				)
		);
		eyeItem.setRight_eye_left_corner(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("right_eye_left_corner")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("right_eye_left_corner")).get("y").toString())
				)
		);
		eyeItem.setRight_eye_lower_left_quarter(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("right_eye_lower_left_quarter")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("right_eye_lower_left_quarter")).get("y").toString())
				)
		);
		eyeItem.setRight_eye_lower_right_quarter(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("right_eye_lower_right_quarter")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("right_eye_lower_right_quarter")).get("y").toString())
				)
		);
		eyeItem.setRight_eye_pupil(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("right_eye_pupil")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("right_eye_pupil")).get("y").toString())
				)
		);
		eyeItem.setRight_eye_right_corner(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("right_eye_right_corner")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("right_eye_right_corner")).get("y").toString())
				)
		);
		eyeItem.setRight_eye_top(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("right_eye_top")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("right_eye_top")).get("y").toString())
				)
		);
		eyeItem.setRight_eye_upper_left_quarter(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("right_eye_upper_left_quarter")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("right_eye_upper_left_quarter")).get("y").toString())
				)
		);
		eyeItem.setRight_eye_upper_right_quarter(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("right_eye_upper_right_quarter")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("right_eye_upper_right_quarter")).get("y").toString())
				)
		);
		
		
		eyebrowItem.setLeft_eyebrow_left_corner(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("left_eyebrow_left_corner")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("left_eyebrow_left_corner")).get("y").toString())
				)
		);
		eyebrowItem.setLeft_eyebrow_lower_left_quarter(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("left_eyebrow_lower_left_quarter")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("left_eyebrow_lower_left_quarter")).get("y").toString())
				)
		);
		eyebrowItem.setLeft_eyebrow_lower_middle(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("left_eyebrow_lower_middle")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("left_eyebrow_lower_middle")).get("y").toString())
				)
		);
		eyebrowItem.setLeft_eyebrow_lower_right_quarter(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("left_eyebrow_lower_right_quarter")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("left_eyebrow_lower_right_quarter")).get("y").toString())
				)
		);
		eyebrowItem.setLeft_eyebrow_right_corner(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("left_eyebrow_right_corner")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("left_eyebrow_right_corner")).get("y").toString())
				)
		);
		eyebrowItem.setLeft_eyebrow_upper_left_quarter(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("left_eyebrow_upper_left_quarter")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("left_eyebrow_upper_left_quarter")).get("y").toString())
				)
		);
		eyebrowItem.setLeft_eyebrow_upper_middle(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("left_eyebrow_upper_middle")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("left_eyebrow_upper_middle")).get("y").toString())
				)
		);
		eyebrowItem.setLeft_eyebrow_upper_right_quarter(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("left_eyebrow_upper_right_quarter")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("left_eyebrow_upper_right_quarter")).get("y").toString())
				)
		);
		eyebrowItem.setRight_eyebrow_left_corner(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("right_eyebrow_left_corner")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("right_eyebrow_left_corner")).get("y").toString())
				)
		);
		eyebrowItem.setRight_eyebrow_lower_left_quarter(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("right_eyebrow_lower_left_quarter")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("right_eyebrow_lower_left_quarter")).get("y").toString())
				)
		);
		eyebrowItem.setRight_eyebrow_lower_middle(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("right_eyebrow_lower_middle")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("right_eyebrow_lower_middle")).get("y").toString())
				)
		);
		eyebrowItem.setRight_eyebrow_lower_right_quarter(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("right_eyebrow_lower_right_quarter")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("right_eyebrow_lower_right_quarter")).get("y").toString())
				)
		);
		eyebrowItem.setRight_eyebrow_right_corner(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("right_eyebrow_right_corner")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("right_eyebrow_right_corner")).get("y").toString())
				)
		);
		eyebrowItem.setRight_eyebrow_upper_left_quarter(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("right_eyebrow_upper_left_quarter")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("right_eyebrow_upper_left_quarter")).get("y").toString())
				)
		);
		eyebrowItem.setRight_eyebrow_upper_middle(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("right_eyebrow_upper_middle")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("right_eyebrow_upper_middle")).get("y").toString())
				)
		);
		eyebrowItem.setRight_eyebrow_upper_right_quarter(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("right_eyebrow_upper_right_quarter")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("right_eyebrow_upper_right_quarter")).get("y").toString())
				)
		);
		
		
		
		
		mouthItem.setMouth_left_corner(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("mouth_left_corner")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("mouth_left_corner")).get("y").toString())
				)
		);
		mouthItem.setMouth_lower_lip_bottom(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("mouth_lower_lip_bottom")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("mouth_lower_lip_bottom")).get("y").toString())
				)
		);
		mouthItem.setMouth_lower_lip_left_contour1(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("mouth_lower_lip_left_contour1")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("mouth_lower_lip_left_contour1")).get("y").toString())
				)
		);
		mouthItem.setMouth_lower_lip_left_contour2(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("mouth_lower_lip_left_contour2")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("mouth_lower_lip_left_contour2")).get("y").toString())
				)
		);
		mouthItem.setMouth_lower_lip_left_contour3(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("mouth_lower_lip_left_contour3")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("mouth_lower_lip_left_contour3")).get("y").toString())
				)
		);
		mouthItem.setMouth_lower_lip_right_contour1(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("mouth_lower_lip_right_contour1")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("mouth_lower_lip_right_contour1")).get("y").toString())
				)
		);
		mouthItem.setMouth_lower_lip_right_contour2(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("mouth_lower_lip_right_contour2")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("mouth_lower_lip_right_contour2")).get("y").toString())
				)
		);
		mouthItem.setMouth_lower_lip_right_contour3(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("mouth_lower_lip_right_contour3")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("mouth_lower_lip_right_contour3")).get("y").toString())
				)
		);
		mouthItem.setMouth_lower_lip_top(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("mouth_lower_lip_top")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("mouth_lower_lip_top")).get("y").toString())
				)
		);
		mouthItem.setMouth_right_corner(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("mouth_right_corner")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("mouth_right_corner")).get("y").toString())
				)
		);
		mouthItem.setMouth_upper_lip_bottom(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("mouth_upper_lip_bottom")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("mouth_upper_lip_bottom")).get("y").toString())
				)
		);
		mouthItem.setMouth_upper_lip_left_contour1(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("mouth_upper_lip_left_contour1")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("mouth_upper_lip_left_contour1")).get("y").toString())
				)
		);
		mouthItem.setMouth_upper_lip_left_contour2(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("mouth_upper_lip_left_contour2")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("mouth_upper_lip_left_contour2")).get("y").toString())
				)
		);
		mouthItem.setMouth_upper_lip_left_contour3(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("mouth_upper_lip_left_contour3")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("mouth_upper_lip_left_contour3")).get("y").toString())
				)
		);
		mouthItem.setMouth_upper_lip_right_contour1(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("mouth_upper_lip_right_contour1")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("mouth_upper_lip_right_contour1")).get("y").toString())
				)
		);
		mouthItem.setMouth_upper_lip_right_contour2(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("mouth_upper_lip_right_contour2")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("mouth_upper_lip_right_contour2")).get("y").toString())
				)
		);
		mouthItem.setMouth_upper_lip_right_contour3(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("mouth_upper_lip_right_contour3")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("mouth_upper_lip_right_contour3")).get("y").toString())
				)
		);
		mouthItem.setMouth_upper_lip_top(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("mouth_upper_lip_top")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("mouth_upper_lip_top")).get("y").toString())
				)
		);
		
		
		noseItem.setNose_contour_left1(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("nose_contour_left1")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("nose_contour_left1")).get("y").toString())
				)
		);
		noseItem.setNose_contour_left2(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("nose_contour_left2")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("nose_contour_left2")).get("y").toString())
				)
		);
		noseItem.setNose_contour_left3(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("nose_contour_left3")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("nose_contour_left3")).get("y").toString())
				)
		);
		noseItem.setNose_contour_lower_middle(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("nose_contour_lower_middle")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("nose_contour_lower_middle")).get("y").toString())
				)
		);
		noseItem.setNose_contour_right1(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("nose_contour_right1")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("nose_contour_right1")).get("y").toString())
				)
		);
		noseItem.setNose_contour_right2(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("nose_contour_right2")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("nose_contour_right2")).get("y").toString())
				)
		);
		noseItem.setNose_contour_right3(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("nose_contour_right3")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("nose_contour_right3")).get("y").toString())
				)
		);
		noseItem.setNose_left(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("nose_left")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("nose_left")).get("y").toString())
				)
		);
		noseItem.setNose_right(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("nose_right")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("nose_right")).get("y").toString())
				)
		);
		noseItem.setNose_tip(
				new XYItem(
						Integer.parseInt(((JSONObject)itemObject.get("nose_tip")).get("x").toString()),
						Integer.parseInt(((JSONObject)itemObject.get("nose_tip")).get("y").toString())
				)
		);
		
		
	}

}
