import javax.swing.*;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Oyun {
    private static final int MAX_HAMLE =5;

    public static void main(String[] args) {
        new KarsilamaEkrani();
        try {
            FileWriter writer = new FileWriter("SavasSim.txt", false);

            writer.write("");

            writer.close();

        } catch (IOException e) {
            e.printStackTrace();
        }

        Oyuncu oyuncu = new Oyuncu(43, "Oyuncu", 0);
        Oyuncu bilgisayar = new Oyuncu(14, "Bilgisayar", 0);

        List<SavasAraclari> oyuncuKartlari = Oyuncu.kartUret(oyuncu.getSkor(), oyuncu.getOyuncununAdi());
        List<SavasAraclari> bilgisayarKartlari = Oyuncu.kartUret(oyuncu.getSkor(), bilgisayar.getOyuncununAdi());

        List<SavasAraclari> kullanilmisOyuncuKartlar = new ArrayList<>();
        List<SavasAraclari> kullanilmisBilgisayarKartlar = new ArrayList<>();

        kartlariSavastir(oyuncuKartlari, bilgisayarKartlari, kullanilmisOyuncuKartlar, kullanilmisBilgisayarKartlar, oyuncu, bilgisayar);
    }



    public static void kartlariSavastir(
            List<SavasAraclari> oyuncuKartlari,
            List<SavasAraclari> bilgisayarKartlari,
            List<SavasAraclari> kullanilmisOyuncuKartlar,
            List<SavasAraclari> kullanilmisBilgisayarKartlar,
            Oyuncu oyuncu,
            Oyuncu bilgisayar) {

        try {
            FileWriter writer = new FileWriter("SavasSim.txt", true);

        System.out.println("\n--- Savaş Başladı! ---");
        writer.write("\n----- Savaş Başladı! -----\"");

        int hamleSayisi = 0;

        while (hamleSayisi < MAX_HAMLE) {
            hamleSayisi++;
            writer.write("\n");
            System.out.println("\nHamle: " + hamleSayisi);
            writer.write("\nHamle: " + hamleSayisi);

            KartSecimEkrani secimEkrani = new KartSecimEkrani(oyuncuKartlari, kullanilmisOyuncuKartlar,bilgisayarKartlari);
            while (secimEkrani.getSecilenKartlar().size() < 3) {
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            List<SavasAraclari> secilenOyuncuKartlar = secimEkrani.getSecilenKartlar();
            List<SavasAraclari> secilenBilgisayarKartlar = kartSecRastgele(bilgisayarKartlari, kullanilmisBilgisayarKartlar, new Random());
            for (int i = 0; i < 3; i++) {
                SavasAraclari oyuncuKart = secilenOyuncuKartlar.get(i);
                SavasAraclari bilgisayarKart = secilenBilgisayarKartlar.get(i);
                JFrame frame = new JFrame();
                try {
                    SwingUtilities.invokeAndWait(() -> new SavasAniEkrani(frame, oyuncuKart, bilgisayarKart));
                } catch (InterruptedException | InvocationTargetException e) {
                    throw new RuntimeException(e);
                }

                saldiriHesapla(oyuncuKart, bilgisayarKart, oyuncu, bilgisayar);

               System.out.println("Sonuç:");
                writer.write("\nSonuç:");
                System.out.println("Oyuncu Kartı Kalan Dayanıklılık: " + oyuncuKart.getDayaniklilik());
                writer.write("\nOyuncu Kartı Kalan Dayanıklılık: " + oyuncuKart.getDayaniklilik());
                System.out.println("Bilgisayar Kartı Kalan Dayanıklılık: " + bilgisayarKart.getDayaniklilik());
                writer.write("\nBilgisayar Kartı Kalan Dayanıklılık: " + bilgisayarKart.getDayaniklilik());
            }
            int oyuncuSayac=0;
            int bilgisayarSayac=0;
            for (SavasAraclari kart : oyuncuKartlari) {
                if (kart.getDayaniklilik() <= 0) {
                    oyuncuSayac++;
                }
            }
            for (SavasAraclari kart : bilgisayarKartlari) {
                if (kart.getDayaniklilik() <= 0) {
                    bilgisayarSayac++;
                }
            }
            System.out.println("Oyuncu Sayac: " + oyuncuSayac);
            System.out.println("Bilgisayar Sayac: " + bilgisayarSayac);
            int oyuncuKontrol=oyuncuKartlari.size()-oyuncuSayac;
            System.out.println("Oyuncu kontrol:"+oyuncuKontrol);
            int bilgisayarKontrol=bilgisayarKartlari.size()-bilgisayarSayac;
            System.out.println("Bilgisayar kontrol:"+bilgisayarKontrol);

            if(oyuncuKontrol<=3){
                System.out.println("Bilgisayar kazandı.");
                break;
            }
            if(bilgisayarKontrol<=3){
                System.out.println("Oyuncu kazandı.");
                break;
            }
            int oyuncubitis=0;
            int bilgisayarbitis=0;
            if (hamleSayisi < MAX_HAMLE ) {
                SavasAraclari yeniOyuncuKart = Oyuncu.kartUret(oyuncu.getOyuncununAdi(), oyuncu.getSkor());
                oyuncuKartlari.add(yeniOyuncuKart);
                SavasAraclari yeniBilgisayarKart = Oyuncu.kartUret(bilgisayar.getOyuncununAdi(), bilgisayar.getSkor());
                bilgisayarKartlari.add(yeniBilgisayarKart);

                if (oyuncuKontrol==2){
                    SavasAraclari yeniOyuncuKart2 = Oyuncu.kartUret(oyuncu.getOyuncununAdi(), oyuncu.getSkor());
                    oyuncuKartlari.add(yeniOyuncuKart2);
                    oyuncubitis++;
                }
                if (bilgisayarKontrol==2){
                    SavasAraclari yeniBilgisayarKart2 = Oyuncu.kartUret(bilgisayar.getOyuncununAdi(), bilgisayar.getSkor());
                    bilgisayarKartlari.add(yeniBilgisayarKart2);
                    bilgisayarbitis++;
                }
            }
            if(oyuncubitis==1){
                System.out.println("Oyuncuya önceki el 2 kart eklendi bu yüzden oyun sona erdi.");
                break;
            }
            if(bilgisayarbitis==1){
                System.out.println("Bilgisayara önceki el 2 kart eklendi bu yüzden oyun sona erdi.");
                break;
            }
        }


        System.out.println("\n--- Oyun Sona Erdi! ---");
        writer.write("\n--- Oyun Sona Erdi! ---");
        System.out.println("Oyuncunun Skoru: " + oyuncu.getSkor());
        writer.write("\nOyuncunun Skoru: " + oyuncu.getSkor());
        System.out.println("Bilgisayarın Skoru: " + bilgisayar.getSkor());
        writer.write("\nBilgisayarın Skoru: " + bilgisayar.getSkor());
        JFrame anaFrame = new JFrame();
        SwingUtilities.invokeLater(() -> new SavasSonuEkrani(anaFrame, oyuncu.getSkor(), bilgisayar.getSkor()));
            writer.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public static void saldiriHesapla(SavasAraclari oyuncuKart, SavasAraclari bilgisayarKart, Oyuncu oyuncu, Oyuncu bilgisayar) {

        try {
            FileWriter writer = new FileWriter("SavasSim.txt", true);

       System.out.println();

        System.out.println("Oyuncu Kartı: " + oyuncuKart.getIsim() + " (Dayanıklılık: " + oyuncuKart.getDayaniklilik() + ", Vuruş: " + oyuncuKart.getVurus() + ")");
        writer.write("\nOyuncu Kartı: " + oyuncuKart.getIsim() + " (Dayanıklılık: " + oyuncuKart.getDayaniklilik() + ", Vuruş: " + oyuncuKart.getVurus() + ")");
        System.out.println("Bilgisayar Kartı: " + bilgisayarKart.getIsim() + " (Dayanıklılık: " + bilgisayarKart.getDayaniklilik() + ", Vuruş: " + bilgisayarKart.getVurus() + ")");
        writer.write("\nBilgisayar Kartı: " + bilgisayarKart.getIsim() + " (Dayanıklılık: " + bilgisayarKart.getDayaniklilik() + ", Vuruş: " + bilgisayarKart.getVurus() + ")");
        writer.write("\n oyuncu kart seviye puani:"+oyuncuKart.KartPuaniGoster());
            writer.write("\n bilgisayar kart seviye puani:"+bilgisayarKart.KartPuaniGoster());
        System.out.println();
        int oyuncuHasar = oyuncuKart.getVurus();
        int bilgisayarHasar = bilgisayarKart.getVurus();

        switch (oyuncuKart) {
            case HavaAraclari havaAraclari when bilgisayarKart instanceof KaraAraclari ->
                    oyuncuHasar += havaAraclari.getKaraVurusAvantaji();
            case KaraAraclari karaAraclari when bilgisayarKart instanceof DenizAraclari ->
                    oyuncuHasar += karaAraclari.getDenizVurusAvantaji();
            case DenizAraclari denizAraclari when bilgisayarKart instanceof HavaAraclari ->
                    oyuncuHasar += denizAraclari.getHavaVurusAvantaji();
            default -> {
            }
        }

        switch (bilgisayarKart) {
            case HavaAraclari havaAraclari when oyuncuKart instanceof KaraAraclari ->
                    bilgisayarHasar += havaAraclari.getKaraVurusAvantaji();
            case KaraAraclari karaAraclari when oyuncuKart instanceof DenizAraclari ->
                    bilgisayarHasar += karaAraclari.getDenizVurusAvantaji();
            case DenizAraclari denizAraclari when oyuncuKart instanceof HavaAraclari ->
                    bilgisayarHasar += denizAraclari.getHavaVurusAvantaji();
            default -> {
            }
        }

        oyuncuKart.durumGuncelle(bilgisayarHasar);
        bilgisayarKart.durumGuncelle(oyuncuHasar);

        if (bilgisayarKart.getDayaniklilik() <= 0 && oyuncuKart.getDayaniklilik() > 0) {
            System.out.println("Oyuncunun kartı kazandı: " + oyuncuKart.getIsim());
            writer.write("\nOyuncunun kartı kazandı: " + oyuncuKart.getIsim());
            System.out.println();
            int puanArtisi = Math.max(10, bilgisayarKart.getSeviyepuani());
            oyuncuKart.setSeviyepuani(oyuncuKart.getSeviyepuani() + puanArtisi);
            oyuncu.setSkor(oyuncu.getSkor() + puanArtisi);
        }

        else if (oyuncuKart.getDayaniklilik() <= 0 && bilgisayarKart.getDayaniklilik() > 0) {
            System.out.println("Bilgisayarın kartı kazandı: " + bilgisayarKart.getIsim());
            writer.write("\nBilgisayarın kartı kazandı: " + bilgisayarKart.getIsim());
            System.out.println();
            int puanArtisi = Math.max(10, oyuncuKart.getSeviyepuani());
            bilgisayarKart.setSeviyepuani(bilgisayarKart.getSeviyepuani() + puanArtisi);
            bilgisayar.setSkor(bilgisayar.getSkor() + puanArtisi);
        }
        else if(oyuncuKart.getDayaniklilik() <= 0 && bilgisayarKart.getDayaniklilik() <= 0) {
            System.out.println("İkiside öldü 10 ar puan aldılar.");
            writer.write("\nİkiside öldü 10 ar puan aldılar.");
            int puanArtisi = Math.max(10, oyuncuKart.getSeviyepuani());
            bilgisayarKart.setSeviyepuani(bilgisayarKart.getSeviyepuani() + puanArtisi);
            bilgisayar.setSkor(bilgisayar.getSkor() + puanArtisi);
            int puanArtisi2 = Math.max(10, bilgisayarKart.getSeviyepuani());
            oyuncuKart.setSeviyepuani(oyuncuKart.getSeviyepuani() + puanArtisi2);
            oyuncu.setSkor(oyuncu.getSkor() + puanArtisi2);
        }
            writer.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public static List<SavasAraclari> kartSecRastgele(List<SavasAraclari> kartlar, List<SavasAraclari> kullanilmisKartlar, Random rand) {

        List<SavasAraclari> secilenKartlar = new ArrayList<>();

        List<SavasAraclari> gecerliKartlar = kartlar.stream()

                .filter(kart -> kart.getDayaniklilik() > 0)
                .collect(Collectors.toList());
        try {
            FileWriter writer = new FileWriter("SavasSim.txt", true);
        while (secilenKartlar.size() < 3) {
            int rastgeleIndex = rand.nextInt(gecerliKartlar.size());
            SavasAraclari secilenKart = gecerliKartlar.get(rastgeleIndex);

            if (!secilenKartlar.contains(secilenKart) && !kullanilmisKartlar.contains(secilenKart)) {
                secilenKartlar.add(secilenKart);
                kullanilmisKartlar.add(secilenKart);
            }

            if (kullanilmisKartlar.size() == gecerliKartlar.size()) {
                System.out.println("\nBilgisayarın tüm geçerli kartları seçildi. Kartlar yeniden seçilebilir hale getiriliyor.");
                kullanilmisKartlar.clear();
            }
        }
            writer.close();

        } catch (IOException e) {
            e.printStackTrace();
        }

        return secilenKartlar;
    }

}