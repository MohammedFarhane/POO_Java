package be.mohammed.labo02;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("-----Labo 02-----");
        System.out.println("----- Exercice 5 -----");

        Scanner scanner = new Scanner(System.in);
        boolean etat = false;
        int choix;

        System.out.println("1. Démarrer");
        System.out.println("2. Arrêter");
        System.out.println("3. Etat");
        System.out.println("0. Quitter");

        do {
            System.out.printf("Veuillez choisir une option : ");
            choix = scanner.nextInt();
            switch (choix) {
                case 1 -> {
                    etat = true;
                    System.out.println("Machine démarrée");
                }
                case 2 -> {
                    etat = false;
                    System.out.println("Machine à l'arrêt");
                }
                case 3 -> {
                    if (etat) {
                        System.out.println("La machine est démarrée");
                    } else {
                        System.out.println("La machine est à l'arrêt");
                    }
                }
                case 0 -> {
                    System.out.println("Au revoir !");
                }
                default -> System.out.println("Option invalide");
            }
        } while (choix != 0);
    }
}
