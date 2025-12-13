package ObjectOritentedPrograms;

import java.util.ArrayList;

class App {
    int accNo;
    double balance;

    App(int accNo, double balance) {
        this.accNo = accNo;
        this.balance = balance;
    }

    void deposit(double amt) {
        System.out.println("this is a deposit method");
    }

    void withdrawl(double amt) {
        System.out.println("this is a withdrawl method");
    }
}

class SavingAccount extends App {

    SavingAccount(int accNo, double balance) {
        super(accNo, balance);
        System.out.println("this is a savingAccount method");
        this.accNo = accNo;
        this.balance = balance;
    }

    void deposit(double amt) {
        System.out.println("this is a depositd method");
        balance = balance + amt;
        System.out.println("balance is = " + balance);
    }

    void withdrawl(double amt) {
        System.out.println("this is a withdrawl method");
        balance = balance - amt;
        System.out.println("balance is = " + balance);
    }
}

class LoanAccount extends App {
    LoanAccount(int accNo, double balance) {
        super(accNo, balance);
        System.out.println("this is a LoanAccount method");
        this.accNo = accNo;
        this.balance = balance;
    }

    void deposit(double amt) {
        System.out.println("this is a depositd method");
        balance = balance - amt;
        System.out.println("balance is = " + balance);
    }

    void withdrawl(double amt) {
        System.out.println("this is a withdrawl method");
        balance = balance + amt;
        System.out.println("balance is = " + balance);
    }
}

public class Bank_App {
    public static void main(String[] args) {
        System.out.println("*******************Savings Account**********");
        SavingAccount save = new SavingAccount(54669545, 50000.00);
        save.deposit(500.00);
        save.withdrawl(500.00);
        System.out.println("********************Loan Account**********");
        LoanAccount loan = new LoanAccount(55445, 25000.00);
        loan.deposit(500.00);
        loan.withdrawl(500.00);
    }

}
