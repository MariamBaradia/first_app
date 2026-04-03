package com.example.first_app.dataaccess;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class StudentDA {


    private List<Student> students = new ArrayList<>();

    public StudentDA() throws FileNotFoundException {
        // reading the student data from a file when initializing the class
        readStudentsFromFile("students.txt");
    }

    private void readStudentsFromFile(String fileName) throws FileNotFoundException {
        File file = new File(fileName);
        Scanner in = new Scanner(file);
        while(in.hasNext()){
            String[] tokens = in.nextLine().split(",");
            Student s = new Student(tokens[0], tokens[1], Integer.parseInt(tokens[2]));
            students.add(s);
        }
        in.close();
    }

    public List<Student> getStudentsWithGrades(List<Student> students,int minGrade, int maxGrade){
        List<Student> studentList = new ArrayList<>();
        for(int i= 0; i< students.size(); i++){
            int studentGrade = students.get(i).getGrade();
            if(studentGrade < maxGrade && studentGrade >= minGrade){
                studentList.add(students.get(i));
            }
        }
        return studentList;
    }

    public List<Student> getStudentByName(List<Student> students, String name){
        List<Student> studentList = new ArrayList<>();
        for(int i= 0; i< students.size(); i++){
            String studentName = students.get(i).getName();
            if(studentName.matches(".*(?i)"+ name + ".*")){
                studentList.add(students.get(i));
            }
        }
        return studentList;
    }

    public List<Student> getStudents() {
        return students;
    }
}
