package com.utkarsh.resultsystem.ui;

import com.utkarsh.resultsystem.exception.InvalidMarksException;
import com.utkarsh.resultsystem.model.*;
import com.utkarsh.resultsystem.service.*;

import java.util.*;

public class CLI {
    private final Scanner scanner = new Scanner(System.in);
    private final List<Student> roster = new ArrayList<>();
    private final Queue<Student> processingQueue = new LinkedList<>();
    private final GradeCalculator calculator = new GradeCalculator();
    private final ReportGenerator reporter = new ReportGenerator();

    public void start() {
        System.out.println("=== Student Result Processing System ===");
        boolean running = true;
        while (running) {
            System.out.println("\n1. Add Student  2. Add Marks  3. Process Results  4. View Report  5. Exit");
            System.out.print("Choice: ");
            switch (scanner.nextLine().trim()) {
                case "1" -> addStudent();
                case "2" -> addMarks();
                case "3" -> processResults();
                case "4" -> viewReport();
                case "5" -> running = false;
                default  -> System.out.println("Invalid choice.");
            }
        }
    }

    private void addStudent() {
        System.out.print("Name: ");
        String name = scanner.nextLine().trim().toUpperCase(); // immutability demo
        System.out.print("Roll No: ");
        int roll = Integer.parseInt(scanner.nextLine().trim());
        roster.add(new Student(name, 20, roll));
        processingQueue.add(roster.get(roster.size() - 1));
        System.out.println("Student added.");
    }

    private void addMarks() {
        System.out.print("Roll No: ");
        int roll = Integer.parseInt(scanner.nextLine().trim());
        Student s = calculator.findByRollNo(roll);
        if (s == null) { System.out.println("Not found."); return; }

        System.out.print("Subject name: ");
        String subName = scanner.nextLine().trim();
        System.out.print("Marks (0-100): ");
        int marks = Integer.parseInt(scanner.nextLine().trim());

        try {
            s.addSubject(new Subject(subName, marks));
        } catch (InvalidMarksException e) {
            // Exception caught at CLI layer — user-friendly message
            System.out.println("Error: " + e.getMessage() + " (invalid value: " + e.getInvalidValue() + ")");
        }
    }

    private void processResults() {
        calculator.process(roster);

        List<Student> failedList = new ArrayList<>();

        // Iterator.remove() — safe removal during traversal
        Iterator<Student> it = processingQueue.iterator();
        while (it.hasNext()) {
            Student s = it.next();
            if (s.getAggregate() < 40) {
                failedList.add(s);
                it.remove();
            }
        }

        Thread worker = new Thread(new ResultWorker(processingQueue, reporter));
        Thread spinner = new Thread(() -> {
            String[] frames = {"|", "/", "-", "\\"};
            int i = 0;
            while (!Thread.currentThread().isInterrupted()) {
                System.out.print("\rProcessing " + frames[i++ % 4]);
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt(); // restore flag
                    break;
                }
            }
        });

        spinner.start();
        worker.start();
        try {
            worker.join();       // wait for processing to finish
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        spinner.interrupt();     // then kill spinner
        System.out.println("\nDone. Failed students: " + failedList.size());
    }

    private void viewReport() {
        for (Student s : roster) {
            System.out.println(reporter.generateCard(s));
        }
    }
}
