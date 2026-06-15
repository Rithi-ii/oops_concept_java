import java.util.Scanner;
abstract class ATMOperations {
    abstract void withdraw();
    abstract void deposit();
    abstract void balance();
}
class ATMfeatures extends ATMOperations {
    double bal = 10000;
    void withdraw() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter amount to withdraw: ");
        double amt = sc.nextDouble();
        if (amt <= bal) {
            bal = bal - amt;
            System.out.println("Withdrawal Successful");
            System.out.println("Remaining Balance: " + bal);
        } else {
            System.out.println("Insufficient Balance");
        }
    }
    void deposit() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter amount to deposit: ");
        double amt = sc.nextDouble();
        bal = bal+amt;
        System.out.println("Deposit Successful");
        System.out.println("Current Balance: " + bal);
    }
    void balance() {
        System.out.println("Remaining balance is :"+bal);
    }
}
public class ATMOperation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ATMfeatures atm = new ATMfeatures();
        int ops;

        do {
            System.out.println("===== ATM MENU =====");
            System.out.println("1. Withdraw");
            System.out.println("2. Deposit");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Enter the choice: ");
            ops = sc.nextInt();

            switch (ops) {
                case 1:
                    atm.withdraw();
                    break;

                case 2:
                    atm.deposit();
                    break;

                case 3:
                    atm.balance();
                    break;

                case 4:
                    System.out.println("Existing the system");
                    break;
                default:
                    System.out.println("Invalid choice");
            }

            System.out.println();
        } while (ops != 4);

        sc.close();
    }
}