package com.tnsif.day5.inheritanceexample;

public class student extends college {
	private int sid;
	private String course;
	private String sname;
	
	
	public student(String CollegeName, String Location, int sid, String course, String sname) {
		super(CollegeName, Location);
		this.sid = sid;
		this.course = course;
		this.sname = sname;
	}
	public int getSid() {
		return sid;
	}
	public void setSid(int sid) {
		this.sid = sid;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	public String getSname() {
		return sname;
	}
	public void setSname(String sname) {
		this.sname = sname;
	}
	@Override
	public String toString() {
		return "student [sid=" + sid + ", course=" + course + "CollegeName:" + super.getCollegeName() + "location:" +super.getLocation()+"]";
	}
	

}
