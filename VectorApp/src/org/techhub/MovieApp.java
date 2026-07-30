/*Q18.Create Movie class:
movieId
movieName
rating
Store movies in Vector and display movies having rating above 4.
Description
Condition:
rating > 4
Input
1 Pushpa 4.5
2 Leo 3.8
3 KGF 4.7
4 Jawan 4.2
Output
Top Rated Movies:

Pushpa
KGF
Jawan*/



package org.techhub;
import java.util.*;

public class MovieApp {
 public static void main(String[]args) {
	 Scanner in=new Scanner(System.in);
	 Vector v=new Vector();
	 
	 System.out.println("enter number of movies");
	 int n=in.nextInt();
	 
	 for(int i=0;i<n;i++) {
		 System.out.println("enter movieid,moviename and rating");
		 int movieId=in.nextInt();
		 String movieName=in.next();
		 int rating=in.nextInt();
		 
		 Movie m=new Movie(movieId ,movieName,rating);
		 v.add(m);
		 
	 }
	 System.out.println("top rated movies");
	 for(int i=0;i<v.size();i++) {
		 Movie m1=(Movie)v.get(i);
		 
		 if(m1.getRating()>4) {
			
			 System.out.println(m1.getMovieId()+"\t"+m1.getMovieName()+"\t"+m1.getRating());
		 }
	 }
 }
}
