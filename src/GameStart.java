
public class GameStart {
	void startPrint() {
		System.out.println("じゃんけんゲームを開始します");
		System.out.println();
		System.out.println("難易度を選んでください");
		System.out.println("1：めちゃよわい");
		System.out.println("2：ふつう");
		System.out.println("3：めちゃつよい");
		System.out.print("番号を入力：");
	}
	
	void selectHand(){
		System.out.println();
		System.out.println("じゃんけんの手を選んでください");
		System.out.println("0：グー");
		System.out.println("1：チョキ");
		System.out.println("2：パー");
		System.out.print("番号を入力：");
	}
}
