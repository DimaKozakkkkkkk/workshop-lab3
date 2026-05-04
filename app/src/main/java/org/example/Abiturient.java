package org.example;

import java.util.Arrays;

public class Abiturient {

    private int id;
    private String lastName;
    private String address;
    private String phone;
    private int[] grades;

    public Abiturient(
        int id,
        String lastName,
        String address,
        String phone,
        int[] grades
    ) {
        this.id = id;
        this.lastName = lastName;
        this.address = address;
        this.phone = phone;
        this.grades = grades;
    }

    public int getId() {
        return id;
    }

    public String getLastName() {
        return lastName;
    }

    public String getAddress() {
        return address;
    }

    public String getPhone() {
        return phone;
    }

    public int[] getGrades() {
        return grades;
    }

    public double getAverageGrade() {
        if (grades == null || grades.length == 0) return 0;
        int sum = 0;
        for (int grade : grades) {
            sum += grade;
        }
        return (double) sum / grades.length;
    }

    public boolean hasUnsatisfactoryGrades() {
        if (grades == null) return false;
        for (int grade : grades) {
            // Considering grades below 3 (on a 5-point scale) as unsatisfactory
            if (grade < 3) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return String.format(
            "%-5d %-15s %-15s %-15s %-15s %.2f",
            id,
            lastName,
            address,
            phone,
            Arrays.toString(grades),
            getAverageGrade()
        );
    }
}
