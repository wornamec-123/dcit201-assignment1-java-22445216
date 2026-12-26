///NAME: Celestine Ami Worname
///ID:22445216
/// Question 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet a = new MoMoWallet("Ama", "0241234567", "1234");
        MoMoWallet b = new MoMoWallet("Kojo", "0551234567", "4321");

        System.out.println("Deposit: " + a.deposit(6000));
        System.out.println("Invalid deposit: " + a.deposit(-10));
        System.out.println("Wrong PIN: " + a.withdraw(100, "0000"));
        System.out.println("Withdraw: " + a.withdraw(500, "1234"));
        System.out.println("Transfer: " + a.transfer(b, 200, "1234"));
        System.out.println("Too much: " + a.withdraw(9000, "1234"));
        System.out.println("Daily limit: " + a.withdraw(4600, "1234"));
        System.out.println("Change PIN: " + a.changePin("1234", "5678"));

        try {
            new MoMoWallet("Test", "123", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println(a);
        System.out.println(b);
    }
}