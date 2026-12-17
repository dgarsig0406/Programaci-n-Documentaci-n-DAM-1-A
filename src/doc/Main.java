package doc;

import java.util.Scanner;

public class Main {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ponme una frase: ");
        String frase = scanner.nextLine();
        int nCaracteres = Helper.obtenerNumeroCaracteresCadena(frase);
        System.out.printf("El número de caracteres es: %d%n", nCaracteres);
        int nVocales = Helper.obtenerNumeroVocalesCaracteres(frase);
        System.out.printf("El número de vocales es: %d%n", nVocales);

    }
}
