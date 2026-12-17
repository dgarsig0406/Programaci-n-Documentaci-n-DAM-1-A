package doc;

import java.util.ArrayList;
import java.util.List;

public class Helper {
    public static int obtenerNumeroCaracteresCadena (String frase) {
        return frase.length();
    }

    public static int obtenerNumeroVocalesCaracteres (String frase) {
        //List<Character> caracteresVocales = List.of('a','e','i','o','u','á','é','í','ó','ú','ü');
        int contadorVocales = 0;
        for (int i = 0; i < frase.length(); i++) {
            char caracter = frase.toLowerCase().charAt(i) ;
            //if (caracteresVocales.contains(caracter))
                //contadorVocales++;

          if (caracter == 'a' || caracter == 'e' || caracter == 'o' || caracter == 'u' || caracter == 'i' || caracter == 'á' || caracter == 'é' || caracter == 'ó' || caracter == 'ú' || caracter == 'í' || caracter == 'ü'  ) {
              contadorVocales++;
          }
        }

        return contadorVocales;
    }


}
