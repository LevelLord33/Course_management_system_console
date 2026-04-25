package cms.util;

import cms.model.Course;

public class RegistrationThread extends Thread {

    private Course course;
    private int studentId;
    private String studentName;

    public RegistrationThread(Course course, int studentId, String studentName) {
        this.course = course;
        this.studentId = studentId;
        this.studentName = studentName;
    }

    @Override
    public void run() {
        course.registerStudent(studentId, studentName);
    }
}