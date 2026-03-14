package com.utkarsh.resultsystem.service;

import com.utkarsh.resultsystem.exception.InvalidMarksException;
import com.utkarsh.resultsystem.model.*;

import java.util.*;

public class GradeCalculator implements ResultProcessor {

    // Static inner class: instantiable without a GradeCalculator instance
    static class SubjectResult {
        String subjectName;
        int marks;
        Grade grade;

        SubjectResult(String name, int marks) throws InvalidMarksException {
            if (marks < 0 || marks > 100) throw new InvalidMarksException(marks);
            this.subjectName = name;
            this.marks = marks;
            this.grade = Grade.fromMarks(marks);
        }
    }

    private final Set<Integer> completedSubmissions = new HashSet<>();
    private final Map<Integer, Student> studentIndex = new HashMap<>();

    @Override
    public void process(List<Student> students) {
        for (Student s : students) {
            studentIndex.put(s.getRollNo(), s);
            if (!s.getSubjects().isEmpty()) {
                completedSubmissions.add(s.getRollNo());
            }
        }
    }

    public Student findByRollNo(int rollNo) {
        return studentIndex.get(rollNo);   // O(1) lookup
    }

    public Set<Integer> getCompletedSubmissions() {
        return completedSubmissions;
    }
}
