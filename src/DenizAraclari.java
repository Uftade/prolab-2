public abstract class DenizAraclari extends SavasAraclari {
    public abstract String getAltsinif();
    public abstract int getHavaVurusAvantaji();
    public abstract int getDayaniklilik();
    public abstract int getVurus();

    @Override
    public String getSinif() {
        return "Deniz";
    }

    public DenizAraclari(int seviyepuani, String isim, String fotoyolu) {
        super(seviyepuani, isim, fotoyolu);
    }

    @Override
    public int KartPuaniGoster() {
        return getSeviyepuani();
    }
    @Override
    public abstract void durumGuncelle(int hasar);
}