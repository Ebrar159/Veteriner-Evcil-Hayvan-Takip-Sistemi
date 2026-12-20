package pattern;

import model.*;

public class HayvanFactory {
    public static Hayvan olustur(String kategori, String id, String ad, String sahip, String cins,
                                  int yas, String yapilanIslem, String asiAdi, String asiTarihi) {
        return switch (kategori) {
            case "Kedi" -> new Kedi(id, ad, sahip, cins, yas, yapilanIslem, asiAdi, asiTarihi);
            case "Kopek" -> new Kopek(id, ad, sahip, cins, yas, yapilanIslem, asiAdi, asiTarihi);
            case "Kus" -> new Kus(id, ad, sahip, cins, yas, yapilanIslem, asiAdi, asiTarihi);
            case "Tavsan" -> new Tavsan(id, ad, sahip, cins, yas, yapilanIslem, asiAdi, asiTarihi);
            default -> throw new IllegalArgumentException("Geçersiz kategori: " + kategori);
        };
    }
}