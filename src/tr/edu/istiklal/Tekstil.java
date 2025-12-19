package tr.edu.istiklal;

public class Tekstil extends Urun{
    public String kumasTuru;
    public String beden;
    public String ureticiFirma;

    public Tekstil(String urunAdi,double fiyatOzelligi ,String kumasTuru,String beden,String ureticiFirma){
        super(urunAdi,fiyatOzelligi);
        this.kumasTuru = kumasTuru;
        this.beden = beden;
        this.ureticiFirma = ureticiFirma;
    }

    @Override
    public double kdvUygula(){
        return this.fiyatOzelligi * 0.1;
    }
}