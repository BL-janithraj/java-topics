package day11_12;

import java.util.Scanner;

public class AccountTest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Account account1 = new Account(1000.00);

        System.out.println("Initial Balance: " + account1.getBalance());

        System.out.print("Enter debit amount: ");
        double debitAmount = input.nextDouble();

        account1.debit(debitAmount);

        System.out.println("Balance after debit: " + account1.getBalance());

        input.close();
    }
}

