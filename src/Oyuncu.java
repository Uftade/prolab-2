import java.util.LinkedList;
import java.util.List;
import java.util.Random;

public class Oyuncu {
    private int OyuncuId = 0;
    private String OyuncununAdi;
    private int skor = 0;
    private List<SavasAraclari> kartListesi;

    public Oyuncu() {}

    public Oyuncu(int oyuncuId, int skor) {
        this.OyuncuId = oyuncuId;
        this.OyuncununAdi = "Bilgisayar";
        this.skor = skor;
    }

    public Oyuncu(int oyuncuId, String oyuncuAdi, int skor) {
        this.OyuncuId = oyuncuId;
        this.OyuncununAdi = oyuncuAdi;
        this.skor = skor;
    }


    public int getOyuncuId() {
        return OyuncuId;
    }

    public String getOyuncununAdi() {
        return OyuncununAdi;
    }

    public int getSkor() {
        return skor;
    }

    public void setOyuncuId(int oyuncuId) {
        OyuncuId = oyuncuId;
    }

    public void setOyuncununAdi(String oyuncununAdi) {
        OyuncununAdi = oyuncununAdi;
    }

    public void setSkor(int skor) {
        this.skor = skor;
    }

    public List<SavasAraclari> getKartListesi() {
        return kartListesi;
    }

    public void setKartListesi(List<SavasAraclari> kartListesi) {
        this.kartListesi = kartListesi;
    }

    List<SavasAraclari> oyuncuKartlari;
    List<SavasAraclari> bilgisayarKartlari;

    static int oyuncuObusSayac = 0;
    static int bilgisayarObusSayac = 0;
    static int oyuncuFirkateynSayac = 0;
    static int bilgisayarFirkateynSayac = 0;
    static int oyuncuUcakSayac = 0;
    static int bilgisayarUcakSayac = 0;
    static int oyuncuKfsSayac = 0;
    static int bilgisayarKfsSayac = 0;
    static int oyuncuSihaSayac = 0;
    static int bilgisayarSihaSayac = 0;
    static int oyuncuSidaSayac = 0;
    static int bilgisayarSidaSayac = 0;


    public static List<SavasAraclari> kartUret(int skor, String oyuncuTipi) {
        List<SavasAraclari> kartlar = new LinkedList<>();
        Random rand = new Random();

        if(skor<20){
            for (int i = 0; i < 6; i++) {

                int sayi=rand.nextInt(3)+1;


                switch (sayi) {
                    case 1:
                        if (oyuncuTipi.equals("Oyuncu")) {
                            oyuncuObusSayac++;
                            kartlar.add(new Obus(0, "Obus" + oyuncuObusSayac, "src/images/Obus.png",20));
                        } else {
                            bilgisayarObusSayac++;
                            kartlar.add(new Obus(0, "Obus" + bilgisayarObusSayac, "src/images/Obus.png",20));
                        }
                        break;
                    case 2:
                        if (oyuncuTipi.equals("Oyuncu")) {
                            oyuncuFirkateynSayac++;
                            kartlar.add(new Firkateyn(0, "Firkateyn" + oyuncuFirkateynSayac, "src/images/Firkateyn.png",25));
                        } else {
                            bilgisayarFirkateynSayac++;
                            kartlar.add(new Firkateyn(0, "Firkateyn" + bilgisayarFirkateynSayac, "src/images/Firkateyn.png",25));
                        }
                        break;
                    case 3:
                        if (oyuncuTipi.equals("Oyuncu")) {
                            oyuncuUcakSayac++;
                            kartlar.add(new Ucak(0, "Ucak" + oyuncuUcakSayac, "src/images/Ucak.png",20));
                        } else {
                            bilgisayarUcakSayac++;
                            kartlar.add(new Ucak(0, "Ucak" + bilgisayarUcakSayac, "src/images/Ucak.png",20));
                        }
                        break;
                }
            }
        }
        else if(skor>=20){
            for (int i = 0; i < 6; i++) {

                int sayi=rand.nextInt(6)+1;


                switch (sayi) {
                    case 1:
                        if (oyuncuTipi.equals("Oyuncu")) {
                            oyuncuObusSayac++;
                            kartlar.add(new Obus(0, "Obus" + oyuncuObusSayac, "src/images/Obus.png",20));
                        } else {
                            bilgisayarObusSayac++;
                            kartlar.add(new Obus(0, "Obus" + bilgisayarObusSayac, "src/images/Obus.png",20));
                        }
                        break;
                    case 2:
                        if (oyuncuTipi.equals("Oyuncu")) {
                            oyuncuFirkateynSayac++;
                            kartlar.add(new Firkateyn(0, "Firkateyn" + oyuncuFirkateynSayac, "src/images/Firkateyn.png",25));
                        } else {
                            bilgisayarFirkateynSayac++;
                            kartlar.add(new Firkateyn(0, "Firkateyn" + bilgisayarFirkateynSayac, "src/images/Firkateyn.png",25));
                        }
                        break;
                    case 3:
                        if (oyuncuTipi.equals("Oyuncu")) {
                            oyuncuUcakSayac++;
                            kartlar.add(new Ucak(0, "Ucak" + oyuncuUcakSayac, "src/images/Ucak.png",20));
                        } else {
                            bilgisayarUcakSayac++;
                            kartlar.add(new Ucak(0, "Ucak" + bilgisayarUcakSayac, "src/images/Ucak.png",20));
                        }
                        break;
                    case 4:
                        if (oyuncuTipi.equals("Oyuncu")) {
                            oyuncuKfsSayac++;
                            kartlar.add(new Kfs(0, "Kfs" + oyuncuKfsSayac, "src/images/Kfs.png",10));
                        } else {
                            bilgisayarKfsSayac++;
                            kartlar.add(new Kfs(0, "Kfs" + bilgisayarKfsSayac, "src/images/Kfs.png",10));
                        }
                        break;
                    case 5:
                        if (oyuncuTipi.equals("Oyuncu")) {
                            oyuncuSihaSayac++;
                            kartlar.add(new Siha(0, "Siha" + oyuncuSihaSayac, "src/images/Siha.png",15));
                        } else {
                            bilgisayarSihaSayac++;
                            kartlar.add(new Siha(0, "Siha" + bilgisayarSihaSayac, "src/images/Siha.png",15));
                        }
                        break;
                    case 6:
                        if (oyuncuTipi.equals("Oyuncu")) {
                            oyuncuSidaSayac++;
                            kartlar.add(new Sida(0, "Sida" + oyuncuSidaSayac, "src/images/Sida.png",15));
                        } else {
                            bilgisayarSidaSayac++;
                            kartlar.add(new Sida(0, "Sida" + bilgisayarSidaSayac, "src/images/Sida.png",15));
                        }
                        break;
                }
            }
        }



        System.out.println(oyuncuTipi + " için kartlar üretildi!");
        return kartlar;
    }
    public static SavasAraclari kartUret(String oyuncuTipi, int skor) {
        Random rand = new Random();
        SavasAraclari yeniKart = null;
        if(skor<20){
            for (int i = 0; i < 1; i++) {

                int sayi=rand.nextInt(3)+1;


                switch (sayi) {
                    case 1:
                        if (oyuncuTipi.equals("Oyuncu")) {
                            oyuncuObusSayac++;
                            yeniKart= new Obus(0, "Obus" + oyuncuObusSayac, "src/images/Obus.png",20);
                        } else {
                            bilgisayarObusSayac++;
                            yeniKart= new Obus(0, "Obus" + bilgisayarObusSayac, "src/images/Obus.png",20);
                        }
                        break;
                    case 2:
                        if (oyuncuTipi.equals("Oyuncu")) {
                            oyuncuFirkateynSayac++;
                            yeniKart= new Firkateyn(0, "Firkateyn" + oyuncuFirkateynSayac, "src/images/Firkateyn.png",25);
                        } else {
                            bilgisayarFirkateynSayac++;
                            yeniKart= new Firkateyn(0, "Firkateyn" + bilgisayarFirkateynSayac, "src/images/Firkateyn.png",25);
                        }
                        break;
                    case 3:
                        if (oyuncuTipi.equals("Oyuncu")) {
                            oyuncuUcakSayac++;
                            yeniKart= new Ucak(0, "Ucak" + oyuncuUcakSayac, "src/images/Ucak.png",20);
                        } else {
                            bilgisayarUcakSayac++;
                            yeniKart= new Ucak(0, "Ucak" + bilgisayarUcakSayac, "src/images/Ucak.png",20);
                        }
                        break;
                }
            }
        }
        else if(skor>=20){
            for (int i = 0; i < 1; i++) {

                int sayi=rand.nextInt(6)+1;


                switch (sayi) {
                    case 1:
                        if (oyuncuTipi.equals("Oyuncu")) {
                            oyuncuObusSayac++;
                            yeniKart= new Obus(0, "Obus" + oyuncuObusSayac, "src/images/Obus.png",20);
                        } else {
                            bilgisayarObusSayac++;
                            yeniKart= new Obus(0, "Obus" + bilgisayarObusSayac, "src/images/Obus.png",20);
                        }
                        break;
                    case 2:
                        if (oyuncuTipi.equals("Oyuncu")) {
                            oyuncuFirkateynSayac++;
                            yeniKart= new Firkateyn(0, "Firkateyn" + oyuncuFirkateynSayac, "src/images/Firkateyn.png",25);
                        } else {
                            bilgisayarFirkateynSayac++;
                            yeniKart= new Firkateyn(0, "Firkateyn" + bilgisayarFirkateynSayac, "src/images/Firkateyn.png",25);
                        }
                        break;
                    case 3:
                        if (oyuncuTipi.equals("Oyuncu")) {
                            oyuncuUcakSayac++;
                            yeniKart= new Ucak(0, "Ucak" + oyuncuUcakSayac, "src/images/Ucak.png",20);
                        } else {
                            bilgisayarUcakSayac++;
                            yeniKart= new Ucak(0, "Ucak" + bilgisayarUcakSayac, "src/images/Ucak.png",20);
                        }
                        break;
                    case 4:
                        if (oyuncuTipi.equals("Oyuncu")) {
                            oyuncuKfsSayac++;
                            yeniKart= new Kfs(0, "Kfs" + oyuncuKfsSayac, "src/images/Kfs.png",10);
                        } else {
                            bilgisayarKfsSayac++;
                            yeniKart= new Kfs(0, "Kfs" + bilgisayarKfsSayac, "src/images/Kfs.png",10);
                        }
                        break;
                    case 5:
                        if (oyuncuTipi.equals("Oyuncu")) {
                            oyuncuSihaSayac++;
                            yeniKart= new Siha(0, "Siha" + oyuncuSihaSayac, "src/images/Siha.png",15);
                        } else {
                            bilgisayarSihaSayac++;
                            yeniKart= new Siha(0, "Siha" + bilgisayarSihaSayac, "src/images/Siha.png",15);                        }
                        break;
                    case 6:
                        if (oyuncuTipi.equals("Oyuncu")) {
                            oyuncuSidaSayac++;
                            yeniKart= new Sida(0, "Sida" + oyuncuSidaSayac, "src/images/Sida.png",15);
                        } else {
                            bilgisayarSidaSayac++;
                            yeniKart= new Sida(0, "Sida" + bilgisayarSidaSayac, "src/images/Sida.png",15);
                        }
                        break;
                }
            }
        }


        System.out.println(oyuncuTipi + " için kartlar üretildi!");

        return yeniKart;
    }
}

