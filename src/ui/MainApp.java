package ui;

import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.*;
import service.KlinikFacade;

public class MainApp {
    private static final Color BG = new Color(0xFA, 0xF5, 0xF8);
    private static final Color CARD = new Color(0xFF, 0xFF, 0xFF);
    private static final Color MINT = new Color(0xD8, 0xF3, 0xDC);
    private static final Color LAV = new Color(0xE6, 0xE0, 0xF8);
    private static final Color PEACH = new Color(0xFF, 0xE5, 0xD9);
    private static final Color TEXT = new Color(0x3D, 0x35, 0x4B);

    private final KlinikFacade facade = new KlinikFacade();
    private final JFrame frame = new JFrame("Patili Klinik Takip");

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainApp().girisEkrani());
    }

    private void girisEkrani() {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(440, 380);
        frame.setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout(12, 12));
        root.setBackground(BG);
        root.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));

        JLabel baslik = new JLabel("Patili Klinik • Giriş / Kayıt", SwingConstants.CENTER);
        baslik.setFont(new Font("SansSerif", Font.BOLD, 18));
        baslik.setForeground(TEXT);
        root.add(baslik, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(3, 2, 8, 8));
        form.setBackground(CARD);
        form.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        JTextField txtAd = new JTextField("ebrar");
        JPasswordField txtSifre = new JPasswordField("1234");
        JButton btnGiris = buton("Giriş Yap", MINT);
        JButton btnKayit = buton("Kayıt Ol", LAV);

        form.add(new JLabel("Kullanıcı Adı:"));
        form.add(txtAd);
        form.add(new JLabel("Şifre:"));
        form.add(txtSifre);
        form.add(btnGiris);
        form.add(btnKayit);
        root.add(form, BorderLayout.CENTER);

        DefaultListModel<Kullanici> listModel = new DefaultListModel<>();
        facade.getSonKullanicilar().forEach(listModel::addElement);
        JList<Kullanici> sonListe = new JList<>(listModel);
        sonListe.setBackground(PEACH);
        sonListe.addListSelectionListener(e -> {
            Kullanici secili = sonListe.getSelectedValue();
            if (secili != null) txtAd.setText(secili.getKullaniciAdi());
        });

        JPanel alt = new JPanel(new BorderLayout(4, 4));
        alt.setBackground(BG);
        alt.add(new JLabel("Son Kayıt Olan Kullanıcılar (tıkla ve seç):"), BorderLayout.NORTH);
        alt.add(new JScrollPane(sonListe), BorderLayout.CENTER);
        alt.setPreferredSize(new Dimension(0, 115));
        root.add(alt, BorderLayout.SOUTH);

        btnGiris.addActionListener(e -> {
            if (facade.girisYap(txtAd.getText(), new String(txtSifre.getPassword()))) {
                anaEkran(txtAd.getText().trim());
            } else {
                uyari("Kullanıcı adı veya şifre hatalı.");
            }
        });

        btnKayit.addActionListener(e -> {
            try {
                if (facade.kayitOl(txtAd.getText(), new String(txtSifre.getPassword()))) {
                    listModel.clear();
                    facade.getSonKullanicilar().forEach(listModel::addElement);
                    uyari("Kayıt tamamlandı!");
                } else {
                    uyari("Bu kullanıcı adı zaten kayıtlı.");
                }
            } catch (IllegalArgumentException ex) {
                uyari(ex.getMessage());
            }
        });

        frame.setContentPane(root);
        frame.setVisible(true);
    }

private void anaEkran(String aktifKullanici) {
        frame.setSize(1040, 580);
        frame.setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBackground(BG);
        root.setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));

        JPanel ustPanel = new JPanel(new BorderLayout(10, 0));
        ustPanel.setBackground(BG);

        JLabel ust = new JLabel("Hoş geldin, " + aktifKullanici + "  |  Türler: Kedi, Kopek, Kus, Tavsan");
        ust.setFont(new Font("SansSerif", Font.BOLD, 15));
        ust.setForeground(TEXT);
        ustPanel.add(ust, BorderLayout.WEST);

        JPanel aramaPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        aramaPanel.setBackground(BG);
        JTextField txtAra = new JTextField(20);
        JButton btnTemizle = buton("Temizle", PEACH);
        aramaPanel.add(new JLabel("Ara (Ad / Sahip):"));
        aramaPanel.add(txtAra);
        aramaPanel.add(btnTemizle);
        ustPanel.add(aramaPanel, BorderLayout.EAST);

        root.add(ustPanel, BorderLayout.NORTH);

        String[] kolonlar = {"Ad", "Sahip", "Tür", "Cins", "Yaş", "Yapılan İşlem", "Yapılan Aşı", "İşlem Tarihi"};
        DefaultTableModel model = new DefaultTableModel(kolonlar, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        JTable tablo = new JTable(model);
        tablo.setRowHeight(24);
        tablo.setBackground(CARD);
        root.add(new JScrollPane(tablo), BorderLayout.CENTER);

        JPanel form = new JPanel(new GridLayout(2, 8, 6, 6));
        form.setBackground(LAV);
        form.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTextField txtAd = new JTextField();
        JTextField txtSahip = new JTextField();
        JComboBox<String> cmbTur = new JComboBox<>(new String[]{"Kedi", "Kopek", "Kus", "Tavsan"});
        JTextField txtCins = new JTextField();
        JTextField txtYas = new JTextField();
        JTextField txtIslem = new JTextField();
        JTextField txtAsi = new JTextField();
        JTextField txtTarih = new JTextField("2026-12-20");

        for (String l : kolonlar) form.add(new JLabel(l));
        form.add(txtAd);
        form.add(txtSahip);
        form.add(cmbTur);
        form.add(txtCins);
        form.add(txtYas);
        form.add(txtIslem);
        form.add(txtAsi);
        form.add(txtTarih);

        JButton btnEkle = buton("Ekle", MINT);
        JButton btnGuncelle = buton("Güncelle", LAV);
        JButton btnSil = buton("Sil", PEACH);

        JPanel butonlar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 4));
        butonlar.setBackground(BG);
        butonlar.add(btnEkle);
        butonlar.add(btnGuncelle);
        butonlar.add(btnSil);

        JPanel alt = new JPanel(new BorderLayout(6, 6));
        alt.setBackground(BG);
        alt.add(form, BorderLayout.CENTER);
        alt.add(butonlar, BorderLayout.SOUTH);
        root.add(alt, BorderLayout.SOUTH);

        final List<Hayvan>[] gorunenListe = new List[]{facade.getHayvanlar()};

        Runnable yenile = () -> {
            String q = txtAra.getText().trim().toLowerCase();
            model.setRowCount(0);
            gorunenListe[0] = facade.getHayvanlar().stream()
                    .filter(h -> q.isEmpty()
                            || h.getAd().toLowerCase().contains(q)
                            || h.getSahip().toLowerCase().contains(q))
                    .toList();

            for (Hayvan h : gorunenListe[0]) {
                model.addRow(new Object[]{
                        h.getAd(), h.getSahip(), h.getKategori(), h.getCins(),
                        h.getYas(), h.getYapilanIslem(), h.getAsiAdi(), h.getAsiTarihi()
                });
            }
        };
        yenile.run();

        txtAra.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { yenile.run(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { yenile.run(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { yenile.run(); }
        });

        btnTemizle.addActionListener(e -> {
            txtAra.setText("");
            yenile.run();
        });

        tablo.getSelectionModel().addListSelectionListener(e -> {
            int r = tablo.getSelectedRow();
            if (r >= 0 && r < gorunenListe[0].size()) {
                Hayvan h = gorunenListe[0].get(r);
                txtAd.setText(h.getAd());
                txtSahip.setText(h.getSahip());
                cmbTur.setSelectedItem(h.getKategori());
                txtCins.setText(h.getCins());
                txtYas.setText(String.valueOf(h.getYas()));
                txtIslem.setText(h.getYapilanIslem());
                txtAsi.setText(h.getAsiAdi());
                txtTarih.setText(h.getAsiTarihi());
            }
        });

        btnEkle.addActionListener(e -> {
            try {
                int yas = Integer.parseInt(txtYas.getText().trim());
                facade.hayvanEkle(
                        cmbTur.getSelectedItem().toString(),
                        txtAd.getText().trim(),
                        txtSahip.getText().trim(),
                        txtCins.getText().trim(),
                        yas,
                        txtIslem.getText().trim(),
                        txtAsi.getText().trim(),
                        txtTarih.getText().trim()
                );
                yenile.run();
            } catch (Exception ex) {
                uyari("Yaş tam sayı ve 0 veya üzeri olmalı.");
            }
        });

        btnGuncelle.addActionListener(e -> {
            int r = tablo.getSelectedRow();
            if (r < 0 || r >= gorunenListe[0].size()) { uyari("Önce tablodan bir satır seç."); return; }
            int gercekIndex = facade.getHayvanlar().indexOf(gorunenListe[0].get(r));
            if (gercekIndex < 0) return;
            try {
                int yas = Integer.parseInt(txtYas.getText().trim());
                facade.hayvanGuncelle(
                        gercekIndex,
                        cmbTur.getSelectedItem().toString(),
                        txtAd.getText().trim(),
                        txtSahip.getText().trim(),
                        txtCins.getText().trim(),
                        yas,
                        txtIslem.getText().trim(),
                        txtAsi.getText().trim(),
                        txtTarih.getText().trim()
                );
                yenile.run();
            } catch (Exception ex) {
                uyari("Yaş tam sayı ve 0 veya üzeri olmalı.");
            }
        });

        btnSil.addActionListener(e -> {
            int r = tablo.getSelectedRow();
            if (r < 0 || r >= gorunenListe[0].size()) { uyari("Önce tablodan bir satır seç."); return; }
            int gercekIndex = facade.getHayvanlar().indexOf(gorunenListe[0].get(r));
            if (gercekIndex < 0) return;
            facade.hayvanSil(gercekIndex);
            yenile.run();
        });

        frame.setContentPane(root);
        frame.revalidate();
    }
    private JButton buton(String yazi, Color renk) {
        JButton b = new JButton(yazi);
        b.setBackground(renk);
        b.setForeground(TEXT);
        b.setFocusPainted(false);
        return b;
    }

    private void uyari(String mesaj) {
        JOptionPane.showMessageDialog(frame, mesaj);
    }
}