package test;
import tr.edu.istiklal.Sepet;
import tr.edu.istiklal.CepTelefonu;
import tr.edu.istiklal.Ekmek;
import tr.edu.istiklal.Tekstil;

public class testSepet {
    public static void main(String[] args){

    Tekstil pantolon = new Tekstil("Pantolon", 850 , "Keten","M","Koton");
    Ekmek kepekEkmegi = new Ekmek("kepekEkmegi",45,"kepekli",350);
    CepTelefonu telefon = new CepTelefonu ("Galaxy Z Fold7",117499,"Samsung","512GB");

    Sepet sepet = new Sepet();
    sepet.urunEkle(pantolon);
    sepet.urunEkle(kepekEkmegi);
    sepet.urunEkle(telefon);


    double toplamKdv = sepet.toplamKdvHesaplama();
    System.out.println("Sepete eklenen urunlerin toplam KDV'si: " + toplamKdv + "TL");

    }

}
