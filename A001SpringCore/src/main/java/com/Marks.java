package com;

public class Marks {

	String Language;
	String marks;
	public String getLanguage() {
		return Language;
	}
	public void setLanguage(String language) {
		this.Language = language;
	}
	public String getMarks() {
		return marks;
	}
	public void setMarks(String marks) {
		this.marks = marks;
	}
	
	public void display() {
//		System.out.println(Language+" "+marks);
		
		System.out.println("Language :"+Language);
		System.out.println("Marks	:"+marks);
	}
	
}
