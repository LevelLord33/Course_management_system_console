package cms.util;

import cms.model.Course;

import java.io.*;
import java.util.*;

public class DataStore {

    private Map<Integer, Course> courses = new HashMap<>();
    private final String fileName = "report.txt";

    public void addCourse(Course c) {
        courses.put(c.getCourseId(), c);
        saveReport();
    }

    public Course getCourse(int id) {
        return courses.get(id);
    }

    public void displayCourses() {
        for (Course c : courses.values()) {
            System.out.println(c);
        }
    }

    // 🔥 CLEAN REPORT FORMAT
    public void saveReport() {

        try (PrintWriter pw = new PrintWriter(new FileWriter(fileName))) {

            for (Course c : courses.values()) {

                pw.println("Course ID: " + c.getCourseId());
                pw.println("Course Name: " + c.getCourseName());
                pw.println("Credits: " + c.getCredits());
                pw.println("Max Strength: " + c.getMaxStrength());

                pw.println("Enrolled Students:");

                if (c.getEnrolledStudents().isEmpty()) {
                    pw.println("   None");
                } else {
                    for (var e : c.getEnrolledStudents().entrySet()) {
                        pw.println("   - " + e.getKey() + " : " + e.getValue());
                    }
                }

                pw.println("----------------------------------");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}