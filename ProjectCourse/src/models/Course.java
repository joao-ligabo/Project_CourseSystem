package models;

import java.util.ArrayList;

public class Course {

    private String nameCourse;
    private ArrayList<Student> classroom = new ArrayList();

    public Course(String nameCourse) {
        this.nameCourse = nameCourse;
    }

    public void addStudent(Student classroom){
        this.classroom.add(classroom);
    }

    public void listStudents(){
        System.out.println("Course: " + this.nameCourse);
        for(Student studentClass : classroom){
            System.out.println(studentClass);
        }
    }

    @Override
    public String toString() {
        return nameCourse;

    }
}
