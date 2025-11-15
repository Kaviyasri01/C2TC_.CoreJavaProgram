package com.tnsif.day5.inheritanceexample;

public class college {
	private String CollegeName;
	private String Location;
	
//	public college() {
//		this.CollegeName="IFET";
//		this.Location="Villupuram";
//	}
	public college(String collegeName,String location) {
		CollegeName= collegeName;
		Location=location;
	}

	public String getCollegeName() {
		return CollegeName;
	}
	public void setCollegeName(String collegeName) {
		CollegeName = collegeName;
	}
	public String getLocation() {
		return Location;
	}
	public void setLocation(String location) {
		Location = location;
	}
	@Override
	public String toString() {
		return "college [CollegeName=" + CollegeName + ", Location=" + Location + "]";
	}

}
