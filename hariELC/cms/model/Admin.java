package cms.model;

import cms.util.DataStore;

public class Admin {

    public void addCourse(DataStore ds, Course c) {
        ds.addCourse(c);
    }

    public void viewCourses(DataStore ds) {
        ds.displayCourses();
    }
}