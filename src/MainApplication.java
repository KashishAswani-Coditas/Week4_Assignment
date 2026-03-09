import email.BulkEmailSender;
import order.OrderProcessor;
import student.StudentResultAnalyzer;
import logger.LogFormatter;

public class MainApplication {

    public static void main(String[] args) {

        System.out.println("===== ORDER PROCESSING =====");
        OrderProcessor.run();

        System.out.println("\n===== BULK EMAIL SENDER =====");
        BulkEmailSender.run();

        System.out.println("\n===== STUDENT RESULT ANALYZER =====");
        StudentResultAnalyzer.run();

        System.out.println("\n===== LOG FORMATTER =====");
        LogFormatter.run();
    }
}