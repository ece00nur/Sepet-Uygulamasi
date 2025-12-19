package tr.edu.istiklal;

public class Ekmek extends Urun{
    public String ekmekTuru;
    public double gramaj;

    public Ekmek(String urunAdi,double fiyatOzelligi,String ekmekTuru,double gramaj){
        super(urunAdi,fiyatOzelligi);
        this.ekmekTuru = ekmekTuru;
        this.gramaj = gramaj;
    }

    @Override
    public double kdvUygula(){
        return this.fiyatOzelligi ;
    }

}