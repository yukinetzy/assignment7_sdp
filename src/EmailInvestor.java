public class EmailInvestor implements Observer {

    private final String email;

    public EmailInvestor(String email) {
        this.email = email;
    }

    @Override
    public void update(double price) {
        System.out.println("[Email to " + email + "] New stock price: " + price);
    }
}
