package be.mohammed.labo02;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("----- Labo 02 -----");
        System.out.println("--- Exercice 7 ---");

        List<String> references = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        String reference;

        do {
            System.out.println("Veuillez entrer les références :");
            reference = scanner.nextLine();

            if (references.contains(reference)) {
                System.out.println("Cette référence existe déjà.");
            } else if (!reference.isEmpty()) {
                references.add(reference);
            }
        } while (!reference.isEmpty());
        scanner.close();

        int nbrReferences = references.size();
        System.out.println(nbrReferences + " référence(s) : ");
        for (String ref : references) {
            System.out.println("- " + ref);
        }
    }
}
