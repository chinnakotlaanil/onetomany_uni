package org.jsp.onetomanyuni.dto;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Movies {
	@Id
	private int mid;
	private String mname;
	private String rating;
	
	public int getMid() {
		return mid;
	}
	public void setMid(int mid) {
		this.mid = mid;
	}
	public String getMname() {
		return mname;
	}
	public void setMname(String mname) {
		this.mname = mname;
	}
	public String getRating() {
		return rating;
	}
	public void setRating(String rating) {
		this.rating = rating;
	}
	@Override
	public String toString() {
		return "Movies [mid=" + mid + ", mname=" + mname + ", rating=" + rating + "]";
	}


	

}
