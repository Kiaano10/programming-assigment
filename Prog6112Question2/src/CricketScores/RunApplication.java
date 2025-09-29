/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CricketScores;

import java.util.Scanner;

/**
 *
 * @author ST10438426
 */
public class RunApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the Batsman's Name: ");
        String batsman = scanner.nextLine();
        System.out.print("Enter the Stadium Name: ");
        String stadium = scanner.nextLine();
        System.out.print("Enter the Total Runs Scored: ");
        int runs = scanner.nextInt();

        CricketRunsScored report = new CricketRunsScored(batsman, stadium, runs);
        report.printReport();
        scanner.close();
    }
}
