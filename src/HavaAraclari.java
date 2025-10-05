public abstract class HavaAraclari extends SavasAraclari {
    public abstract String getAltsinif();
    public abstract int getKaraVurusAvantaji();
    public abstract int getDayaniklilik();
    public abstract int getVurus();
    @Override
    public String getSinif() {
        return "Hava";}

    public HavaAraclari(int seviyepuani, String isim, String fotoyolu) {
        super(seviyepuani, isim, fotoyolu);
    }

    @Override
    public int KartPuaniGoster() {
        return getSeviyepuani();
    }
    @Override
    public abstract void durumGuncelle(int hasar) ;
}
