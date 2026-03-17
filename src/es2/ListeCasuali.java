package es2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class ListeCasuali {

    public static void esegui() {

        int n = 12;

        List<Integer> lista = new ArrayList<>();
        Random random = new Random();

        for (int i = 0; i < n; i++) {
            lista.add(random.nextInt(101));
        }
        Collections.sort(lista);

        System.out.println("Lista di " + n + " numeri casuali (ordinati)");
        System.out.println(lista);

        List<Integer> inversa = new ArrayList<>(lista);
        Collections.reverse(lista);

        System.out.println("Stessa lista ma in reverse \n");
        System.out.println(inversa);

        System.out.println("Valori in posizioni Pari (indice 0,2,4....) \n");
        for (int i = 0; i < lista.size(); i += 2) {
            System.out.println("  posizione " + i + " ==> " + lista.get(i));
        }

        System.out.println("\nValori in posizione Dispari (indice 1,3,5....)");
        for (int i = 1; i < lista.size(); i += 2) {
            System.out.println(" posizione " + i + " ==> " + lista.get(i));
        }

    }
}
