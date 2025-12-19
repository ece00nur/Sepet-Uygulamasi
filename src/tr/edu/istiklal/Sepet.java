package tr.edu.istiklal;
import java.util.ArrayList;
import java.util.List;

public class Sepet{
    private List<Urun> urunler = new ArrayList<>();

    public void urunEkle(Urun urun){
        urunler.add(urun);
    }

    public double toplamKdvHesaplama(){
        double toplamKdv = 0;
        for(Urun urun : urunler){
            toplamKdv += urun.kdvUygula();
        }
        return toplamKdv;
    }

}