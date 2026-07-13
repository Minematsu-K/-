import java.util.Random;
import java.util.Scanner;

public class SuperJankenGame {

	public static void main(String[] args) {
		GameStart GS = new GameStart();
		metyaweak MW = new metyaweak();
		metyaStrong MS=new metyaStrong();
		playerHand PH = new playerHand();
		vsHand VH = new vsHand();
		Scanner sc = new Scanner(System.in);
		Random rand = new Random();
		boolean win = false;

		GS.startPrint();
		int select = sc.nextInt();
		while (!win) {
			GS.selectHand();
			int playerNum = sc.nextInt();
			System.out.println();
			int cpuNum = rand.nextInt(3);
			if (select == 1) {
				System.out.println();
				System.out.println(MW.cpuHand(cpuNum));
				System.out.println();
				
			}else if(select==3) {
				MS.strongDisplay(playerNum);
				break;
			}

			
			MW.hands(PH.playerHand(playerNum), MW.cpuHand(cpuNum));
			VH.resultDisplay(cpuNum, playerNum);
			if (!(playerNum == cpuNum)) {
				win = true;
			}


	}
		System.out.println("ゲームを終了します");
		sc.close();
	}
}
