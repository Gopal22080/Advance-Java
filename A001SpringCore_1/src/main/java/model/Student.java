package model;

import java.nio.file.spi.FileSystemProvider;
import java.util.List;
import java.util.Set;

public class Student {

	int id;
	String name;
	String email;
	List<String> subject;
	Set<String> lang;
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
	
	
	
	
	public List<String> getSubject() {
		return subject;
	}
	public void setSubject(List<String> subject) {
		this.subject = subject;
	}
	public Set<String> getLang() {
		return lang;
	}
	public void setLang(Set<String> lang) {
		this.lang = lang;
	}
	public void display() {
		System.out.println(id+" "+name+" "+email);
		
		System.out.println("******Subject*******");
		for (String s : subject) {
			System.out.println(s);
		}
		
		System.out.println("********Language*******");
		for (String s : lang) {
			System.out.println(s);
		}
	}
}
