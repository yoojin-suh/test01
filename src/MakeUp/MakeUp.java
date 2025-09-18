package MakeUp;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferByte;
import java.awt.image.DataBufferInt;
import java.awt.image.FilteredImageSource;
import java.awt.image.ImageFilter;
import java.awt.image.ImageProducer;
import java.awt.image.RGBImageFilter;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.swing.border.Border;

import org.omg.CORBA.TypeCode;
import org.opencv.calib3d.Calib3d;
import org.opencv.core.Core;
import org.opencv.core.CvType;
import org.opencv.core.Mat;
import org.opencv.core.MatOfPoint2f;
import org.opencv.core.Point;
import org.opencv.core.Size;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.Imgproc;
import org.opencv.osgi.OpenCVInterface;

import Const.Const;
import FaceItem.CheekItem;
import FaceItem.EyeItem;
import FaceItem.EyebrowItem;
import FaceItem.MouthItem;
import MakeupItem.CheekCoord;
import MakeupItem.EyeBrowCoord;
import MakeupItem.EyeCoord;
import MakeupItem.LipCoord;
import UI.PictureController;

public class MakeUp {
	
	public void makeUp() {
		System.loadLibrary(Core.NATIVE_LIBRARY_NAME);

		if(Const.eyeBrowIdx != 0) {
			Mat	img = Imgcodecs.imread(Const.eyebrowFiles[(Const.eyeBrowIdx-1)*2],Imgcodecs.CV_LOAD_IMAGE_UNCHANGED);
				
			Mat proj = Imgcodecs.imread(Const.faceCapture + "face.png",Imgcodecs.CV_LOAD_IMAGE_UNCHANGED);
//			Mat proj = Imgcodecs.imread(Const.filePath);
			EyeBrowCoord eyeBrowCoord = new EyeBrowCoord();
			
			List<Point> corners = new ArrayList<>();
			List<Point> target = new ArrayList<>();

			if(Const.eyeBrowIdx == 1) {
				corners.addAll(eyeBrowCoord.eyebrow_1_1);
			}else if(Const.eyeBrowIdx == 2) {
				corners.addAll(eyeBrowCoord.eyebrow_2_1);
			}else if(Const.eyeBrowIdx == 3) {
				corners.addAll(eyeBrowCoord.eyebrow_3_1);
			}else if(Const.eyeBrowIdx == 4) {
				corners.addAll(eyeBrowCoord.eyebrow_4_1);
			}

			MatOfPoint2f src = new MatOfPoint2f();
			src.fromList(corners);

			for( int i = 0 ; i < EyebrowItem.getInstance().getAll().size()/2 ; i++) {
				target.add(new Point(EyebrowItem.getInstance().getAll().get(i).x,
						EyebrowItem.getInstance().getAll().get(i).y));
			}

			MatOfPoint2f dst = new MatOfPoint2f();
			dst.fromList(target);

			Mat trans = Calib3d.findHomography(src, dst);

			Imgproc.warpPerspective(img, proj, trans, new Size(Const.resX,Const.resY));
			
			Imgcodecs.imwrite(Const.faceCapture+"tempLeftEyeBrow.png", proj);
			
			
			Mat	img_ = Imgcodecs.imread(Const.eyebrowFiles[Const.eyeBrowIdx*2-1],Imgcodecs.CV_LOAD_IMAGE_UNCHANGED);
			Mat proj_ = Imgcodecs.imread(Const.faceCapture + "face.png",Imgcodecs.CV_LOAD_IMAGE_UNCHANGED);
//			Mat proj = Imgcodecs.imread(Const.filePath);
			EyeBrowCoord eyeBrowCoord_ = new EyeBrowCoord();
			
			List<Point> corners_ = new ArrayList<>();
			List<Point> target_ = new ArrayList<>();

			if(Const.eyeBrowIdx == 1) {
				corners_.addAll(eyeBrowCoord_.eyebrow_1_2);
			}else if(Const.eyeBrowIdx == 2) {
				corners_.addAll(eyeBrowCoord_.eyebrow_2_2);
			}else if(Const.eyeBrowIdx == 3) {
				corners_.addAll(eyeBrowCoord_.eyebrow_3_2);
			}else if(Const.eyeBrowIdx == 4) {
				corners_.addAll(eyeBrowCoord_.eyebrow_4_2);
			}

			MatOfPoint2f src_ = new MatOfPoint2f();
			src_.fromList(corners_);

			for( int i = EyebrowItem.getInstance().getAll().size()/2 ; i < EyebrowItem.getInstance().getAll().size() ; i++) {
				target_.add(new Point(EyebrowItem.getInstance().getAll().get(i).x,
						EyebrowItem.getInstance().getAll().get(i).y));
			}

			MatOfPoint2f dst_ = new MatOfPoint2f();
			dst_.fromList(target_);

			Mat trans_ = Calib3d.findHomography(src_, dst_);

			Imgproc.warpPerspective(img_, proj_, trans_, new Size(Const.resX,Const.resY));
			
			Imgcodecs.imwrite(Const.faceCapture+"tempRightEyeBrow.png", proj_);
		}
		if(Const.eyeLineIdx != 0) {
			Mat img = Imgcodecs.imread(Const.eyeFiles[(Const.eyeLineIdx-1)*2],Imgcodecs.CV_LOAD_IMAGE_UNCHANGED);
			Mat proj = Imgcodecs.imread(Const.faceCapture + "face.png",Imgcodecs.CV_LOAD_IMAGE_UNCHANGED);
//			Mat proj = Imgcodecs.imread(Const.filePath);
			EyeCoord eyeCoord = new EyeCoord();
			
			List<Point> corners = new ArrayList<>();
			List<Point> target = new ArrayList<>();

			if(Const.eyeLineIdx == 1) {
				corners.addAll(eyeCoord.eye_1);
			}else if(Const.eyeLineIdx == 2) {
				corners.addAll(eyeCoord.eye_2);
			}else if(Const.eyeLineIdx == 3) {
				corners.addAll(eyeCoord.eye_3);
			}else if(Const.eyeLineIdx == 4) {
				corners.addAll(eyeCoord.eye_4);
			}

			MatOfPoint2f src = new MatOfPoint2f();
			src.fromList(corners);

			for( int i = 0 ; i < EyeItem.getInstance().getAll().size()/2 ; i++) {
				target.add(new Point(EyeItem.getInstance().getAll().get(i).x,
						EyeItem.getInstance().getAll().get(i).y));
			}

			MatOfPoint2f dst = new MatOfPoint2f();
			dst.fromList(target);

			Mat trans = Calib3d.findHomography(src, dst);

			Imgproc.warpPerspective(img, proj, trans, new Size(Const.resX,Const.resY));
			
			Imgcodecs.imwrite(Const.faceCapture+"tempLeftEyeLine.png", proj);
			
			Mat img_ = Imgcodecs.imread(Const.eyeFiles[Const.eyeLineIdx*2-1],Imgcodecs.CV_LOAD_IMAGE_UNCHANGED);
			Mat proj_ = Imgcodecs.imread(Const.faceCapture + "face.png",Imgcodecs.CV_LOAD_IMAGE_UNCHANGED);
//			Mat proj = Imgcodecs.imread(Const.filePath);
			EyeCoord eyeCoord_ = new EyeCoord();
			
			List<Point> corners_ = new ArrayList<>();
			List<Point> target_ = new ArrayList<>();

			if(Const.eyeLineIdx == 1) {
				corners_.addAll(eyeCoord_.eye_1_1);
			}else if(Const.eyeLineIdx == 2) {
				corners_.addAll(eyeCoord_.eye_2_1);
			}else if(Const.eyeLineIdx == 3) {
				corners_.addAll(eyeCoord_.eye_3_1);
			}else if(Const.eyeLineIdx == 4) {
				corners_.addAll(eyeCoord_.eye_4_1);
			}
			MatOfPoint2f src_ = new MatOfPoint2f();
			src_.fromList(corners_);

			for( int i = EyeItem.getInstance().getAll().size()/2 ; i < EyeItem.getInstance().getAll().size() ; i++) {
				target_.add(new Point(EyeItem.getInstance().getAll().get(i).x,
						EyeItem.getInstance().getAll().get(i).y));
			}

			MatOfPoint2f dst_ = new MatOfPoint2f();
			dst_.fromList(target_);

			Mat trans_ = Calib3d.findHomography(src_, dst_);

			Imgproc.warpPerspective(img_, proj_, trans_, new Size(Const.resX,Const.resY));
			
			Imgcodecs.imwrite(Const.faceCapture+"tempRightEyeLine.png", proj_);
		}
		if(Const.CheekIdx != 0) {
			Mat img = Imgcodecs.imread(Const.cheekFiles[(Const.CheekIdx-1)*2],Imgcodecs.CV_LOAD_IMAGE_UNCHANGED);
			Mat proj = Imgcodecs.imread(Const.faceCapture + "face.png",Imgcodecs.CV_LOAD_IMAGE_UNCHANGED);
//			Mat proj = Imgcodecs.imread(Const.filePath);
			CheekCoord cheekCoord = new CheekCoord();
			
			List<Point> corners = new ArrayList<>();
			List<Point> target = new ArrayList<>();
			
			if(Const.CheekIdx == 1) {
				corners.addAll(cheekCoord.cheek_1_1);
			}else if(Const.CheekIdx == 2) {
				corners.addAll(cheekCoord.cheek_2_1);
			}else if(Const.CheekIdx == 3) {
				corners.addAll(cheekCoord.cheek_3_1);
			}else if(Const.CheekIdx == 4) {
				corners.addAll(cheekCoord.cheek_4_1);
			}
			//System.out.println(corners);
			MatOfPoint2f src = new MatOfPoint2f();
			src.fromList(corners);

			for( int i = 0 ; i < CheekItem.getInstance().getAll().size()/2; i++) {
				target.add(new Point(CheekItem.getInstance().getAll().get(i).x,
						CheekItem.getInstance().getAll().get(i).y));
			}
			//System.out.println(target);
			MatOfPoint2f dst = new MatOfPoint2f();
			dst.fromList(target);

			Mat trans = Calib3d.findHomography(src, dst);

			Imgproc.warpPerspective(img, proj, trans, new Size(Const.resX,Const.resY));
			
			Imgcodecs.imwrite(Const.faceCapture+"tempLeftCheek.png", proj);
			
			Mat img_ = Imgcodecs.imread(Const.cheekFiles[Const.CheekIdx*2-1],Imgcodecs.CV_LOAD_IMAGE_UNCHANGED);
			Mat proj_ = Imgcodecs.imread(Const.faceCapture + "face.png",Imgcodecs.CV_LOAD_IMAGE_UNCHANGED);
//			Mat proj = Imgcodecs.imread(Const.filePath);
			CheekCoord cheekCoord_ = new CheekCoord();
			
			List<Point> corners_ = new ArrayList<>();
			List<Point> target_ = new ArrayList<>();

			if(Const.CheekIdx == 1) {
				corners_.addAll(cheekCoord_.cheek_1_2);
			}else if(Const.CheekIdx == 2) {
				corners_.addAll(cheekCoord_.cheek_2_2);
			}else if(Const.CheekIdx == 3) {
				corners_.addAll(cheekCoord_.cheek_3_2);
			}else if(Const.CheekIdx == 4) {
				corners_.addAll(cheekCoord_.cheek_4_2);
			}

			MatOfPoint2f src_ = new MatOfPoint2f();
			src_.fromList(corners_);

			for( int i = CheekItem.getInstance().getAll().size()/2 ; i < CheekItem.getInstance().getAll().size() ; i++) {
				target_.add(new Point(CheekItem.getInstance().getAll().get(i).x,
						CheekItem.getInstance().getAll().get(i).y));
			}

			MatOfPoint2f dst_ = new MatOfPoint2f();
			dst_.fromList(target_);

			Mat trans_ = Calib3d.findHomography(src_, dst_);

			Imgproc.warpPerspective(img_, proj_, trans_, new Size(Const.resX,Const.resY));
			
			Imgcodecs.imwrite(Const.faceCapture+"tempRightCheek.png", proj_);

		}
		if(Const.LipIdx != 0) {

			Mat img = Imgcodecs.imread(Const.lipFiles[Const.LipIdx-1],Imgcodecs.CV_LOAD_IMAGE_UNCHANGED);
			Mat proj = Imgcodecs.imread(Const.faceCapture + "face.png",Imgcodecs.CV_LOAD_IMAGE_UNCHANGED);
//			Mat proj = Imgcodecs.imread(Const.filePath);
			LipCoord lipCoord = new LipCoord();

			List<Point> corners = new ArrayList<>();
			List<Point> target = new ArrayList<>();

			for(int i = 0 ; i <lipCoord.getLip().size() ; i++) {
				corners.add(lipCoord.getLip().get(i));
			}

			MatOfPoint2f src = new MatOfPoint2f();
			src.fromList(corners);

			for( int i = 0 ; i < lipCoord.getLip().size() ; i++) {
				target.add(new Point(MouthItem.getInstance().getAll().get(i).x,
						MouthItem.getInstance().getAll().get(i).y));
			}

			MatOfPoint2f dst = new MatOfPoint2f();
			dst.fromList(target);

			Mat trans = Calib3d.findHomography(src, dst);

			Imgproc.warpPerspective(img, proj, trans, new Size(Const.resX,Const.resY));
			
			Imgcodecs.imwrite(Const.faceCapture+"tempLip.png", proj);
			
		}

		
			
		
	}
}
