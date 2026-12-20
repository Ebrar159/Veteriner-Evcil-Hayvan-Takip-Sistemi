package pattern;

public class StandartBakimStratejisi implements BakimStratejisi {
    @Override
    public String ad() { return "Standart Bakım"; }

    @Override
    public double hesapla(double tabanUcret) { return tabanUcret; }
}