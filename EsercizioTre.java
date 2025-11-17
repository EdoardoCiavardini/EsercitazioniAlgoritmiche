// Crea una classe nominandola "EsercizioTre"
// Implementa il metodo main
// Dichiara due costanti e instanziale con il tuo nome e il tuo cognome
// Stampa in console la somma aritmetica (totale dei caratteri) delle costanti

public class EsercizioTre {
    public static void main (String[] args) {
        final String nome = "Edoardo";
        final String cognome = "Ciavardini";

        int totCaratteri = nome.length() + cognome.length();

        System.out.println("totale caratteri: " + totCaratteri);
    }
}
