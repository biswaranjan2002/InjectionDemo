package org.raymedis;

public class Test {
    public static void main(String[] args) {
        Student student = new Student();

        //dependency injection hai bhai ye
        Course course  = new DSA();
        student.setCourse(course);      //manual dependency injection


        student.study();
    }
}
