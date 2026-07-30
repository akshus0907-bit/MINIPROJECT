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
import java.util.*;

public class PlayerRunApp {
	public static void main(String[]args) {
		Scanner in=new Scanner(System.in);
		Vector v=new Vector();
		
		System.out.println("enter number of element");
		int n=in.nextInt();
		
		for(int i=0;i<n;i++) {
			System.out.println("enter playerId ,playerName,runs");
			int playerId=in.nextInt();
			String playerName=in.nextLine();
			in.nextLine();
			int runs=in.nextInt();
			
			Player p=new Player(playerId,playerName,runs);
			 v.add(p);
			}
		System.out.println("player with even runs");
		for(int i=0;i<v.size();i++) {
			Player p1=(Player)v.get(i);
			if(p1.getrun()%2==0) {
				System.out.println(p1.getid()+"\t"+p1.getname()+"\t"+p1.getrun());
			}
		}
	}
	

}
