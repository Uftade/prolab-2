public class Sida extends DenizAraclari {
    private int dayaniklilik = 15;
    private final int vurus = 10;
    private final int karaVurusAvantaji = 10;
    private final int havaVurusAvantaji = 10;

    public Sida(int seviyepuani, String isim, String fotoyolu, int dayaniklilik) {
        super(seviyepuani, isim, fotoyolu);
        this.dayaniklilik = dayaniklilik;
    }

    @Override
    public String getAltsinif() {
        return "Sida";
    }
    @Override
    public void setDayaniklilik(int dayaniklilik) {
        this.dayaniklilik = dayaniklilik;
    }
    @Override
    public int getDayaniklilik() {
        return dayaniklilik;
    }

    @Override
    public int getVurus() {
        return vurus;
    }
    @Override
    public int KartPuaniGoster() {
        return getSeviyepuani();
    }

    public int getKaraVurusAvantaji() {
        return karaVurusAvantaji;
    }

    public int getHavaVurusAvantaji() {
        return havaVurusAvantaji;
    }

    @Override
    public void durumGuncelle(int hasar) {
        dayaniklilik -= hasar;
        if (dayaniklilik < 0) {
            dayaniklilik = 0;
        }
    }
}
