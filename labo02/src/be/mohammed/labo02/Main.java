package be.mohammed.labo02;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("----- Labo 02 -----");
        System.out.println("--- Exercice 4 ---");

        final double NOMINAL = 50.0;
        final double TOLERANCE = 0.05;
        Scanner scanner = new Scanner(System.in);

        System.out.printf("Introduire cote : ");
        double cote = scanner.nextDouble();

        if (cote >= (NOMINAL - TOLERANCE) && cote <= (NOMINAL + TOLERANCE)) {
            System.out.println("CONFORME");
        } else if (cote > (NOMINAL + TOLERANCE)) {
            System.out.printf("TROP GRAND + (écart : +%.2f%%)%n", cote - NOMINAL);
        } else if (cote < (NOMINAL - TOLERANCE)) {
            System.out.printf("TROP PETIT + (écart : -%.2f%%)%n", NOMINAL - cote);
        }
    }
}
