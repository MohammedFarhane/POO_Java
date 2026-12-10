package be.mohammed.labo02;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println("----- Labo 02 -----");
        System.out.println("----- Exercice 2 -----");

        Scanner scanner = new Scanner(System.in);

        System.out.print("Entrez la pression en bar : ");
        double pressionBar = scanner.nextDouble();
        double psi = pressionBar * 14.5038;
        System.out.printf("Pression (bar) : %.2f%n", pressionBar);
        System.out.printf("%.2f bar = %.2f psi%n", pressionBar, psi);
        scanner.close();

        Double tempCelsius = 80.0;
        Double tempFahrenheit = (tempCelsius * 9.0 / 5) + 32;
        Double tempKelvin = tempCelsius + 273.15;
        System.out.println("Température : " + tempCelsius + " °C");
        System.out.printf("%.2f °C = %.2f °F = %.2f K%n", tempCelsius, tempFahrenheit, tempKelvin);
    }
}
