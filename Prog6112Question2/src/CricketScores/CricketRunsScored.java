/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CricketScores;

/**
 *
 * @author ST10438426
 */
class CricketRunsScored extends Cricket {

  public CricketRunsScored(String batsman, String stadium, int runsScored) {
        super(batsman, stadium, runsScored);
    }
 
    public void printReport() {
        System.out.println("\nCRICKET RUNS SCORED REPORT");
        System.out.println("---------------------------");
        System.out.println("Batsman: " + getBatsman());
        System.out.println("Stadium: " + getStadium());
        System.out.println("Total Runs Scored: " + getRunsScored());
    }
}
