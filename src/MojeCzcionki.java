
import java.awt.Font;
import java.io.InputStream;// do odczytania plików

public class MojeCzcionki {

    public static Font CzcionkaUnifraktur(float size) {
        try {//szukanie czcionki w pliku
            InputStream stream =
                    MojeCzcionki.class.getResourceAsStream(/*getResourceAsStream()
To metoda, która szuka wskazanego zasobu i zwraca strumień
umożliwiający jego odczytanie.*/
                            "/czcionki/ManufacturingConsent-Regular.ttf"
                    );

            if (stream == null) {
                throw new RuntimeException(
                        "Nie znaleziono czcionki!"
                );
            }

            Font font = Font.createFont(
                    Font.TRUETYPE_FONT, stream
            );

            stream.close();

//deriveFont(size) pozwala utworzyć wariant czcionki o wybranym rozmiarze.
            return font.deriveFont(size);

        } catch (Exception e) {
            e.printStackTrace();
            //Jeśli nie uda się wczytać UnifrakturCook, program użyje zwykłej czcionki Serif.
            return new Font("Serif", Font.PLAIN, (int) size);
        }
    }
}
