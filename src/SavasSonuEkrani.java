import javax.swing.*;
import java.awt.*;

public class SavasSonuEkrani {
    public SavasSonuEkrani(JFrame parentFrame, int oyuncuSkor, int bilgisayarSkor) {
        JDialog dialog = new JDialog(parentFrame, "Savaş Sonu", true);
        dialog.setSize(600, 400);
        dialog.setLayout(new BorderLayout());
        dialog.setLocationRelativeTo(parentFrame);

        String kazanan;
        if (oyuncuSkor > bilgisayarSkor) {
            kazanan = "Kazanan: Oyuncu";
        } else if (bilgisayarSkor > oyuncuSkor) {
            kazanan = "Kazanan: Bilgisayar";
        } else {
            kazanan = "Berabere!";
        }


        JLabel baslikLabel = new JLabel("Savaş Bitti!", SwingConstants.CENTER);
        baslikLabel.setFont(new Font("Arial", Font.BOLD, 24));
        dialog.add(baslikLabel, BorderLayout.NORTH);

        JPanel skorPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        skorPanel.add(new JLabel("Oyuncunun Skoru: " + oyuncuSkor, SwingConstants.CENTER));
        skorPanel.add(new JLabel("Bilgisayarın Skoru: " + bilgisayarSkor, SwingConstants.CENTER));
        skorPanel.add(new JLabel(kazanan, SwingConstants.CENTER));
        dialog.add(skorPanel, BorderLayout.CENTER);

        JButton cikisButton = new JButton("Çıkış");
        cikisButton.addActionListener(e -> System.exit(0));
        dialog.add(cikisButton, BorderLayout.SOUTH);

        dialog.setVisible(true);
    }
}
