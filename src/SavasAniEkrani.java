import javax.swing.*;
import java.awt.*;

public class SavasAniEkrani {
    public SavasAniEkrani(JFrame parentFrame, SavasAraclari oyuncuKart, SavasAraclari bilgisayarKart) {
        JDialog dialog = new JDialog(parentFrame, "Savaş Anı", true);
        dialog.setSize(800, 600);
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        dialog.setLayout(new BorderLayout());
        dialog.setLocationRelativeTo(parentFrame);

        JPanel savasPaneli = new JPanel(new GridLayout(1, 2, 10, 10));

        JPanel oyuncuKartPaneli = kartPaneliOlustur(oyuncuKart, "Oyuncunun Kartı");
        savasPaneli.add(oyuncuKartPaneli);

        JPanel bilgisayarKartPaneli = kartPaneliOlustur(bilgisayarKart, "Bilgisayarın Kartı");
        savasPaneli.add(bilgisayarKartPaneli);

        dialog.add(savasPaneli, BorderLayout.CENTER);

        JButton devamButton = new JButton("Devam");
        devamButton.addActionListener(e -> dialog.dispose());
        dialog.add(devamButton, BorderLayout.SOUTH);

        dialog.setVisible(true);
    }

    private JPanel kartPaneliOlustur(SavasAraclari kart, String baslik) {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder(baslik));

        JLabel kartGorselLabel = new JLabel();
        kartGorselLabel.setHorizontalAlignment(SwingConstants.CENTER);
        kartGorselLabel.setIcon(KartSecimiYardimcisi.kartGorseliniBoyutlandir(kart.getFotoYolu(), 150, 200));

        JPanel bilgiPanel = new JPanel(new GridLayout(4, 1));
        bilgiPanel.add(new JLabel("İsim: " + kart.getIsim(), SwingConstants.CENTER));
        bilgiPanel.add(new JLabel("Dayanıklılık: " + kart.getDayaniklilik(), SwingConstants.CENTER));
        bilgiPanel.add(new JLabel("Vuruş Gücü: " + kart.getVurus(), SwingConstants.CENTER));
        bilgiPanel.add(new JLabel("Skor: " + kart.getSeviyepuani(), SwingConstants.CENTER));

        panel.add(kartGorselLabel, BorderLayout.CENTER);
        panel.add(bilgiPanel, BorderLayout.SOUTH);

        return panel;
    }
}
