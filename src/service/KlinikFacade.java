package service;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
import model.*;
import pattern.*;

public class KlinikFacade {
    private final File dir = new File("data");
    private final File usersFile = new File(dir, "users.txt");
    private final File petsFile = new File(dir, "pets.txt");
    private final List<Kullanici> kullanicilar = new ArrayList<>();
    private final List<Hayvan> hayvanlar = new ArrayList<>();

    public KlinikFacade() { yukle(); }

    public List<Kullanici> getSonKullanicilar() {
        List<Kullanici> ters = new ArrayList<>(kullanicilar);
        Collections.reverse(ters);
        return ters;
    }

    public boolean kayitOl(String ad, String sifre) {
        Kullanici k = new Kullanici(ad, sifre);
        if (kullanicilar.contains(k)) return false;
        kullanicilar.add(k);
        yaz(usersFile, kullanicilar.stream().map(u -> u.getKullaniciAdi() + "|" + u.getSifre()).toList());
        return true;
    }

    public boolean girisYap(String ad, String sifre) {
        return kullanicilar.stream().anyMatch(u -> u.getKullaniciAdi().equalsIgnoreCase(ad.trim()) && u.getSifre().equals(sifre));
    }

    public List<Hayvan> getHayvanlar() { return new ArrayList<>(hayvanlar); }

    public void hayvanEkle(String kat, String ad, String sahip, String cins, int yas, String islem, String asi, String tarih) {
        hayvanlar.add(HayvanFactory.olustur(kat, "H" + System.currentTimeMillis(), ad, sahip, cins, yas, islem, asi, tarih));
        kaydetHayvan();
    }

    public void hayvanGuncelle(int i, String kat, String ad, String sahip, String cins, int yas, String islem, String asi, String tarih) {
        hayvanlar.set(i, HayvanFactory.olustur(kat, hayvanlar.get(i).getId(), ad, sahip, cins, yas, islem, asi, tarih));
        kaydetHayvan();
    }

    public void hayvanSil(int i) {
        hayvanlar.remove(i);
        kaydetHayvan();
    }

    private void kaydetHayvan() {
        yaz(petsFile, hayvanlar.stream().map(h -> String.join("|",
                temiz(h.getId()), temiz(h.getKategori()), temiz(h.getAd()), temiz(h.getSahip()),
                temiz(h.getCins()), String.valueOf(h.getYas()), temiz(h.getYapilanIslem()),
                temiz(h.getAsiAdi()), temiz(h.getAsiTarihi()))).toList());
    }

    private void yukle() {
        if (!dir.exists()) dir.mkdirs();

        for (String line : oku(usersFile)) {
            String[] p = line.split("\\|", -1);
            if (p.length == 2) kullanicilar.add(new Kullanici(p[0], p[1]));
        }
        if (kullanicilar.isEmpty()) {
            kullanicilar.add(new Kullanici("ebrar", "1234"));
            yaz(usersFile, List.of("ebrar|1234"));
        }

        for (String line : oku(petsFile)) {
            String[] p = line.split("\\|", -1);
            if (p.length == 9) {
                hayvanlar.add(HayvanFactory.olustur(
                        p[1], p[0], p[2], p[3], p[4],
                        Integer.parseInt(p[5]), p[6], p[7], p[8]
                ));
            }
        }
        if (hayvanlar.isEmpty()) {
            hayvanlar.add(HayvanFactory.olustur("Kedi", "H1", "Mochi", "Ayşe", "Tekir", 2, "Aşı", "Karma", "2026-10-12"));
            hayvanlar.add(HayvanFactory.olustur("Kopek", "H2", "Tarçın", "Mehmet", "Golden", 4, "Diş Temizliği", "Yok", "2026-11-03"));
            hayvanlar.add(HayvanFactory.olustur("Kus", "H3", "Limon", "Zeynep", "Muhabbet", 1, "Gaga Temizliği", "Yok", "2026-09-20"));
            kaydetHayvan();
        }
    }

    private String temiz(String s) { return s == null ? "" : s.replace("|", "/"); }

    private List<String> oku(File f) {
        List<String> out = new ArrayList<>();
        if (!f.exists()) return out;
        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(f), StandardCharsets.UTF_8))) {
            for (String l; (l = br.readLine()) != null; ) out.add(l);
        } catch (Exception ignored) {}
        return out;
    }

    private void yaz(File f, List<String> lines) {
        try (PrintWriter pw = new PrintWriter(new OutputStreamWriter(new FileOutputStream(f), StandardCharsets.UTF_8))) {
            lines.forEach(pw::println);
        } catch (Exception ignored) {}
    }
}