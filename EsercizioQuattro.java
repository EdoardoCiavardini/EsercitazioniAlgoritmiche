// Crea una classe nominandola "EsercizioQuattro"
// Implementa il metodo main
// Dichiara una costante e istanziala con il tuo anno di nascita
// Dichiara una variabile e istanziala con l'anno attuale
// Stampa in console la tua età
// Stampa in console il risultato del controllo della tua maggiore età

public class EsercizioQuattro {
    public static void main(String[] args) {
        final int annoNascita = 1989;
        int annoAttuale = 2025;

        int etaAttuale = annoAttuale - annoNascita;

        boolean maggiorenne = etaAttuale >= 18;

        System.out.println(etaAttuale);
        System.out.println(maggiorenne);
    }
}
