package be.mohammed.labo02;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Labo 02");
        System.out.println("--- Exercice 3 ---");

        Scanner scanner = new Scanner(System.in);

        System.out.print("Introduire le nombre de pièces : ");
        int nombrePieces = scanner.nextInt();
        System.out.print("Introduire la durée : ");
        int duree = scanner.nextInt();

        Double cadence = (double) nombrePieces / duree;

        int caissePleine = nombrePieces / 24;
        int pieceRestante = nombrePieces % 24;
        System.out.println(
                caissePleine + " caisses pleines, " + pieceRestante + " pièces restantes");
    }
}
