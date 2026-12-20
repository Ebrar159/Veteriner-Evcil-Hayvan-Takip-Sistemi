package pattern;

public class AsiPaketiStratejisi implements BakimStratejisi {
    @Override
    public String ad() { return "Aşı Paketi (%15 İndirim)"; }

    @Override
    public double hesapla(double tabanUcret) { return tabanUcret * 0.85; }
}