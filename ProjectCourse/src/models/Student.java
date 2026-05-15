package models;

public class Student {

    // Attributes
    private String name;
    private int age;


    //Constructor
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return this.name;
    }
}
