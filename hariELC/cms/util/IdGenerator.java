package cms.util;

public class IdGenerator {

    private static int id = 100;

    public static int generateCourseId() {
        return id++;
    }
}