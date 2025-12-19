package tr.edu.istiklal;

public class CepTelefonu extends Urun {
    public String markaAdi;
    public String telefonOzelligi;

    public CepTelefonu(String urunAdi, double fiyatOzelligi, String markaAdi, String telefonOzelligi) {
        super(urunAdi, fiyatOzelligi);
        this.markaAdi = markaAdi;
        this.telefonOzelligi = telefonOzelligi;
    }

    @Override
    public double kdvUygula() {
        return this.fiyatOzelligi * 1.8;
    }
}
