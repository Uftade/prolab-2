public class Firkateyn extends DenizAraclari {
    private int dayaniklilik = 25;
    private final int vurus = 10;
    private final int havaVurusAvantaji = 5;

    public Firkateyn(int seviyepuani, String isim, String fotoyolu, int dayaniklilik) {
        super(seviyepuani, isim, fotoyolu);
        this.dayaniklilik = dayaniklilik;
    }

    @Override
    public String getAltsinif() {
        return "Firkateyn";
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

    public int getHavaVurusAvantaji() {
        return havaVurusAvantaji;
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
