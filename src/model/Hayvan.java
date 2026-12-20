package model;

import java.util.Objects;

public abstract class Hayvan {
    private final String id;
    private String ad;
    private String sahip;
    private String cins;
    private int yas;
    private String yapilanIslem;
    private String asiAdi;
    private String asiTarihi;

    public Hayvan(String id, String ad, String sahip, String cins, int yas,
                  String yapilanIslem, String asiAdi, String asiTarihi) {
        if (yas < 0) {
            throw new IllegalArgumentException("Yaş negatif olamaz.");
        }
        this.id = id;
        this.ad = ad;
        this.sahip = sahip;
        this.cins = cins;
        this.yas = yas;
        this.yapilanIslem = yapilanIslem;
        this.asiAdi = asiAdi;
        this.asiTarihi = asiTarihi;
    }

    public abstract String getKategori();

    public String getId() { return id; }
    public String getAd() { return ad; }
    public String getSahip() { return sahip; }
    public String getCins() { return cins; }
    public int getYas() { return yas; }
    public String getYapilanIslem() { return yapilanIslem; }
    public String getAsiAdi() { return asiAdi; }
    public String getAsiTarihi() { return asiTarihi; }

    public void setAd(String ad) { this.ad = ad; }
    public void setSahip(String sahip) { this.sahip = sahip; }
    public void setCins(String cins) { this.cins = cins; }
    public void setYas(int yas) {
        if (yas < 0) throw new IllegalArgumentException("Yaş negatif olamaz.");
        this.yas = yas;
    }
    public void setYapilanIslem(String yapilanIslem) { this.yapilanIslem = yapilanIslem; }
    public void setAsiAdi(String asiAdi) { this.asiAdi = asiAdi; }
    public void setAsiTarihi(String asiTarihi) { this.asiTarihi = asiTarihi; }

    @Override
    public String toString() { return getKategori() + " - " + ad + " (" + yas + " yaş)"; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Hayvan other)) return false;
        return Objects.equals(id, other.id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }
}