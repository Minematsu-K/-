
public class playerHand {
	String playerHand(int playerNum) {
		switch(playerNum) {
			case 0: 
				return "あなたの手：グー";
			case 1: 
				return "あなたの手：チョキ";
			case 2: 
				return "あなたの手：パー";
			default:
				return "あなたの手：不明";
		}
	}
}
