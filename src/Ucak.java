public class Ucak extends HavaAraclari {
    private int dayaniklilik = 20;
    private final int karaVurusAvantaji = 10;


    public Ucak(int seviyepuani, String isim, String fotoyolu, int dayaniklilik) {
        super(seviyepuani, isim, fotoyolu);
        this.dayaniklilik = dayaniklilik;
    }

    @Override
    public String getAltsinif() {
        return "Ucak";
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
        int vurus = 10;
        return vurus;
    }

    @Override
    public int getKaraVurusAvantaji() {
        return karaVurusAvantaji;
    }
    @Override
    public int KartPuaniGoster() {
        return getSeviyepuani();
    }

    @Override
    public void durumGuncelle(int hasar) {
        dayaniklilik -= hasar;

        if (dayaniklilik < 0) {
            dayaniklilik = 0;
        }
    }
}
