public class MobileInvestor implements Observer {

    private final String username;

    public MobileInvestor(String username) {
        this.username = username;
    }

    @Override
    public void update(double price) {
        System.out.println("[Push Notification to " + username + "] Stock price updated: " + price);
    }
}
