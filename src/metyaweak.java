import java.util.Random;

public class metyaweak {
	Random rand=new Random();
	int cpuNum=rand.nextInt(3);
	
	String cpuHand(int cpuNum) {
		switch(cpuNum) {
			case 0: 
				return "CPUの手：グー";
			case 1: 
				return "CPUの手：チョキ";
			case 2: 
				return "CPUの手：パー";
			default:
				return "CPUの手：不明";
		}
	}
	
	
	void hands(String playerHand,String cpuHand) {
		System.out.println(playerHand+"\n"+cpuHand);
	}
	
}
