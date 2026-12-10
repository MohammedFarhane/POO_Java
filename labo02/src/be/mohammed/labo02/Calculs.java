package be.mohammed.labo02;

public class Calculs {

    static double cadenceHoraire(int pieces, int minutes) {
        if (minutes == 0) {
            return 0;
        }

        double cadence = (pieces / (double) minutes) * 60;
        return cadence;
    }

    static double tauxRebut(int produites, int rebuts) {
        if (produites == 0) {
            return 0;
        } else {
            double taux = (double) rebuts / produites * 100;
            return taux;
        }
    }

    static boolean dansTolerance(double cote, double nominal, double tol) {
        boolean tolerance = cote >= (nominal - tol) && cote <= (nominal + tol);
        return tolerance;
    }
}
