package org.techhub;
import java.util.*;

public class VectorPlayerApplication {
	public static void main(String[]args) {
		Vector v=new Vector();
		Scanner in=new Scanner(System.in);
		do{
			System.out.println("1.Add new Employee \n2.view all player \n3.delete player by id  \n4.count number od player"
		
				+ " \n5.search player by id ");
		
		System.out.println("enter your choice");
		int choice =in.nextInt();
		
		switch(choice) {
		case 1:
			in.nextLine();
			System.out.println("enter id,name ,run");
			int id=in.nextInt();
			String name=in.next();
			int run=in.nextInt();
			
			Player p=new Player(id,name ,run);
			boolean b=v.add(p);
			if(b) {
				System.out.println("new player");
			}
			else {
				System.out.println("some problem is there....");
			}
			break;
			
		case 2:
			if(v.size()!=0) {
				for(Object obj:v) {
					p=(Player)obj;
					System.out.println(p.getid()+"\t"+p.getname()+"\t"+p.getrun());
					
				}
			}
			else{
					System.out.println("No player data present in collection or vector");
				}
				break;
				
				
		case 3:
			if (v.isEmpty()) {
				System.out.println("Collection is empty");
			} else {
				System.out.println("Enter player id for delete");
				int playerId = in.nextInt();
				int index = -1;
				Iterator i=v.iterator();
				while(i.hasNext()) {
					Object obj=i.next();
					Player p1=(Player)obj;
					if(p1.getid()==playerId) {
						index=v.indexOf(p1);
						i.remove();//remove using a iterator
					}
				}
				if (index != -1) {
					System.out.println("Player deleted successfully...");
				} else {
					System.out.println("Player not deleted");
				}
			}
			break;
		case 4:
			System.out.println("Number of player in vector "+v.size());
			break;
		case 5:
			System.out.println("Enter player id for search");
			int playerId = in.nextInt();
			int index = -1;
			for (Object obj : v) {
				Player p1 = (Player) obj;
				if (p1.getid() == playerId && v.indexOf(p1) != -1) {
					index=v.indexOf(p1);
					
				}
			}
			if (index != -1) {
				System.out.println("Player found successfully...");
			} else {
				System.out.println("Player not  found");
			}
			break;
		default:
			System.out.println("Wrong choice");
		}
	} while (true);// infinite loop
}
}


