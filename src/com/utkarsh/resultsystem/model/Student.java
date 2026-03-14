package com.utkarsh.resultsystem.model;

import java.util.ArrayList;
import java.util.List;

public class Student extends Person {
    private final int rollNo;
    private final List<Subject> subjects;

    public Student(String name, int age, int rollNo) {
        super(name, age);
        this.rollNo = rollNo;
        this.subjects = new ArrayList<>();
    }

    @Override
    public String getRole() { return "Student"; }

    public int getRollNo() { return rollNo; }

    public void addSubject(Subject s) { subjects.add(s); }

    public List<Subject> getSubjects() { return subjects; }

    public double getAggregate() {
        if (subjects.isEmpty()) return 0;
        return subjects.stream()
                .mapToInt(Subject::getMarks)
                .average()
                .orElse(0);
    }
}
