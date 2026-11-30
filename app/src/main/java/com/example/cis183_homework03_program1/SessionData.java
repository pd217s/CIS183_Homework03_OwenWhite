package com.example.cis183_homework03_program1;

public class SessionData {
    private static Student selectedStudent;
    public static Student getSelectedStudent() {
        return selectedStudent;
    }

    public static void setSelectedStudent(Student selectedStudent) {
        SessionData.selectedStudent = selectedStudent;
    }
}
