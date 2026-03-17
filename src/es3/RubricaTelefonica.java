package es3;

import java.util.HashMap;

public class RubricaTelefonica {

    private HashMap<String, String> contatti;

    public RubricaTelefonica() {
        contatti = new HashMap<>();
    }

    public void aggiungiContatto(String nome, String telefono) {
        if (nome == null || nome.trim().isEmpty()) {
            System.out.println("Errore: il nome non puo essere vuoto");
            return;
        }
        if (telefono == null || telefono.trim().isEmpty()) {
            System.out.println("Errore: il numero non puo essere vuoto");
            return;
        }

        contatti.put(nome.trim(), telefono.trim());
        System.out.println("Aggiungo/aggiornato: " + nome + " ==> " + telefono);

    }

    public boolean rimuoviContatto(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            System.out.println("Errore: nome non valido");
            return false;
        }

        String rimosso = contatti.remove(nome.trim());
        if (rimosso != null) {
            System.out.println("Rimosso contatto: " + nome);
            return true;
        } else {
            System.out.println("Contatto non trovato: " + nome);
            return false;
        }
    }
}
