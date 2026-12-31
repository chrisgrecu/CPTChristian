import arc.*;

public class MathGame {
	public static void main(String[] args){
	Console con = new Console("Math Quiz Game", 1280, 720);
	char chrMenuChoice = ' ';
	
	while (chrMenuChoice != 'q' && chrMenuChoice != 'Q'){
		con.clear();
		con.println("MATH TRAINING GAME");
		con.println();
		con.println("(p) Play");
		con.println("(v) View Previous Scores");
		con.println("(h) Help");
		con.println("(s) Secret");
		con.println("(q) quit");
		con.println();
		con.println("Press a key to choose: ");
		
		chrMenuChoice = Character.toLowerCase(con.getChar());
		
		if (chrMenuChoice == 'p'){
			playMenu(con);
		}else if (chrMenuChoice == 'v'){
			viewScores(con);
		}else if (chrMenuChoice == 'h'){
			showHelp(con);
		}else if (chrMenuChoice == 's'){
			showSecret(con);
		}else if (chrMenuChoice == 'q'){
			con.clear();
			con.println("Thank You for playing!");
			con.sleep(1000);
		}
	}
	
	con.closeConsole();
