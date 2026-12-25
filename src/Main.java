
import app.BankingApp;

public class Main {

    public static void main(String[] args) {

        BankingApp bankingApp = new BankingApp();

        bankingApp.start();

        bankingApp.closeScanner();
    }
}
