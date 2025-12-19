package tr.edu.istiklal;


public class Urun {
    public String urunAdi;
    public double fiyatOzelligi;

    public Urun(String urunAdi, double fiyatOzelligi){
        this.urunAdi = urunAdi;
        this.fiyatOzelligi = fiyatOzelligi;
    }

    public double kdvUygula( ){
        return fiyatOzelligi * 0.2;
    }
}





