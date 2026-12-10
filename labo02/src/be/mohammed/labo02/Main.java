package be.mohammed.labo02;

public class Main {
    public static void main(String[] args) {
        System.out.println(" ----- Labo 02 -----");
        System.out.println("----- Exercice 9 -----");
        System.out.println();

        System.out.printf("Cadence : %.1f p/h%n", Calculs.cadenceHoraire(150, 60));
        System.out.printf("Taux de rebut : %.1f %%%n", Calculs.tauxRebut(150, 6));
        System.out.printf(
                "50.03 dans la tolérance : %b%n", Calculs.dansTolerance(50.03, 50.0, 0.1));

        System.out.printf("Cadence : %.1f p/h%n", Calculs.cadenceHoraire(150, 0));
        System.out.printf("Taux de rebut : %.1f %%%n", Calculs.tauxRebut(0, 6));
        System.out.printf(
                "50.03 dans la tolérance : %b%n", Calculs.dansTolerance(50.50, 50.0, 0.1));

        System.out.printf("Cadence : %.1f p/h%n", Calculs.cadenceHoraire(600, 350));
        System.out.printf("Taux de rebut : %.1f %%%n", Calculs.tauxRebut(400, 19));
        System.out.printf(
                "50.03 dans la tolérance : %b%n", Calculs.dansTolerance(47.06, 50.0, 0.1));
    }
}
