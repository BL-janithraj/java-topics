package day6;

import java.util.Scanner;

public class GamblingSimulation {
    public static boolean gamble(int stake, int goal) {
        int cash = stake;
        while (cash > 0 && cash < goal) {
            if (Math.random() < 0.5) {
                cash--; // lose $1
            } else {
                cash++; // win $1
            }
        }
        return cash == goal; // true if gambler reached goal
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter stake: ");
        int stake = sc.nextInt();

        System.out.print("Enter goal: ");
        int goal = sc.nextInt();

        System.out.print("Enter number of trials: ");
        int trials = sc.nextInt();

        int wins = 0;

        for (int i = 0; i < trials; i++) {
            if (gamble(stake, goal)) {
                wins++;
            }
        }

        int losses = trials - wins;

        System.out.println("\nResults after " + trials + " trials:");
        System.out.println("Wins: " + wins);
        System.out.println("Losses: " + losses);
        System.out.printf("Win percentage: %.2f%%\n", (wins * 100.0 / trials));

    }
}
