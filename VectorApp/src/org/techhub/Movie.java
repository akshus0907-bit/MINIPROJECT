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

public class Movie {
	private int movieId;
	private String movieName;
	private int rating;
	
	public int getMovieId() {
		return movieId;
	}

	public void setMovieId(int movieId) {
		this.movieId = movieId;
	}

	public String getMovieName() {
		return movieName;
	}

	public void setMovieName(String movieName) {
		this.movieName = movieName;
	}

	public int getRating() {
		return rating;
	}

	public void setRating(int rating) {
		this.rating = rating;
	}

	public Movie() {}
	
	public Movie(int movieId ,String movieName,int rating) {
		this.movieId=movieId;
		this.movieName=movieName;
		this.rating=rating;
	}

}
