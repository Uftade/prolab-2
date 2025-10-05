import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

public class KartSecimEkrani {
    private final JFrame frame;
    private final JPanel kartPanel;
    private final JPanel bilgisayarKartPanel;
    private final List<SavasAraclari> secilenKartlar;
    private final List<SavasAraclari> mevcutKartlar;
    private final List<SavasAraclari> kullanilmisKartlar;
    private final List<SavasAraclari> bilgisayarKartlari;

    public KartSecimEkrani(List<SavasAraclari> mevcutKartlar, List<SavasAraclari> kullanilmisKartlar, List<SavasAraclari> bilgisayarKartlari) {
        this.mevcutKartlar = mevcutKartlar;
        this.kullanilmisKartlar = kullanilmisKartlar;
        this.bilgisayarKartlari = bilgisayarKartlari;
        secilenKartlar = new ArrayList<>();

        frame = new JFrame("Kart Seçimi");
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setUndecorated(true);
        frame.setLayout(new BorderLayout());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
                    System.exit(0);
                }
            }
        });

        kartPanel = new JPanel();
        kartPanel.setLayout(new GridLayout(0, 10, 10, 10));
        frame.add(kartPanel, BorderLayout.NORTH);
        kartPanel.setBackground(Color.white);


        bilgisayarKartPanel = new JPanel();
        bilgisayarKartPanel.setLayout(new GridLayout(0, 10, 10, 10));
        frame.add(bilgisayarKartPanel, BorderLayout.SOUTH);
        bilgisayarKartPanel.setBackground(Color.white);

        frame.getContentPane().setBackground(Color.white);

        int oyuncuPuan = 0;
        int bilgisayarPuan=0;
        for (SavasAraclari savasAraclari : mevcutKartlar) {
            oyuncuPuan += savasAraclari.getSeviyepuani();
        }
        for (SavasAraclari savasAraclari : bilgisayarKartlari) {
            bilgisayarPuan += savasAraclari.getSeviyepuani();
        }
        JLabel bilgiLabel = new JLabel("<html>Oyuncu Puanı:"+oyuncuPuan+"<br>Bilgisayar Puanı:"+bilgisayarPuan+"</html>");
        bilgiLabel.setFont(new Font("Arial", Font.BOLD, 32));
        frame.add(bilgiLabel, BorderLayout.CENTER);

        int kartGenislik = 100;
        int kartYukseklik = 150;


        for (SavasAraclari kart : mevcutKartlar) {
            JPanel kartPaneli = new JPanel();
            kartPaneli.setLayout(new BorderLayout());
            kartPaneli.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));

            JLabel kartGorselLabel = new JLabel();
            kartGorselLabel.setHorizontalAlignment(SwingConstants.CENTER);
            kartGorselLabel.setIcon(KartSecimiYardimcisi.kartGorseliniBoyutlandir(kart.getFotoYolu(), kartGenislik, kartYukseklik));

            JPanel kartBilgiPanel = new JPanel();
            kartBilgiPanel.setLayout(new GridLayout(4, 1));

            JLabel isimLabel = new JLabel(kart.getIsim(), SwingConstants.CENTER);
            JLabel dayaniklilikLabel = new JLabel("Dayanıklılık: " + kart.getDayaniklilik(), SwingConstants.CENTER);
            JLabel vurusLabel = new JLabel("Vuruş Gücü: " + kart.getVurus(), SwingConstants.CENTER);
            JLabel skorLabel = new JLabel("Skor: " + kart.getSeviyepuani(), SwingConstants.CENTER);

            isimLabel.setFont(new Font("Arial", Font.BOLD, 12));
            dayaniklilikLabel.setFont(new Font("Arial", Font.PLAIN, 12));
            vurusLabel.setFont(new Font("Arial", Font.PLAIN, 12));
            skorLabel.setFont(new Font("Arial", Font.PLAIN, 12));

            kartBilgiPanel.add(isimLabel);
            kartBilgiPanel.add(dayaniklilikLabel);
            kartBilgiPanel.add(vurusLabel);
            kartBilgiPanel.add(skorLabel);

            if (kart.getDayaniklilik() <= 0) {
                kartGorselLabel.setEnabled(false);
                isimLabel.setEnabled(false);
                dayaniklilikLabel.setEnabled(false);
                vurusLabel.setEnabled(false);
                skorLabel.setEnabled(false);
            }

            kartPaneli.add(kartGorselLabel, BorderLayout.CENTER);
            kartPaneli.add(kartBilgiPanel, BorderLayout.SOUTH);

            kartPaneli.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    if (kart.getDayaniklilik() > 0) {
                        if (kullanilmisKartlar.contains(kart)) {
                            if (kullanilmisKartlar.size() == mevcutKartlar.size() || secilenKartlar.size() >= mevcutKartlar.size() - kullanilmisKartlar.size()) {
                                kullanilmisKartlar.remove(kart);
                            } else {
                                JOptionPane.showMessageDialog(frame, "Bu kart daha önce kullanıldı! Tüm kartlar seçilene kadar seçilemez.", "Hata", JOptionPane.WARNING_MESSAGE);
                                return;
                            }
                        }

                        if (secilenKartlar.contains(kart)) {
                            secilenKartlar.remove(kart);
                            kartGorselLabel.setEnabled(true);
                            isimLabel.setEnabled(true);
                            dayaniklilikLabel.setEnabled(true);
                            vurusLabel.setEnabled(true);
                            skorLabel.setEnabled(true);
                        } else if (secilenKartlar.size() < 3) {
                            secilenKartlar.add(kart);
                            kartGorselLabel.setEnabled(false);
                            isimLabel.setEnabled(false);
                            dayaniklilikLabel.setEnabled(false);
                            vurusLabel.setEnabled(false);
                            skorLabel.setEnabled(false);

                            if (secilenKartlar.size() == 3) {
                                kullanilmisKartlar.addAll(secilenKartlar);
                                JOptionPane.showMessageDialog(frame, "Kartlar seçildi! Bir sonraki tura geçebilirsiniz.");
                                frame.dispose();
                            }
                        } else {
                            JOptionPane.showMessageDialog(frame, "Sadece 3 kart seçebilirsiniz!", "Hata", JOptionPane.WARNING_MESSAGE);
                        }
                    } else {
                        JOptionPane.showMessageDialog(frame, "Bu kart ölmüş, tekrar seçilemez!", "Hata", JOptionPane.ERROR_MESSAGE);
                    }
                }
            });

            kartPanel.add(kartPaneli);
        }

        for (SavasAraclari kart : bilgisayarKartlari) {
            JPanel kartPaneli = new JPanel();
            kartPaneli.setLayout(new BorderLayout());
            kartPaneli.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2)); // Çerçeve

            JLabel kartGorselLabel = new JLabel();
            kartGorselLabel.setHorizontalAlignment(SwingConstants.CENTER);
            kartGorselLabel.setPreferredSize(new Dimension(kartGenislik, kartYukseklik));
            kartGorselLabel.setBackground(Color.GRAY);
            kartGorselLabel.setOpaque(true);

            kartPaneli.add(kartGorselLabel, BorderLayout.CENTER);
            bilgisayarKartPanel.add(kartPaneli);
        }


        frame.setVisible(true);
    }

    public List<SavasAraclari> getSecilenKartlar() {
        return secilenKartlar;
    }
}