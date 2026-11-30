package com.example.cis183_homework03_program1;

public class Student {
    private String userName;
    private String fname;
    private String lname;
    private Major major;
    private String email;
    private double gpa;
    private int age;

    public Student(String userName,int age, double gpa, String email, String fname, String lname, Major major) {
        this.userName = userName;
        this.fname = fname;
        this.lname = lname;
        this.major = major;
        this.email = email;
        this.age = age;
        this.gpa = gpa;
    }
    public Student()
    {

    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getFname() {
        return fname;
    }

    public void setFname(String fname) {
        this.fname = fname;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public Major getMajor() {
        return major;
    }

    public void setMajor(Major major) {
        this.major = major;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getLname() {
        return lname;
    }

    public void setLname(String lname) {
        this.lname = lname;
    }

    @Override
    public String toString() { //watched a video and found this it formats the entire class to a string
        return "userName='" + userName + '\'' +
                ", fname='" + fname + '\'' +
                ", lname='" + lname + '\'' +
                ", major=" + major +
                ", email='" + email + '\'' +
                ", gpa=" + gpa +
                ", age=" + age;
    }
}
