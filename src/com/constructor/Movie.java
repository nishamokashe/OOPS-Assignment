/*Make a Movie class with name, rating. Create a constructor that requires rating to be between 1 and 5, otherwise set rating to 1.
   Print movie details.*/
package com.constructor;

public class Movie
{
  String movieName;
  int rating;
 
  Movie(String movieName, int value)
  {
	  this.movieName=movieName;
	  this.rating=value;
	  
	  if (rating >= 1 && rating <= 5) 
	  {
          this.rating = value;
      } 
	  else 
	  {
          this.rating = 1; // Default to 1 if out of range
      }
	  show();
  }
  void show()
  {
	  System.out.println("Movie Name :"+movieName);
	  System.out.println("Rating :"+rating);
	  System.out.println("---------------------");

  }
  
  public static void main(String args[])
  {
	  Movie m1=new Movie("Maalik",4);
	  Movie m2=new Movie("Saiyaara",2);
	  Movie m3=new Movie("Tehran",3);
	  Movie m4=new Movie("Badla",-1);	  

  }
}
