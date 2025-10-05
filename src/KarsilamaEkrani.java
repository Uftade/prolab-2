import javax.swing.*;
import java.awt.*;

public class KarsilamaEkrani {
    private boolean devamEt = false;

    public KarsilamaEkrani() {
        JFrame frame = new JFrame("Hoş Geldiniz");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setUndecorated(true);
        frame.setLayout(null);

        Dimension ekranBoyutu = Toolkit.getDefaultToolkit().getScreenSize();
        int ekranGenislik = ekranBoyutu.width;
        int ekranYukseklik = ekranBoyutu.height;

        JPanel arkaPlan = new JPanel();
        arkaPlan.setBackground(Color.BLACK);
        arkaPlan.setBounds(0, 0, ekranGenislik, ekranYukseklik);
        frame.setContentPane(arkaPlan);
        arkaPlan.setLayout(null);

        JLabel hosgeldinizLabel = new JLabel("Hoş Geldiniz!", SwingConstants.CENTER);
        hosgeldinizLabel.setFont(new Font("Arial", Font.BOLD, 60));
        hosgeldinizLabel.setForeground(Color.WHITE);
        int baslikGenislik = 800;
        int baslikYukseklik = 80;
        int baslikX = (ekranGenislik - baslikGenislik) / 2;
        int baslikY = 100;
        hosgeldinizLabel.setBounds(baslikX, baslikY, baslikGenislik, baslikYukseklik);
        arkaPlan.add(hosgeldinizLabel);

        JLabel bilgiLabel = new JLabel("Oyuna başlamak için aşağıdaki butona tıklayın.", SwingConstants.CENTER);
        bilgiLabel.setFont(new Font("Arial", Font.PLAIN, 48));
        bilgiLabel.setForeground(Color.WHITE);
        int bilgiGenislik = 1000;
        int bilgiYukseklik = 50;
        int bilgiX = (ekranGenislik - bilgiGenislik) / 2;
        int bilgiY = 200;
        bilgiLabel.setBounds(bilgiX, bilgiY, bilgiGenislik, bilgiYukseklik);
        arkaPlan.add(bilgiLabel);

        JButton baslaButton = new JButton("Oyuna Başla");
        baslaButton.setFont(new Font("Arial", Font.BOLD, 24));
        int butonGenislik = 300;
        int butonYukseklik = 100;
        int butonX = (ekranGenislik - butonGenislik) / 2;
        int butonY = ekranYukseklik - butonYukseklik - 100;
        baslaButton.setBounds(butonX, butonY, butonGenislik, butonYukseklik);
        baslaButton.setHorizontalTextPosition(SwingConstants.CENTER);
        baslaButton.setVerticalTextPosition(SwingConstants.BOTTOM);
        baslaButton.setIcon(new ImageIcon("src/images/BaslaButonu.png"));
        baslaButton.setFocusPainted(false);
        baslaButton.setContentAreaFilled(false);
        baslaButton.setBorderPainted(false);
        baslaButton.addActionListener(e -> {
            devamEt = true;
            frame.dispose();
        });
        arkaPlan.add(baslaButton);

        frame.setVisible(true);

        while (!devamEt) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
