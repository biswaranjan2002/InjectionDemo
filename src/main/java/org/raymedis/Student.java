package org.raymedis;

public class Student {
    private Course course;

    //dependency Injection
    //we use setter injection


    public void setCourse(Course course) {
        this.course = course;
    }

    public void study(){
        int start = course.enroll();
        if(start>=1){
            System.out.println("Journey Started...");
        }
        else {
            System.out.println("Payment Failed...");
        }
    }
}
