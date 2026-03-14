package com.utkarsh.resultsystem.service;

import com.utkarsh.resultsystem.model.Student;
import com.utkarsh.resultsystem.model.Subject;

import java.util.*;

public class ReportGenerator implements ResultProcessor {

    // StringBuffer — used inside the spinner thread (thread-safe)
    private final StringBuffer sharedSummary = new StringBuffer();

    @Override
    public void process(List<Student> students) {
        for (Student s : students) {
            sharedSummary.append(s.getName())
                    .append(" | Aggregate: ")
                    .append(String.format("%.1f", s.getAggregate()))
                    .append("\n");
        }
    }

    public String generateCard(Student student) {
        // StringBuilder — single-threaded, no sync overhead needed
        StringBuilder card = new StringBuilder();
        card.append("=".repeat(40)).append("\n");
        card.append(String.format("%-20s: %s%n", "Student", student.getName()));
        card.append(String.format("%-20s: %d%n", "Roll No", student.getRollNo()));
        card.append(String.format("%-20s: %.1f%n", "Aggregate", student.getAggregate()));
        card.append("-".repeat(40)).append("\n");

        for (Subject sub : student.getSubjects()) {
            card.append(String.format("  %-18s: %d (%s)%n",
                    sub.getName(), sub.getMarks(), sub.getGrade().getDescription()));
        }
        card.append("=".repeat(40)).append("\n");
        return card.toString();
    }

    public String getSummary() { return sharedSummary.toString(); }
}
