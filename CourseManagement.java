package com.rakhee.hello_spring;

public class CourseManagement {
    private int id;
    private String courseName;
    private String trainer;

    //getters and setters
    public int getId() {return  id;}
    public String getCourseName() {return courseName;}
    public String getTrainer() {return trainer;}

    public void setId(int id) {this.id = id;}
    public void setTrainer(String trainer) {this.trainer = trainer;}
    public void setCourseName(String courseName) {this.courseName = courseName;}
}
