package com.example.first_app.dataaccess;

import androidx.annotation.NonNull;

public class Student {

    private String id;
    private String name;
    private int grade;

    public Student(String id,String name, int grade){
        this.id = id;
        this.name = name;
        this.grade = grade;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    @NonNull
    @Override
    public String toString() {
        return  name + " | "  + grade;
    }
}
