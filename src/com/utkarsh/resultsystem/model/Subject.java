package com.utkarsh.resultsystem.model;

import com.utkarsh.resultsystem.exception.InvalidMarksException;

public class Subject {
    private final String name;
    private final int marks;
    private final Grade grade;

    public Subject(String name, int marks) throws InvalidMarksException {
        if (marks < 0 || marks > 100) throw new InvalidMarksException(marks);
        this.name = name;
        this.marks = marks;
        this.grade = Grade.fromMarks(marks);
    }

    public String getName() { return name; }
    public int getMarks() { return marks; }
    public Grade getGrade() { return grade; }
}
