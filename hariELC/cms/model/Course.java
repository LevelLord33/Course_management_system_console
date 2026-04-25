package cms.model;

import java.util.*;

public class Course {

    private int courseId;
    private String courseName;
    private int credits;
    private int maxStrength;

    private Map<Integer, String> enrolledStudents = new HashMap<>();

    public Course(int courseId, String courseName, int credits, int maxStrength) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.credits = credits;
        this.maxStrength = maxStrength;
    }

    public int getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public int getCredits() {
        return credits;
    }

    public int getMaxStrength() {
        return maxStrength;
    }

    public Map<Integer, String> getEnrolledStudents() {
        return enrolledStudents;
    }

    public boolean isAvailable() {
        return enrolledStudents.size() < maxStrength;
    }

    // 🔥 THREAD SAFE
    public synchronized void registerStudent(int id, String name) {

        if (enrolledStudents.containsKey(id)) {
            System.out.println(name + " already registered!");
            return;
        }

        if (!isAvailable()) {
            System.out.println("Course is full for " + name);
            return;
        }

        enrolledStudents.put(id, name);
        System.out.println(name + " registered successfully!");
    }

    @Override
    public String toString() {
        return courseId + " | " + courseName +
                " | Credits: " + credits +
                " | Seats: " + enrolledStudents.size() + "/" + maxStrength;
    }
}