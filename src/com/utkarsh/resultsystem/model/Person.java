package com.utkarsh.resultsystem.model;

public abstract class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() { return name; }
    public int getAge() { return age; }

    // Abstract method — each subclass must declare its role
    public abstract String getRole();
}
