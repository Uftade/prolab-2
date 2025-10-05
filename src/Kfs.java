public class Kfs extends KaraAraclari {
    private int dayaniklilik = 10;
    private final int vurus = 10;
    private final int denizVurusAvantaji = 10;
    private final int havaVurusAvantaji = 20;
    private String Fotoyolu;

    public Kfs(int seviyepuani, String isim, String fotoyolu, int dayaniklilik) {
        super(seviyepuani, isim, fotoyolu);
        this.dayaniklilik = dayaniklilik;

    }

    @Override
    public String getAltsinif() {
        return "Kfs";
    }

    @Override
    public int getDayaniklilik() {
        return dayaniklilik;
    }
    @Override
    public void setDayaniklilik(int dayaniklilik) {
        this.dayaniklilik = dayaniklilik;
    }
    @Override
    public int getVurus() {
        return vurus;
    }

    public int getDenizVurusAvantaji() {
        return denizVurusAvantaji;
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
