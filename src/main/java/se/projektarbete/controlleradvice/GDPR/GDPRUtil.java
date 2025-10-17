package se.projektarbete.controlleradvice.GDPR;

// Den här klassen används för att dölja eller maskera känslig information
// till exempel namn på produkter eller användare
public class GDPRUtil {

    // Maskerar en text så att bara de två första tecknen syns
    // Resten byts ut mot stjärnor (*)
    public static String mask(String text) {
        // Om texten är tom eller null returneras ****
        if (text == null || text.isBlank()) return "****";

        // Om texten är väldigt kort returneras **
        if (text.length() <= 2) return "**";

        // Räknar ut hur många tecken som ska synas
        int visible = Math.min(2, text.length());

        // Returnerar de första tecknen + resten som stjärnor
        return text.substring(0, visible) + "*".repeat(text.length() - visible);
    }

    // Anonymiserar ett produktnamn genom att använda mask-metoden ovan
    public static String anonymizeProductName(String name) {
        return mask(name);
    }
}
