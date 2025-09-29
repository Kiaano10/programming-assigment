/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.prog6112question1;

import java.util.Scanner;

/**
 *
 * @author ST10438426
 */
public class Prog6112Question1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); 
        
        String[] batsmen = {"Jacques Kallis", "Hashim Amla", "AB de Villiers"};
        String[] stadiums = {"KingsMead", "ST Georges", "Wanderers"};
        int[][] runs = new int[batsmen.length][stadiums.length];
        
        System.out.println("Enter the runs scored by each batsman at each stadium:\n");
        for (int i = 0; i < batsmen.length; i++) {
            for (int j = 0; j < stadiums.length; j++) {
                System.out.print(batsmen[i] + " at " + stadiums[j] + ": ");
                runs[i][j] = scanner.nextInt();
            }
        }

        System.out.println("\n=== RUNS REPORT ===");
        System.out.printf( "Batsman/Stadium");
        for (String stadium : stadiums) {
            System.out.printf( stadium);
        }
        System.out.printf("\n", "Total");

        int[] batsmanTotals = new int[batsmen.length];
        for (int i = 0; i < batsmen.length; i++) {
            System.out.printf( batsmen[i]);
            int total = 0;
            for (int j = 0; j < stadiums.length; j++) {
                System.out.print(runs[i][j]);
                total += runs[i][j];
            }
            batsmanTotals[i] = total;
            System.out.printf("\n", total);
        }
    
        System.out.println("\n=== HIGHEST RUNS PER STADIUM ===");
        int[] stadiumTotals = new int[stadiums.length];
        for (int j = 0; j < stadiums.length; j++) {
            int maxRuns = 0;
            String topBatsman = "";
            int sum = 0;
            for (int i = 0; i < batsmen.length; i++) {
                sum += runs[i][j];
                if (runs[i][j] > maxRuns) {
                    maxRuns = runs[i][j];
                    topBatsman = batsmen[i];
                }
            }
            stadiumTotals[j] = sum;
            System.out.println(stadiums[j] + ": " + topBatsman + " scored the highest with " + maxRuns + " runs.");
        }

        int maxTotal = 0;
        String topStadium = "";
        for (int j = 0; j < stadiums.length; j++) {
            if (stadiumTotals[j] > maxTotal) {
                maxTotal = stadiumTotals[j];
                topStadium = stadiums[j];
            }
        }

        System.out.println("\n=== STADIUM WITH THE MOST RUNS SCORED ===");
        System.out.println(topStadium + " with total runs: " + maxTotal);

        scanner.close();
    }
    }

