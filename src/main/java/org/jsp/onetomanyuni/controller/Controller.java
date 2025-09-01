package org.jsp.onetomanyuni.controller;

import java.util.ArrayList;
import java.util.List;

import org.jsp.onetomanyuni.dao.NetflixMovie;
import org.jsp.onetomanyuni.dto.Movies;
import org.jsp.onetomanyuni.dto.Netflix;

public class Controller {
public static void main(String[] args) {
	
	Netflix netflix =new Netflix();
	
	netflix.setNid(101);
	netflix.setName("anil");
	netflix.setMpassword(" mm@123");
	netflix.setMovieno(934709940);
	
	Movies movie =new Movies();
	movie.setMid(1009);
	movie.setMname("RRR");
	movie.setRating("**");
	
	Movies movie1 =new Movies();
	movie1.setMid(1008);
	movie1.setMname("S/osatyamorti");
	movie1.setRating("*");
	
	Movies movie2 =new Movies();
	movie2.setMid(1007);
	movie2.setMname("arundathi");
	movie2.setRating("*");
	
	Movies movie3 =new Movies();
	movie3.setMid(1006);
	movie3.setMname("kalki"); 
	movie3.setRating("***");
	
	List<Movies> list=new ArrayList<Movies>();
	
	list.add(movie);
	list.add(movie1);
	list.add(movie2);
	list.add(movie3);
	
	netflix.setMovies(list); 
	NetflixMovie sdao =new NetflixMovie();
	
//	sdao.saveNetflix(netflix);
	
	sdao.addToWatchLater(101, list);
       }
} 
