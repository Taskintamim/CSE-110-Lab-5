class Account {
    private int balance = 5000;
    class Checker {
        void showBalance() {
            System.out.println("Balance: " + balance);
        }
    }
}
public class LabExercise2 {
    public static void main(String[] args) {
        Account a = new Account();
        Account.Checker c = a.new Checker();
        c.showBalance();
    }
}