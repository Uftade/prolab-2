import javax.swing.*;
import java.awt.*;

public class KartSecimiYardimcisi {

    public static ImageIcon kartGorseliniBoyutlandir(String fotoYolu, int genislik, int yukseklik) {
        try {
            ImageIcon icon = new ImageIcon(fotoYolu);
            Image scaledImage = icon.getImage().getScaledInstance(genislik, yukseklik, Image.SCALE_SMOOTH);
            return new ImageIcon(scaledImage);
        } catch (Exception e) {
            System.err.println("Görsel yüklenirken hata oluştu: " + fotoYolu);
            return null;
        }
    }
}
