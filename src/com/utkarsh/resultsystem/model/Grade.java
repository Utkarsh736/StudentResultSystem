package com.utkarsh.resultsystem.model;

public enum Grade {
    O(90, 100, "Outstanding"),
    A_PLUS(80, 89, "Excellent"),
    A(70, 79, "Very Good"),
    B(60, 69, "Good"),
    F(0, 59, "Fail");

    private final int minMarks;
    private final int maxMarks;
    private final String description;

    Grade(int min, int max, String desc) {
        this.minMarks = min;
        this.maxMarks = max;
        this.description = desc;
    }

    public String getDescription() { return description; }
    public int getMinMarks() { return minMarks; }
    public int getMaxMarks() { return maxMarks; }

    public static Grade fromMarks(int marks) {
        for (Grade g : values()) {
            if (marks >= g.minMarks && marks <= g.maxMarks) return g;
        }
        throw new IllegalArgumentException("Marks out of range: " + marks);
    }
}
