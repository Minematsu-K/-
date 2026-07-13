
public class vsHand {
	void resultDisplay(int cpuNum, int playerNum) {


			if (cpuNum == 0) {
				if (playerNum == 0) {
					System.out.println("あいこです");
					System.out.println("もう一度じゃんけんします");
				} else if (playerNum == 1) {
					System.out.println("CPUの勝ちです");
				} else {
					System.out.println("あなたの勝ちです");
				}
			} else if (cpuNum == 1) {
				if (playerNum == 0) {
					System.out.println("あなたの勝ちです");
				} else if (playerNum == 1) {
					System.out.println("あいこです");
					System.out.println("もう一度じゃんけんします");
				} else {
					System.out.println("CPUの勝ちです");
				}
			} else {
				if (playerNum == 0) {
					System.out.println("CPUの勝ちです");
				} else if (playerNum == 1) {
					System.out.println("あなたの勝ちです");
				} else {
					System.out.println("あいこです");
					System.out.println("もう一度じゃんけんします");
				}
			}
	}
}
