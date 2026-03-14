package com.utkarsh.resultsystem.service;

import com.utkarsh.resultsystem.model.Student;
import java.util.List;
import java.util.Queue;

public class ResultWorker implements Runnable {
    private final Queue<Student> queue;
    private final ReportGenerator reporter;

    public ResultWorker(Queue<Student> queue, ReportGenerator reporter) {
        this.queue = queue;
        this.reporter = reporter;
    }

    @Override
    public void run() {
        reporter.process(List.copyOf(queue));  // process snapshot
        while (!queue.isEmpty()) {
            queue.poll(); // drain queue after processing
        }
    }
}
