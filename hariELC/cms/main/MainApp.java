package cms.main;

import cms.model.*;
import cms.util.*;
import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        DataStore ds = new DataStore();
        Admin admin = new Admin();

        while (true) {

            System.out.println("\n===== COURSE MANAGEMENT SYSTEM =====");
            System.out.println("1. Admin Portal");
            System.out.println("2. Student Portal");
            System.out.println("3. Generate Report");
            System.out.println("4. Exit");

            int mainChoice = sc.nextInt();
            sc.nextLine();

            switch (mainChoice) {

                // ================= ADMIN =================
                case 1:
                    while (true) {

                        System.out.println("\n--- ADMIN MENU ---");
                        System.out.println("1. Add Course");
                        System.out.println("2. View Courses");
                        System.out.println("3. Back");

                        int adminChoice = sc.nextInt();
                        sc.nextLine();

                        switch (adminChoice) {

                            case 1:
                                System.out.print("Course Name: ");
                                String cname = sc.nextLine();

                                System.out.print("Credits: ");
                                int credits = sc.nextInt();

                                System.out.print("Max Strength: ");
                                int max = sc.nextInt();
                                sc.nextLine();

                                int id = IdGenerator.generateCourseId();

                                Course c = new Course(id, cname, credits, max);
                                admin.addCourse(ds, c);

                                System.out.println("Course Added Successfully!");
                                break;

                            case 2:
                                admin.viewCourses(ds);
                                break;

                            case 3:
                                break;
                        }

                        if (adminChoice == 3) break;
                    }
                    break;

                // ================= STUDENT =================
                case 2:

                    System.out.print("Enter Roll No: ");
                    int sid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String sname = sc.nextLine();

                    while (true) {

                        System.out.println("\n--- STUDENT MENU ---");
                        System.out.println("1. View Courses");
                        System.out.println("2. Register Course");
                        System.out.println("3. Back");

                        int stuChoice = sc.nextInt();
                        sc.nextLine();

                        switch (stuChoice) {

                            case 1:
                                ds.displayCourses();
                                break;

                            case 2:
                                System.out.print("Enter Course ID: ");
                                int cid = sc.nextInt();
                                sc.nextLine();

                                Course course = ds.getCourse(cid);

                                if (course != null) {

                                    RegistrationThread t =
                                            new RegistrationThread(course, sid, sname);

                                    t.start();

                                    try {
                                        t.join(); // wait for completion
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                    }

                                    ds.saveReport();
                                } else {
                                    System.out.println("Course not found!");
                                }
                                break;

                            case 3:
                                break;
                        }

                        if (stuChoice == 3) break;
                    }
                    break;

                // ================= REPORT =================
                case 3:
                    ds.saveReport();
                    System.out.println("Report Generated (report.txt)");
                    break;

                case 4:
                    System.exit(0);
            }
        }
    }
}