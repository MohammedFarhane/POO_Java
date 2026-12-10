package be.mohammed.labo02;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("  -----Labo 02-----  ");
        System.out.println("-----Exercice 8 -----");
        System.out.println();

        List<String> refs = List.of("ref1", "ref2", "ref3", "ref4", "ref5", "ref6");

        int index = indexDe(refs, "ref3");
        System.out.println("'ref3' se trouve à l'index " + index);

        List<String> result = contenant(refs, "ref");
        if (result.size() > 0) {
            System.out.println("Références trouvées : " + result);
        } else {
            System.out.println("Aucune référence trouvée.");
        }
    }

    static int indexDe(List<String> refs, String ref) {
        for (int i = 0; i < refs.size(); i++) {
            if (refs.get(i).equals(ref)) {
                return i;
            }
        }
        return -1;
    }

    static List<String> contenant(List<String> refs, String morceau) {
        List<String> result = new ArrayList<>();
        for (String ref : refs) {
            if (ref.toLowerCase().contains(morceau.toLowerCase())) {
                result.add(ref);
            }
        }
        return result;
    }
}
