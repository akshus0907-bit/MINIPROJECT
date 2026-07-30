/*Q14.Create Player class:
playerId
playerName
runs
Store players in Vector and display players who scored even runs.
Description
Logical condition:
runs % 2 == 0
Input
1 Virat 75
2 Rohit 80
3 Gill 66
4 KL 59
Output
Players with even runs:

2 Rohit 80
3 Gill 66*/


package org.techhub;

public class PlayerRun {
	private int playerId;
	private String playerName;
	private int runs;
	
	public int getPlayerId() {
		return playerId;
	}

	public void setPlayerId(int playerId) {
		this.playerId = playerId;
	}

	public String getPlayerName() {
		return playerName;
	}

	public void setPlayerName(String playerName) {
		this.playerName = playerName;
	}

	public int getRuns() {
		return runs;
	}

	public void setRuns(int runs) {
		this.runs = runs;
	}

	public PlayerRun() {}
	
	public PlayerRun(int playerId,String playerName,int runs) {
		this.playerId=playerId;
		this.playerName=playerName;
		this.runs=runs;
	}
	
	

}
