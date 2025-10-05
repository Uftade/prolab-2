public abstract class KaraAraclari extends SavasAraclari {
    public abstract String getAltsinif();
    public abstract int getDenizVurusAvantaji();
    public abstract int getDayaniklilik();
    public abstract int getVurus();
    @Override
    public String getSinif() {
        return "Kara";
    }

    public KaraAraclari(int seviyepuani, String isim, String fotoyolu) {
        super(seviyepuani, isim, fotoyolu);
    }

    @Override
    public int KartPuaniGoster() {
        return getSeviyepuani();
    }
    @Override
    public abstract void durumGuncelle(int hasar);
}
