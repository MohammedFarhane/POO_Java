package be.mohammed.labo02;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println(" ----- Labo 02 -----");
        System.out.println("----- Exercice 6 -----");
        System.out.println();

        double[] temperatures = {72.1, 75.4, 81.0, 79.8, 91.2, 88.5, 76.0, 74.3};
        int cpt = 0;
        double max = temperatures[0];
        double min = temperatures[0];

        for (double t : temperatures) {
            if (t > max) {
                max = t;
            }
            if (t < min) {
                min = t;
            }
            if (t > 85) {
                cpt++;
            }
        }

        int longeurTableau = temperatures.length;
        int somme = 0;
        for (double t : temperatures) {
            somme += t;
        }
        double moyenne = somme / longeurTableau;

        System.out.println("Min : " + min + " Max : " + max + " Moyenne : " + moyenne);
        System.out.println(cpt + " mesures(s) au-dessus de 85 °C");
        Arrays.sort(temperatures);
        System.out.println(Arrays.toString(temperatures));
    }
}
