public abstract class SavasAraclari {
    private int seviyepuani;
    private final String isim;
    public abstract int getDayaniklilik();
    public abstract int getVurus();
    public abstract String getSinif();
    private final String fotoyolu;
    public SavasAraclari(int seviyepuani, String isim,String fotoyolu) {
        this.seviyepuani = seviyepuani;
        this.isim = isim;
        this.fotoyolu=fotoyolu;
    }

    public String getFotoYolu() {
        return fotoyolu;
    }

    public String getIsim() {
        return isim;
    }

    public int getSeviyepuani(){
        return seviyepuani;
    }
    public void setSeviyepuani(int seviyepuani){
        this.seviyepuani=seviyepuani;
    }
    public int KartPuaniGoster(){
        return seviyepuani;
    }
    public abstract void setDayaniklilik(int dayaniklilik);
    public abstract void durumGuncelle(int hasar);

}
