// Crea una classe nominandola "EsercizioDue"
// Implementa il metodo main
// Scegliendo il tipo dato corretto e più performante (con minor spreco di memoria possibile)
// dichiara delle variabili che dovranno essere istanziate con i seguenti dati in input:
// - Età di una persona
// - Timestamp (differenza in secondi tra la data odierna e l'1/1/1970
// - Reddito medio di una persona
// - Nome e Cognome di una persona
// - Esito del controllo della maggiore età di una persona (età >= 18)
// - Iniziale del cognome di una persona
// Istanzia tutte le variabili
// Stampa in console i valore di tutte le variabili definite

public class EsercizioDue {
    public static void main (String[] args) {
        byte eta = 36;
        long timestamp = System.currentTimeMillis() / 1000;
        String time = timestamp + " secondi dal 1/1/1970 ad ora.";
        float reddito = 1500.50f;
        String mensile = reddito + "€";
        String anagrafico = "Mimmo Strano";
        boolean maggiorenne = eta >= 18;
        char inizialeCogmone = 'S';

        System.out.println(eta);
        System.out.println(time);
        System.out.println(mensile);
        System.out.println(anagrafico);
        System.out.println(maggiorenne);
        System.out.println(inizialeCogmone);
    }
}
