
public class metyaStrong {
	void strongDisplay(int playerNum) {
		if(playerNum==0) {
			System.out.println("あなたの手：グー");
			System.out.println("CPUの手：パー");
			System.out.println("CPUの勝ちです");
		}else if(playerNum==1) {
			System.out.println("あなたの手：チョキ");
			System.out.println("CPUの手：グー");
			System.out.println("CPUの勝ちです");
		}else {
			System.out.println("あなたの手：パー");
			System.out.println("CPUの手：チョキ");
			System.out.println("CPUの勝ちです");
		}
	}
}
