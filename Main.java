import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Bank bank = new Bank();

        BankAccount acc1 = new BankAccount("ACC001", "Alice", 5000);

        bank.addAccount(acc1);

        while (true) {

            System.out.println("\n===== BANK MENU =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter deposit amount: ");
                    double dep = sc.nextDouble();

                    Thread t1 = new Thread(
                            new TransactionThread(
                                    acc1,
                                    TransactionThread.Type.DEPOSIT,
                                    dep,
                                    "User"
                            )
                    );

                    t1.start();

                    try {
                        t1.join();
                    } catch (InterruptedException e) {
                        System.out.println(e.getMessage());
                    }

                    break;

                case 2:

                    System.out.print("Enter withdraw amount: ");
                    double wit = sc.nextDouble();

                    Thread t2 = new Thread(
                            new TransactionThread(
                                    acc1,
                                    TransactionThread.Type.WITHDRAW,
                                    wit,
                                    "User"
                            )
                    );

                    t2.start();

                    try {
                        t2.join();
                    } catch (InterruptedException e) {
                        System.out.println(e.getMessage());
                    }

                    break;

                case 3:

                    System.out.println("Current Balance: " + acc1.getBalance());

                    break;

                case 4:

                    System.out.println("Thank You!");
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice");
            }
        }
    }
}