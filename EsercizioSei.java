// Crea una classe nominandola "EsercizioSei"
// Implementa il metodo main
// Dichiara una costante e istanziala con il tuo anno di nascita
// Diciara una variabile e istanziala con l'anno attuale
// Stampa in console il risultato del seguente controllo:
// "il numero dei tuoi anni +1 è un numero pari?"
// Svolgi l'esercizio scrivendo il minor numero di istruzioni possibili

public class EsercizioSei {
    public static void main(String[] args) {
        final int annoNascita = 1989;
        int annoAttuale = 2025;

        System.out.println((annoAttuale - annoNascita + 1) % 2 == 0 );
    }
}
