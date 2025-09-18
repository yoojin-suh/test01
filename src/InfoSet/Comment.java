package InfoSet;
import Const.Const;

public class Comment {
	
	private String comment;
	
	
	public Comment() {
		
		
		switch(Const.skinType)
		{
			case "dry":
				comment = "햇빛이 쨍쨍한 날이에요!<br>화사하게 메이크업하여 분위기를 UP시켜보세요~<br><br>";
				break;
			case "oily":
				comment = "햇빛이 쨍쨍한 날이에요!<br>화사하게 메이크업하여 분위기를 UP시켜보세요~<br><br>";
				break;			
			case "sens":
				comment = "피부가 극도로 민감해졌을 땐 피부온도를 낮춰주세요!<br>자외선 차단도 꼼꼼히 해주는 거 잊으시면 안돼요~<br>트러블에는 비자나 티트리, 녹차가 개선을 도와줘요!<br><br>";
			break;				
			case "complex":
				comment = "햇빛이 쨍쨍한 날이에요!<br>화사하게 메이크업하여 분위기를 UP시켜보세요~<br><br>";
				break;
			default:
				comment = "햇빛이 쨍쨍한 날이에요!<br>화사하게 메이크업하여 분위기를 UP시켜보세요~<br><br>";
				break;
		}
	}


	public String getComment() {
		return comment;
	}


	public void setComment(String comment) {
		this.comment = comment;
	}

	
	
}
