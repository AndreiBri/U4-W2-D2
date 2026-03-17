package es1;

import java.util.ArrayList;
import java.util.List;

public class ParoleDuplicate {

    public static void esegui(String[] args) {
        if (args.length == 0) {
            System.out.println("Errore: fornire il numero N e poi N parole come argomento");
            System.out.println("Esempio: java Main 5 ciao mondo ciao java");
            return;
        }

        int n;
        try {
            n = Integer.parseInt(args[0]);
        } catch (NumberFormatException e) {
            System.out.println("Primo argomento deve essere un numero intero");
            return;
        }

        if (args.length != n + 1) {
            System.out.println("Devono esserci esattamente" + n + " parole dopo il numero");
            return;
        }

        List<String> tutte = new ArrayList<>();
        for (int i = 1; i < args.length; i++) {
            tutte.add(args[i]);
        }

    }
}
