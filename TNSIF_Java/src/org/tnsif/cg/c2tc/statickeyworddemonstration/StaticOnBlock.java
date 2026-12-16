package org.tnsif.cg.c2tc.statickeyworddemonstration;

class LudoPlayer
{
	static String gameName;                  // game settings, shared by all players
	static int boardSize;
	static int tokensPerPlayer;
	static int diceMax;
	static int totalPlayers = 0;


	static                                   // static block: runs once, when the class loads
	{
		System.out.println("Static block: loading Ludo settings");
		gameName = "Ludo";
		boardSize = 52;
		tokensPerPlayer = 4;
		diceMax = 6;
	}

	String playerName;                       // each player has their own name and color
	String color;

	LudoPlayer(String playerName, String color)
	{
		this.playerName = playerName;
		this.color = color;
		totalPlayers++;
		System.out.println(playerName + " joined with " + color + " tokens");
	}

	void show()
	{
		System.out.println(playerName + " | " + color + " | tokens: " + tokensPerPlayer);
	}
}

public class StaticOnBlock {

	public static void main(String[] args) {


		LudoPlayer p1 = new LudoPlayer("Ravi", "Red");
		LudoPlayer p2 = new LudoPlayer("Meena", "Blue");
		LudoPlayer p3 = new LudoPlayer("Arun", "Green");

		System.out.println("-------------------------");
		System.out.println("Game        : " + LudoPlayer.gameName);
		System.out.println("Board size  : " + LudoPlayer.boardSize + " squares");
		System.out.println("Dice range  : 1 to " + LudoPlayer.diceMax);
		System.out.println("Players     : " + LudoPlayer.totalPlayers);
		System.out.println("-------------------------");

		p1.show();
		p2.show();
		p3.show();
	}

}  