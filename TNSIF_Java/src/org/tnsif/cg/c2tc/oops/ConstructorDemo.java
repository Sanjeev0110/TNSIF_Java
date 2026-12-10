package org.tnsif.cg.c2tc.oops;


class PUBGPlayer{
	
	int playerID;
	String playerName;
	String playerType;
	int health;
	
	//Default
	PUBGPlayer(){
		playerID=0;
		playerName="Guest";
		playerType="Soldier";
		health=100 ;
		
	}
	
	//Parameterized 
	PUBGPlayer(int playerID,String playerName,String playerType,int health){   
		
		this.playerID=playerID;
		this.playerName=playerName;
		this.playerType=playerType;
		this.health=health;
	}
	
	void displayPlayer() {
		System.out.println("PlayerID:"+playerID);
		System.out.println("PlayerName:"+playerName);
		System.out.println("playerType:"+playerType);
		System.out.println("Player Health:"+health);		
		
	}
	
}


public class ConstructorDemo {

	public static void main(String[] args) {
		
		
			PUBGPlayer pg1=new PUBGPlayer();
			System.out.println("Guest Player");
			 pg1.displayPlayer();
			
			
			PUBGPlayer pg2=new PUBGPlayer(12,"Typhoon","Clutch",50);
			 System.out.println("Registered Player");
			 pg2.displayPlayer();
		
	}

}
