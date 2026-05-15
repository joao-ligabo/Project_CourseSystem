package service;

import models.Course;
import models.Student;

import java.util.ArrayList;
import java.util.Scanner;

public class runProject {

    public runProject() {

        Scanner input = new Scanner(System.in);

        ArrayList<Course> listCourse = new ArrayList();

       Course ads = new Course("Anlyse Development System");
       Course science = new Course("Science Computing");
       Course engineer = new Course("Software Engineer");

       listCourse.add(ads);
       listCourse.add(science);
       listCourse.add(engineer);

        boolean runningProject = true;
        while (runningProject){

            System.out.print("Typing your name, please: ");
            String nameStudent = input.nextLine();

            System.out.print("Typing your age: ");
            int ageStudent = input.nextInt();

            Student newStudent = new Student(nameStudent, ageStudent);

            System.out.println(" ENTER YOUR CHOOSE");
            System.out.println("1 - Enter in a course\n" +
                               "2 - List the course class\n" +
                               "3 - Exit System\n" +
                               "----------------------------------------------------------------------------"
            );
            int chooseUser = input.nextInt();

            switch (chooseUser){
                case 1:
                    int i = 1;
                    for(Course list : listCourse){
                        System.out.println(i++ + " - " + list);
                    }

                    System.out.print("Which course do you want enter: ");
                    input.nextLine();
                    int optionUser = input.nextInt();
                    input.nextLine();

                    if(optionUser == 1){
                        ads.addStudent(newStudent);

                    } else if(optionUser == 2){
                        science.addStudent(newStudent);
                    } else{
                        engineer.addStudent(newStudent);
                    }

                    break;

                case 2:
                    int z = 1;
                    for(Course list : listCourse){
                        System.out.println(z++ + " - " + list);
                    }
                    System.out.print("Which course do you want list: ");
                    input.nextLine();
                    int optionCourse = input.nextInt();
                    input.nextLine();

                    if(optionCourse == 1){
                        ads.listStudents();
                    } else if(optionCourse == 2){
                        science.listStudents();
                    } else{
                        engineer.listStudents();
                    }

                    break;


                case 3:
                    System.out.println("finalizing system");
                    runningProject = false;
                    break;



            }






        }
    }
}
