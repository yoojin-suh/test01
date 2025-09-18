package Const;

public class Const {
	
	public static double resX = 960;
	public static double resY = 720;
	
    public static boolean isLogin = false;
    public static String skinType = "";
    public static boolean eyeMakeUpFlag = false;
    public static boolean eyebrowMakeUpFlag = false;
    public static boolean cheekMakeUpFlag = false;
    public static boolean lipMakeUpFlag = false;
    
    public static final int webCamWidth = 640;
    public static final int webCamHeight = 480;
    
    public static int eyeBrowIdx = 0;
    public static int eyeLineIdx = 0;
    public static int CheekIdx = 0;
    public static int LipIdx = 0;
    
    
	public static final String rootPath = "C:\\Users\\lattepanda\\Desktop\\source\\testOpencv\\";
	public static final String filePath = rootPath + "ljh.jpg";
//	public static final String filePath = "C:/Users/sh511-solotop/workspace/testOpencv/ljh.jpg";
	
	public static int screenWidth = 0;
	public static int screenHeight = 0;
	
	public static int faceNumber = 0;
	
	public static final String tempFacePath = rootPath + "res\\makeUpFace\\";
	
	
	public static final int layoutBorderSize = 50;

	//icon path
    public static final String commentIcon = rootPath + "res\\comment.png";
    public static final String shock_faceIcon = rootPath + "res\\shock_face.png";
    public static final String cameraIcon = rootPath + "res/camera.png";

	public static final String humidityIcon = rootPath + "res\\humidity.png";
	public static final String celsiusIcon = rootPath + "res\\celsius.png";
    public static final String windIcon = rootPath + "res\\wind.png";
	public static final String sunnyIcon = rootPath + "res\\sunny.png";
	public static final String cloudyIcon = rootPath + "res\\cloudy.png";
	public static final String rainyIcon = rootPath + "res\\rainy.png";
	public static final String snowIcon = rootPath + "res\\snow.png";
	public static final String faceCapture = rootPath + "res\\faceCapture\\";
	
	
	public static final String eyebrowIcon = rootPath + "res\\eyebrow1.png";
	public static final String eyeIcon = rootPath + "res\\eye1.png";
	public static final String cheekIcon = rootPath + "res\\cheek1.png";
	public static final String lipIcon = rootPath + "res\\lip1.png";
	
	public static final String eyeIcon1 = rootPath + "res\\makeuptool\\eyeline\\1.png";
	public static final String eyeIcon2 = rootPath + "res\\makeuptool\\eyeline\\2.png";
	public static final String eyeIcon3 = rootPath + "res\\makeuptool\\eyeline\\3.png";
	public static final String eyeIcon4 = rootPath + "res\\makeuptool\\eyeline\\5.png";
	
	public static final String eyebrowIcon1 = rootPath + "res\\makeuptool\\eyebrow\\eyebrow1_1.png";
	public static final String eyebrowIcon2 = rootPath + "res\\makeuptool\\eyebrow\\eyebrow2_1.png";
	public static final String eyebrowIcon3 = rootPath + "res\\makeuptool\\eyebrow\\eyebrow3_1.png";
	public static final String eyebrowIcon4 = rootPath + "res\\makeuptool\\eyebrow\\eyebrow4_1.png";
	
	
	//makeup image file path
	
	public static final String cheekIcon1_1 = rootPath + "res\\makeuptool\\cheek\\cheek_1_1.png";
	public static final String cheekIcon1_2 = rootPath + "res\\makeuptool\\cheek\\cheek_1_2.png";
	public static final String cheekIcon2_1 = rootPath + "res\\makeuptool\\cheek\\cheek_2_1.png";
	public static final String cheekIcon2_2 = rootPath + "res\\makeuptool\\cheek\\cheek_2_2.png";
	public static final String cheekIcon3_1 = rootPath + "res\\makeuptool\\cheek\\cheek_3_1.png";
	public static final String cheekIcon3_2 = rootPath + "res\\makeuptool\\cheek\\cheek_3_2.png";
	public static final String cheekIcon4_1 = rootPath + "res\\makeuptool\\cheek\\cheek_4_1.png";
	public static final String cheekIcon4_2 = rootPath + "res\\makeuptool\\cheek\\cheek_4_2.png";
	public static final String[] cheekFiles = {
			cheekIcon1_1,cheekIcon1_2,
			cheekIcon2_1,cheekIcon2_2,
			cheekIcon3_1,cheekIcon3_2,
			cheekIcon4_1,cheekIcon4_2,
			};
	
	public static final String lip_1 = rootPath + "res\\makeuptool\\lip\\lip1_new.png";
	public static final String lip_2 = rootPath + "res\\makeuptool\\lip\\lip2.png";
	public static final String lip_3 = rootPath + "res\\makeuptool\\lip\\lip3.png";
	public static final String lip_4 = rootPath + "res\\makeuptool\\lip\\lip4.png";
	public static final String[] lipFiles = {
			lip_1,
			lip_2,
			lip_3,
			lip_4
			};
	
	public static final String eyeIcon1_1 = rootPath + "res\\makeuptool\\eyeline\\1.png";
	public static final String eyeIcon1_2 = rootPath + "res\\makeuptool\\eyeline\\1_1.png";
	public static final String eyeIcon2_1 = rootPath + "res\\makeuptool\\eyeline\\2.png";
	public static final String eyeIcon2_2 = rootPath + "res\\makeuptool\\eyeline\\2_1.png";
	public static final String eyeIcon3_1 = rootPath + "res\\makeuptool\\eyeline\\3.png";
	public static final String eyeIcon3_2 = rootPath + "res\\makeuptool\\eyeline\\3_1.png";
	public static final String eyeIcon4_1 = rootPath + "res\\makeuptool\\eyeline\\5.png";
	public static final String eyeIcon4_2 = rootPath + "res\\makeuptool\\eyeline\\5_1.png";
	public static final String[] eyeFiles = {
			eyeIcon1_1,eyeIcon1_2,
			eyeIcon2_1,eyeIcon2_2,
			eyeIcon3_1,eyeIcon3_2,
			eyeIcon4_1,eyeIcon4_2,
			};
	
	public static final String eyebrowIcon1_1 = rootPath + "res\\makeuptool\\eyebrow\\eyebrow1_1.png";
	public static final String eyebrowIcon1_2 = rootPath + "res\\makeuptool\\eyebrow\\eyebrow1_2.png";
	public static final String eyebrowIcon2_1 = rootPath + "res\\makeuptool\\eyebrow\\eyebrow2_1.png";
	public static final String eyebrowIcon2_2 = rootPath + "res\\makeuptool\\eyebrow\\eyebrow2_2.png";
	public static final String eyebrowIcon3_1 = rootPath + "res\\makeuptool\\eyebrow\\eyebrow3_1.png";
	public static final String eyebrowIcon3_2 = rootPath + "res\\makeuptool\\eyebrow\\eyebrow3_2.png";
	public static final String eyebrowIcon4_1 = rootPath + "res\\makeuptool\\eyebrow\\eyebrow4_1.png";
	public static final String eyebrowIcon4_2 = rootPath + "res\\makeuptool\\eyebrow\\eyebrow4_2.png";
	public static final String[] eyebrowFiles = {
			eyebrowIcon1_1,eyebrowIcon1_2,
			eyebrowIcon2_1,eyebrowIcon2_2,
			eyebrowIcon3_1,eyebrowIcon3_2,
			eyebrowIcon4_1,eyebrowIcon4_2
			};
	
	public static final String eyebrowbrwIcon1_1 = rootPath + "res\\makeuptool\\eyebrow\\eyebrowbrw1_1.png";
	public static final String eyebrowbrwIcon1_2 = rootPath + "res\\makeuptool\\eyebrow\\eyebrowbrw1_2.png";
	public static final String eyebrowbrwIcon2_1 = rootPath + "res\\makeuptool\\eyebrow\\eyebrowbrw2_1.png";
	public static final String eyebrowbrwIcon2_2 = rootPath + "res\\makeuptool\\eyebrow\\eyebrowbrw2_2.png";
	public static final String eyebrowbrwIcon3_1 = rootPath + "res\\makeuptool\\eyebrow\\eyebrowbrw3_1.png";
	public static final String eyebrowbrwIcon3_2 = rootPath + "res\\makeuptool\\eyebrow\\eyebrowbrw3_2.png";
	public static final String eyebrowbrwIcon4_1 = rootPath + "res\\makeuptool\\eyebrow\\eyebrowbrw4_1.png";
	public static final String eyebrowbrwIcon4_2 = rootPath + "res\\makeuptool\\eyebrow\\eyebrowbrw4_2.png";
	public static final String[] eyebrowbrwFiles = {
			eyebrowbrwIcon1_1,eyebrowbrwIcon1_2,
			eyebrowbrwIcon2_1,eyebrowbrwIcon2_2,
			eyebrowbrwIcon3_1,eyebrowbrwIcon3_2,
			eyebrowbrwIcon4_1,eyebrowbrwIcon4_2
			};

	
}