package testOpencv;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import javax.net.ssl.SSLException;

import Const.Const;
import FaceItem.EyeItem;
import FaceItem.OutlineItem;
public class Test {
	
	public static void main(String[] args) throws Exception{
		new FacePP(Const.filePath); //init;
		
		new FaceFeature().getFeature();
		
	}

}
