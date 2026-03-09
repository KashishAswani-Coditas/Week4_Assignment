package email;

public class EmailSender implements Runnable{
    private final int userId;

    public EmailSender(int userId) {
        this.userId = userId;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(1000);
            System.out.println("Email sent to user " + userId +
                    " by " + Thread.currentThread());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
