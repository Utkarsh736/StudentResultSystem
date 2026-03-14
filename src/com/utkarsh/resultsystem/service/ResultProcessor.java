package com.utkarsh.resultsystem.service;

import com.utkarsh.resultsystem.model.Student;
import java.util.List;

public interface ResultProcessor {
    void process(List<Student> students);
}
