package model;

import java.util.Objects;

public class Kullanici {
    private final String kullaniciAdi;
    private String sifre;

    public Kullanici(String kullaniciAdi, String sifre) {
        if (kullaniciAdi == null || kullaniciAdi.isBlank() || sifre == null || sifre.isBlank()) {
            throw new IllegalArgumentException("Kullanıcı adı ve şifre boş olamaz.");
        }
        this.kullaniciAdi = kullaniciAdi.trim();
        this.sifre = sifre;
    }

    public String getKullaniciAdi() { return kullaniciAdi; }
    public String getSifre() { return sifre; }
    public void setSifre(String sifre) { this.sifre = sifre; }

    @Override
    public String toString() { return kullaniciAdi; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Kullanici other)) return false;
        return kullaniciAdi.equalsIgnoreCase(other.kullaniciAdi);
    }

    @Override
    public int hashCode() { return Objects.hash(kullaniciAdi.toLowerCase()); }
}