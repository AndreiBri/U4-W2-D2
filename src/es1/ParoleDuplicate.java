package es1;

import java.util.*;

public class ParoleDuplicate {

    public static void esegui() {
        // valori di prova hard-coded
        String[] input = {"casa", "cane", "gatto", "casa", "auto", "cane", "sole", "luna", "sole"};

        List<String> tutte = Arrays.asList(input);   // o new ArrayList<>(Arrays.asList(input))

        Set<String> uniche = new HashSet<>(tutte);
        System.out.println("Numero parole distinte: " + uniche.size());

        List<String> duplicate = new ArrayList<>();
        Set<String> viste = new HashSet<>();

        for (String parola : tutte) {
            if (!viste.add(parola) && !duplicate.contains(parola)) {
                duplicate.add(parola);
            }
        }

        System.out.println("Parole duplicate: " + duplicate);

        List<String> ordinate = new ArrayList<>(uniche);
        Collections.sort(ordinate);

        System.out.println("\nParole distinte in ordine alfabetico:");
        for (String s : ordinate) {
            System.out.println("  " + s);
        }
    }
}
