public class Siha extends HavaAraclari {
    private int dayaniklilik = 15;
    private final int vurus = 10;
    private final int karaVurusAvantaji = 10;
    private final int denizVurusAvantaji = 10;

    public Siha(int seviyepuani, String isim, String fotoyolu, int dayaniklilik) {
        super(seviyepuani, isim, fotoyolu);
        this.dayaniklilik = dayaniklilik;
    }

    @Override
    public String getAltsinif() {
        return "Siha";
    }

    @Override
    public int getDayaniklilik() {
        return dayaniklilik;
    }

    @Override
    public int getVurus() {
        return vurus;
    }

    public int getKaraVurusAvantaji() {
        return karaVurusAvantaji;
    }

    public int getDenizVurusAvantaji() {
        return denizVurusAvantaji;
    }
    @Override
    public int KartPuaniGoster() {
        return getSeviyepuani();
    }
    @Override
    public void setDayaniklilik(int dayaniklilik) {
        this.dayaniklilik = dayaniklilik;
    }
    @Override
    public void durumGuncelle(int hasar) {
        dayaniklilik -= hasar;
        if (dayaniklilik < 0) {
            dayaniklilik = 0;
        }
    }
}
