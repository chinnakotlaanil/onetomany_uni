package org.jsp.onetomanyuni.dto;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;

@Entity
public class Netflix {
 @Id
private int nid;
private String name;
private int mobileno;
private String mpassword;
  @OneToMany(cascade = CascadeType.ALL)
 private List<Movies>  movies;
  
public int getNid() {
	return nid;
}
public void setNid(int nid) {
	this.nid = nid;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public int getMovieno() {
	return mobileno;
}
public void setMovieno(int movieno) {
	this.mobileno = movieno;
}
public String getMpassword() {
	return mpassword;
}
public void setMpassword(String mpassword) {
	this.mpassword = mpassword;
}
public List<Movies> getMovies() {
	return movies;
}
public void setMovies(List<Movies> movies) {
	this.movies = movies;
}

@Override
public String toString() {
	return "Netflix [nid=" + nid + ", name=" + name + ", mobileno=" + mobileno + ", mpassword=" + mpassword
			+ ", movies=" + movies + ", watchLater=" + movies + "]";
}



  

}
