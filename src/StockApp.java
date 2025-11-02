public class StockApp {
    public static void main(String[] args) {

        StockMarket appleStock = new StockMarket();

        Observer investorA = new EmailInvestor("investorA@mail.com");
        Observer investorB = new MobileInvestor("user_01");

        appleStock.addObserver(investorA);
        appleStock.addObserver(investorB);

        appleStock.setPrice(150.50);
        appleStock.setPrice(152.10);

        appleStock.removeObserver(investorB);

        appleStock.setPrice(155.00);
    }
}
