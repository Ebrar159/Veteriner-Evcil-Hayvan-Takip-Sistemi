package model;

public class Kus extends Hayvan {
    public Kus(String id, String ad, String sahip, String cins, int yas,
               String yapilanIslem, String asiAdi, String asiTarihi) {
        super(id, ad, sahip, cins, yas, yapilanIslem, asiAdi, asiTarihi);
    }

    @Override
    public String getKategori() { return "Kus"; }
}