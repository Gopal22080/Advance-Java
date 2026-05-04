package com;

public class Contact {

    String personal;
    String family;

    public String getPersonal() {
        return personal;
    }

    public void setPersonal(String personal) {
        this.personal = personal;
    }

    public String getFamily() {
        return family;
    }

    public void setFamily(String family) {
        this.family = family;
    }

    public void display() {
    	
    	System.out.println("Personal Number : "+personal);
    	System.out.println("Family Number :"+family);
    
    }
}
