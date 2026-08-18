package org.tnsif.cap.c2tc.StaticDemo;

class Game
{
	static int maxLevel;
	
	static
	{
		System.out.println("Intializing Game settings");
		maxLevel=50;
	}
	void showLevelInfo()
	{
		System.out.println("Game has "+maxLevel+" levels");
	}
}
public class StaticOnBlock {

	public static void main(String[] args) {
		Game game=new Game();
		game.showLevelInfo();
	}

}