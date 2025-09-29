/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.sacricketerapp;

/**
 *
 * @author lab_services_student
 */
public class SACricketerApp {

    public static void main(String[] args) {

        //The 3 different Batsmen names 
        String[] batsmen = {"Jacques Kallis", "Hashim Amla", "AB de Villiers"};
        //The 3 Stadium names 
        String[] stadiums = {"KINGSMEAD", "ST GEORGES", "WANDERERS"};

        //The runs scored by the batsman during their careers
        int[][] runs = {
            {5000, 3500, 6200}, //Jacques Kallis 
            {3800, 3700, 5000}, //Hashim Amla 
            {4200, 3900, 5200} //AB de Villiers 
        };

        //Calculating total runs for the batsman one by one
        int[] totalBatsman = new int[batsmen.length];
        for (int i = 0; i < batsmen.length; i++) {
            for (int j = 0; j < stadiums.length; j++) {
                totalBatsman[i] += runs[i][j];
            }
        }

        //Calculating total runs for the stadium one by one
        int[] totalStadium = new int[stadiums.length];
        for (int j = 0; j < stadiums.length; j++) {
            for (int i = 0; i < batsmen.length; i++) {
                totalStadium[j] += runs[i][j];
            }
        }

        //Finding the stadium with most runs scored
        int maxRuns = totalStadium[0];
        String maxStadium = stadiums[0];
        for (int j = 1; j < stadiums.length; j++) {

            if (totalStadium[j] > maxRuns) {
                maxRuns = totalStadium[j];
                maxStadium = stadiums[j];
            }
        }

        //Report Printing 
        System.out.println("RUNS SCORED REPORT");
        System.out.println("---------------------------------------------------\n");

        //The runs per batsman per stadium 
        for (int i = 0; i < batsmen.length; i++) {
            //System.out.println(batsmen[i] + " runs scored:");
            for (int j = 0; j < stadiums.length; j++) {
                System.out.println(batsmen[i] + " runs scored" + " at " + stadiums[j] + ": " + runs[i][j] );
            }

            System.out.println( "\n");
        }

        // Total runs per stadium 
        System.out.println("---------------------------------------------------");
        System.out.println("\n" + "TOTAL RUNS AT STADIUMS:");
        System.out.println("---------------------------------------------------");
        for (int j = 0; j < stadiums.length; j++) {
            System.out.println(stadiums[j] + ": " + totalStadium[j]);

        }

        // Stadium with most runs 
        System.out.println("\nSTADIUM WITH THE MOST RUNS: " + maxStadium);
        System.out.println("---------------------------------------------------\n");
    }
}
