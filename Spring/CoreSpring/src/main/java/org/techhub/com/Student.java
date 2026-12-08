package org.techhub.com;

public class Student {

    private int id;
    private String name;
    private String course;
    private String email;
    private long mnumber;

    public void setId(int id) {
        this.id = id;
    }

    public void setname(String name) {
        this.name = name;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setMnumber(long mnumber) {
        this.mnumber = mnumber;
    }

    public void display() {
        System.out.println(id + "\t" + name + "\t" + course
                + "\t" + email + "\t" + mnumber);
    }
}