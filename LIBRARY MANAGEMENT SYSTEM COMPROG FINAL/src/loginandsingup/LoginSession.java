package loginandsingup;

public class LoginSession {
    private static String loggedInStudentId;

    public static void setLoggedInStudentId(String studentId) {
        loggedInStudentId = studentId;
    }

    public static String getLoggedInStudentId() {
        return loggedInStudentId;
    }
}
