public class Obus extends KaraAraclari {
    private int dayaniklilik=20;
    private final int vurus=10;
    private final int denizVurusAvantaji=5;

    public Obus(int seviyepuani, String isim, String fotoyolu, int dayaniklilik ) {
        super(seviyepuani, isim, fotoyolu);
        this.dayaniklilik = dayaniklilik;
    }

    @Override
    public String getAltsinif() {
        return "Obus";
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
    public void setDayaniklilik(int dayaniklilik) {
        this.dayaniklilik = dayaniklilik;
    }

    public int getDenizVurusAvantaji() {
        return denizVurusAvantaji;
    }
    @Override
    public int KartPuaniGoster() {
        return getSeviyepuani();
    }

    @Override
    public void durumGuncelle(int hasar) {
        this.dayaniklilik -= hasar;
        if (this.dayaniklilik < 0) this.dayaniklilik = 0;
    }
}
