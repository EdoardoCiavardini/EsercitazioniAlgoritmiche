// Crea una classe nominandola "EsercizioOtto"
// Implementa il metodo main
// Dischiara una variabile a cui assegnare il valore "Ciao Mondo"
// Stampa in console il risultato del seguente controllo:
// "l'indice della prima lettera 'o' nella stringa è un numero pari?"


public class EsercizioOtto {
    public static void main(String[] args) {
        String nome = "Ciao Mondo";

        int indice = nome.indexOf('o');

        boolean indicePari = indice % 2 == 0;

        System.out.println("L'indice della prima 'o' è pari? " + indicePari);

    }
}
