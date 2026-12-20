package model;

public class Kopek extends Hayvan {
    public Kopek(String id, String ad, String sahip, String cins, int yas,
                 String yapilanIslem, String asiAdi, String asiTarihi) {
        super(id, ad, sahip, cins, yas, yapilanIslem, asiAdi, asiTarihi);
    }

    @Override
    public String getKategori() { return "Kopek"; }
}