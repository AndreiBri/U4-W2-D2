import es1.ParoleDuplicate;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or

// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

void main(String[] args) {
    System.out.println("Esercizio 1 Parole duplicate \n");
    ParoleDuplicate.esegui();

    System.out.println("Esercizio 2 Liste casuali \n");
    es2.ListeCasuali.esegui();

    System.out.println("\n Esercizio 3 Rubrica Telefonica \n");
    es3.RubricaTelefonica rubrica = new es3.RubricaTelefonica();

    rubrica.aggiungiContatto("Mario Verdi", "12324567890");
    rubrica.aggiungiContatto("Anna Verdi", "3409876543");
    rubrica.aggiungiContatto("Luca Bianchi", "3201112223");
    rubrica.aggiungiContatto("Mario Rossi", "3339998888");

    rubrica.stampaRubrica();

    System.out.println("\nRicerca numero di Anna Verdi:");
    String num = rubrica.cercaPerNome("Anna Verdi");
    System.out.println(num != null ? num : "Non trovato");

    System.out.println("\nChi ha il numero 3339998888?");
    String persona = rubrica.cercaPerTelefono("3339998888");
    System.out.println(persona != null ? persona : "Non trovato");

    System.out.println("\nRimozione Luca Bianchi: \n");
    rubrica.rimuoviContatto("Luca Bianchi \n");

    rubrica.stampaRubrica();
}