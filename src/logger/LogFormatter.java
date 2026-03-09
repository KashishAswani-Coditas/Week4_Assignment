package logger;

public class LogFormatter {

    public static void run() {

        String user = "XYZ";
        String status = "SUCCESS";

        String log = """
                ========================
                Application Log
                User: %s
                Status: %s
                ========================
                """.formatted(user, status);

        System.out.println(log);
    }

}
