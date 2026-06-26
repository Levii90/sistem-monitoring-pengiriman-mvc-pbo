package View;

import Controller.KurirController;
import Controller.PengirimanController;
import Controller.PembayaranController;
import Controller.TrackingController;
import Model.Barang;
import Model.Kurir;
import Model.Pembayaran;
import Model.Pengiriman;
import Model.PengirimanExpress;
import Model.PengirimanReguler;
import Model.TrackingPengiriman;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MainForm extends JFrame {
    private final KurirController kurirController = new KurirController();
    private final PengirimanController pengirimanController = new PengirimanController();
    private final TrackingController trackingController = new TrackingController();
    private final PembayaranController pembayaranController = new PembayaranController();

    private int selectedKurirId = 0;
    private int selectedPengirimanId = 0;
    private int selectedTrackingId = 0;
    private int selectedPembayaranId = 0;

    // Komponen tab Kurir
    private JTextField txtNamaKurir;
    private JTextField txtNoHpKurir;
    private JTextField txtWilayahKurir;
    private JComboBox<String> cmbStatusKurir;
    private JTextField txtCariKurir;
    private JTable tblKurir;
    private DefaultTableModel modelKurir;

    // Komponen tab Pengiriman
    private JTextField txtNoResi;
    private JTextField txtNamaPengirim;
    private JTextField txtNamaPenerima;
    private JTextField txtAlamatTujuan;
    private JTextField txtNamaBarang;
    private JTextField txtBeratKg;
    private JTextField txtJarakKm;
    private JTextField txtTanggalKirim;
    private JComboBox<String> cmbJenisPengiriman;
    private JTextField txtEstimasiHari;
    private JComboBox<String> cmbStatusPengiriman;
    private JComboBox<Kurir> cmbKurirPengiriman;
    private JTextField txtCariPengiriman;
    private JTable tblPengiriman;
    private DefaultTableModel modelPengiriman;

    // Komponen tab Tracking
    private JComboBox<Pengiriman> cmbPengirimanTracking;
    private JTextField txtTanggalUpdate;
    private JTextField txtLokasiTracking;
    private JComboBox<String> cmbStatusTracking;
    private JTextArea txtKeteranganTracking;
    private JTextField txtCariTracking;
    private JTable tblTracking;
    private DefaultTableModel modelTracking;

    // Komponen tab Pembayaran
    private JComboBox<Pengiriman> cmbPengirimanPembayaran;
    private JTextField txtTanggalPembayaran;
    private JComboBox<String> cmbMetodePembayaran;
    private JTextField txtTotalBayar;
    private JComboBox<String> cmbStatusPembayaran;
    private JTextArea txtKeteranganPembayaran;
    private JTextField txtCariPembayaran;
    private JTable tblPembayaran;
    private DefaultTableModel modelPembayaran;

    public MainForm() {
        initComponents();
        loadAllData();
    }

    private void initComponents() {
        setTitle("Sistem Monitoring Pengiriman Barang MVC");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 720);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel title = new JLabel("Sistem Monitoring Pengiriman Barang", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.PLAIN, 36));
        title.setBorder(BorderFactory.createEmptyBorder(20, 10, 15, 10));
        add(title, BorderLayout.NORTH);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Pengiriman", createPengirimanPanel());
        tabbedPane.addTab("Kurir", createKurirPanel());
        tabbedPane.addTab("Tracking", createTrackingPanel());
        tabbedPane.addTab("Pembayaran", createPembayaranPanel());
        add(tabbedPane, BorderLayout.CENTER);
    }

    private JPanel createKurirPanel() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = baseGbc();

        txtNamaKurir = new JTextField();
        txtNoHpKurir = new JTextField();
        txtWilayahKurir = new JTextField();
        cmbStatusKurir = new JComboBox<>(new String[]{"Aktif", "Sedang Mengantar", "Tidak Aktif"});
        txtCariKurir = new JTextField();

        addRow(formPanel, gbc, 0, "Nama Kurir:", txtNamaKurir);
        addRow(formPanel, gbc, 1, "No HP:", txtNoHpKurir);
        addRow(formPanel, gbc, 2, "Wilayah:", txtWilayahKurir);
        addRow(formPanel, gbc, 3, "Status:", cmbStatusKurir);
        addRow(formPanel, gbc, 4, "Cari:", txtCariKurir);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnTambah = new JButton("Tambah");
        JButton btnUbah = new JButton("Ubah");
        JButton btnHapus = new JButton("Hapus");
        JButton btnReset = new JButton("Reset");
        JButton btnRefresh = new JButton("Refresh");
        JButton btnCari = new JButton("Cari");
        buttonPanel.add(btnTambah);
        buttonPanel.add(btnUbah);
        buttonPanel.add(btnHapus);
        buttonPanel.add(btnReset);
        buttonPanel.add(btnRefresh);
        buttonPanel.add(btnCari);

        JPanel top = new JPanel(new BorderLayout());
        top.add(formPanel, BorderLayout.CENTER);
        top.add(buttonPanel, BorderLayout.SOUTH);
        panel.add(top, BorderLayout.NORTH);

        modelKurir = new DefaultTableModel(new String[]{"ID", "Nama Kurir", "No HP", "Wilayah", "Status"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblKurir = new JTable(modelKurir);
        panel.add(new JScrollPane(tblKurir), BorderLayout.CENTER);

        btnTambah.addActionListener(e -> tambahKurir());
        btnUbah.addActionListener(e -> ubahKurir());
        btnHapus.addActionListener(e -> hapusKurir());
        btnReset.addActionListener(e -> resetKurir());
        btnRefresh.addActionListener(e -> loadKurirData());
        btnCari.addActionListener(e -> loadKurirTable(kurirController.search(txtCariKurir.getText())));
        tblKurir.getSelectionModel().addListSelectionListener(e -> pilihKurir());

        return panel;
    }

    private JPanel createPengirimanPanel() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = baseGbc();

        txtNoResi = new JTextField();
        txtNamaPengirim = new JTextField();
        txtNamaPenerima = new JTextField();
        txtAlamatTujuan = new JTextField();
        txtNamaBarang = new JTextField();
        txtBeratKg = new JTextField();
        txtJarakKm = new JTextField();
        txtTanggalKirim = new JTextField("2026-06-26");
        cmbJenisPengiriman = new JComboBox<>(new String[]{"Reguler", "Express"});
        txtEstimasiHari = new JTextField();
        cmbStatusPengiriman = new JComboBox<>(new String[]{"Diproses", "Diambil Kurir", "Dalam Perjalanan", "Transit", "Diterima", "Gagal Dikirim"});
        cmbKurirPengiriman = new JComboBox<>();
        txtCariPengiriman = new JTextField();
        txtEstimasiHari.setEditable(false);

        addRow(formPanel, gbc, 0, "No Resi:", txtNoResi);
        addRow(formPanel, gbc, 1, "Pengirim:", txtNamaPengirim);
        addRow(formPanel, gbc, 2, "Penerima:", txtNamaPenerima);
        addRow(formPanel, gbc, 3, "Alamat Tujuan:", txtAlamatTujuan);
        addRow(formPanel, gbc, 4, "Nama Barang:", txtNamaBarang);
        addRow(formPanel, gbc, 5, "Berat Kg:", txtBeratKg);
        addRow(formPanel, gbc, 6, "Jarak Km:", txtJarakKm);
        addRow(formPanel, gbc, 7, "Tanggal Kirim:", txtTanggalKirim);
        addRow(formPanel, gbc, 8, "Jenis:", cmbJenisPengiriman);
        addRow(formPanel, gbc, 9, "Estimasi Hari:", txtEstimasiHari);
        addRow(formPanel, gbc, 10, "Status:", cmbStatusPengiriman);
        addRow(formPanel, gbc, 11, "Kurir:", cmbKurirPengiriman);
        addRow(formPanel, gbc, 12, "Cari:", txtCariPengiriman);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnHitung = new JButton("Hitung Estimasi");
        JButton btnTambah = new JButton("Tambah");
        JButton btnUbah = new JButton("Ubah");
        JButton btnHapus = new JButton("Hapus");
        JButton btnReset = new JButton("Reset");
        JButton btnRefresh = new JButton("Refresh");
        JButton btnCari = new JButton("Cari");
        buttonPanel.add(btnHitung);
        buttonPanel.add(btnTambah);
        buttonPanel.add(btnUbah);
        buttonPanel.add(btnHapus);
        buttonPanel.add(btnReset);
        buttonPanel.add(btnRefresh);
        buttonPanel.add(btnCari);

        JPanel top = new JPanel(new BorderLayout());
        top.add(formPanel, BorderLayout.CENTER);
        top.add(buttonPanel, BorderLayout.SOUTH);
        panel.add(top, BorderLayout.NORTH);

        modelPengiriman = new DefaultTableModel(new String[]{"ID", "No Resi", "Pengirim", "Penerima", "Barang", "Berat", "Jarak", "Tanggal", "Jenis", "Estimasi", "Status", "Kurir"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblPengiriman = new JTable(modelPengiriman);
        panel.add(new JScrollPane(tblPengiriman), BorderLayout.CENTER);

        btnHitung.addActionListener(e -> hitungEstimasiPengiriman());
        btnTambah.addActionListener(e -> tambahPengiriman());
        btnUbah.addActionListener(e -> ubahPengiriman());
        btnHapus.addActionListener(e -> hapusPengiriman());
        btnReset.addActionListener(e -> resetPengiriman());
        btnRefresh.addActionListener(e -> loadPengirimanData());
        btnCari.addActionListener(e -> loadPengirimanTable(pengirimanController.search(txtCariPengiriman.getText())));
        tblPengiriman.getSelectionModel().addListSelectionListener(e -> pilihPengiriman());

        return panel;
    }

    private JPanel createTrackingPanel() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = baseGbc();

        cmbPengirimanTracking = new JComboBox<>();
        txtTanggalUpdate = new JTextField("2026-06-26 10:00:00");
        txtLokasiTracking = new JTextField();
        cmbStatusTracking = new JComboBox<>(new String[]{"Diproses", "Diambil Kurir", "Dalam Perjalanan", "Transit", "Diterima", "Gagal Dikirim"});
        txtKeteranganTracking = new JTextArea(3, 20);
        txtCariTracking = new JTextField();

        addRow(formPanel, gbc, 0, "No Resi:", cmbPengirimanTracking);
        addRow(formPanel, gbc, 1, "Tanggal Update:", txtTanggalUpdate);
        addRow(formPanel, gbc, 2, "Lokasi:", txtLokasiTracking);
        addRow(formPanel, gbc, 3, "Status:", cmbStatusTracking);
        addRow(formPanel, gbc, 4, "Keterangan:", new JScrollPane(txtKeteranganTracking));
        addRow(formPanel, gbc, 5, "Cari:", txtCariTracking);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnTambah = new JButton("Tambah");
        JButton btnUbah = new JButton("Ubah");
        JButton btnHapus = new JButton("Hapus");
        JButton btnReset = new JButton("Reset");
        JButton btnRefresh = new JButton("Refresh");
        JButton btnCari = new JButton("Cari");
        buttonPanel.add(btnTambah);
        buttonPanel.add(btnUbah);
        buttonPanel.add(btnHapus);
        buttonPanel.add(btnReset);
        buttonPanel.add(btnRefresh);
        buttonPanel.add(btnCari);

        JPanel top = new JPanel(new BorderLayout());
        top.add(formPanel, BorderLayout.CENTER);
        top.add(buttonPanel, BorderLayout.SOUTH);
        panel.add(top, BorderLayout.NORTH);

        modelTracking = new DefaultTableModel(new String[]{"ID", "No Resi", "Tanggal Update", "Lokasi", "Status", "Keterangan"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblTracking = new JTable(modelTracking);
        panel.add(new JScrollPane(tblTracking), BorderLayout.CENTER);

        btnTambah.addActionListener(e -> tambahTracking());
        btnUbah.addActionListener(e -> ubahTracking());
        btnHapus.addActionListener(e -> hapusTracking());
        btnReset.addActionListener(e -> resetTracking());
        btnRefresh.addActionListener(e -> loadTrackingData());
        btnCari.addActionListener(e -> loadTrackingTable(trackingController.search(txtCariTracking.getText())));
        tblTracking.getSelectionModel().addListSelectionListener(e -> pilihTracking());

        return panel;
    }

    private JPanel createPembayaranPanel() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = baseGbc();

        cmbPengirimanPembayaran = new JComboBox<>();
        txtTanggalPembayaran = new JTextField("2026-06-26");
        cmbMetodePembayaran = new JComboBox<>(new String[]{"Tunai", "Transfer Bank", "E-Wallet", "QRIS", "Kartu Debit"});
        txtTotalBayar = new JTextField();
        cmbStatusPembayaran = new JComboBox<>(new String[]{"Belum Lunas", "Lunas", "Menunggu Konfirmasi", "Dibatalkan"});
        txtKeteranganPembayaran = new JTextArea(3, 20);
        txtCariPembayaran = new JTextField();

        addRow(formPanel, gbc, 0, "No Resi:", cmbPengirimanPembayaran);
        addRow(formPanel, gbc, 1, "Tanggal Bayar:", txtTanggalPembayaran);
        addRow(formPanel, gbc, 2, "Metode:", cmbMetodePembayaran);
        addRow(formPanel, gbc, 3, "Total Bayar:", txtTotalBayar);
        addRow(formPanel, gbc, 4, "Status:", cmbStatusPembayaran);
        addRow(formPanel, gbc, 5, "Keterangan:", new JScrollPane(txtKeteranganPembayaran));
        addRow(formPanel, gbc, 6, "Cari:", txtCariPembayaran);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnTambah = new JButton("Tambah");
        JButton btnUbah = new JButton("Ubah");
        JButton btnHapus = new JButton("Hapus");
        JButton btnReset = new JButton("Reset");
        JButton btnRefresh = new JButton("Refresh");
        JButton btnCari = new JButton("Cari");
        buttonPanel.add(btnTambah);
        buttonPanel.add(btnUbah);
        buttonPanel.add(btnHapus);
        buttonPanel.add(btnReset);
        buttonPanel.add(btnRefresh);
        buttonPanel.add(btnCari);

        JPanel top = new JPanel(new BorderLayout());
        top.add(formPanel, BorderLayout.CENTER);
        top.add(buttonPanel, BorderLayout.SOUTH);
        panel.add(top, BorderLayout.NORTH);

        modelPembayaran = new DefaultTableModel(new String[]{"ID", "No Resi", "Tanggal Bayar", "Metode", "Total", "Status", "Keterangan"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblPembayaran = new JTable(modelPembayaran);
        panel.add(new JScrollPane(tblPembayaran), BorderLayout.CENTER);

        btnTambah.addActionListener(e -> tambahPembayaran());
        btnUbah.addActionListener(e -> ubahPembayaran());
        btnHapus.addActionListener(e -> hapusPembayaran());
        btnReset.addActionListener(e -> resetPembayaran());
        btnRefresh.addActionListener(e -> loadPembayaranData());
        btnCari.addActionListener(e -> loadPembayaranTable(pembayaranController.search(txtCariPembayaran.getText())));
        tblPembayaran.getSelectionModel().addListSelectionListener(e -> pilihPembayaran());

        return panel;
    }

    private GridBagConstraints baseGbc() {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(3, 3, 3, 3);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        return gbc;
    }

    private void addRow(JPanel panel, GridBagConstraints gbc, int row, String label, Component field) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0;
        panel.add(new JLabel(label), gbc);
        gbc.gridx = 1;
        gbc.weightx = 1;
        panel.add(field, gbc);
    }

    private void loadAllData() {
        loadKurirData();
        loadPengirimanData();
        loadTrackingData();
        loadPembayaranData();
    }

    private void loadKurirData() {
        loadKurirTable(kurirController.getAll());
        loadKurirCombo();
    }

    private void loadPengirimanData() {
        loadPengirimanTable(pengirimanController.getAll());
        loadPengirimanCombo();
        loadPengirimanPembayaranCombo();
    }

    private void loadTrackingData() {
        loadTrackingTable(trackingController.getAll());
        loadPengirimanCombo();
    }

    private void loadPembayaranData() {
        loadPembayaranTable(pembayaranController.getAll());
        loadPengirimanPembayaranCombo();
    }

    private void loadKurirTable(List<Kurir> data) {
        modelKurir.setRowCount(0);
        for (Kurir k : data) {
            modelKurir.addRow(new Object[]{k.getId(), k.getNamaKurir(), k.getNoHp(), k.getWilayah(), k.getStatusKurir()});
        }
    }

    private void loadPengirimanTable(List<Pengiriman> data) {
        modelPengiriman.setRowCount(0);
        for (Pengiriman p : data) {
            String namaKurir = p.getKurir() == null ? "-" : p.getKurir().getNamaKurir();
            modelPengiriman.addRow(new Object[]{
                    p.getId(), p.getNoResi(), p.getNamaPengirim(), p.getNamaPenerima(),
                    p.getBarang().getNamaBarang(), p.getBarang().getBeratKg(), p.getJarakKm(),
                    p.getTanggalKirim(), p.getJenisPengiriman(), p.getEstimasiHari(),
                    p.getStatusPengiriman(), namaKurir
            });
        }
    }

    private void loadTrackingTable(List<TrackingPengiriman> data) {
        if (modelTracking == null) return;
        modelTracking.setRowCount(0);
        for (TrackingPengiriman t : data) {
            modelTracking.addRow(new Object[]{
                    t.getId(), t.getNoResi(), t.getTanggalUpdate(), t.getLokasi(), t.getStatus(), t.getKeterangan()
            });
        }
    }

    private void loadPembayaranTable(List<Pembayaran> data) {
        if (modelPembayaran == null) return;
        modelPembayaran.setRowCount(0);
        for (Pembayaran b : data) {
            modelPembayaran.addRow(new Object[]{
                    b.getId(), b.getNoResi(), b.getTanggalPembayaran(), b.getMetodePembayaran(),
                    b.getTotalBayar(), b.getStatusPembayaran(), b.getKeterangan()
            });
        }
    }

    private void loadKurirCombo() {
        if (cmbKurirPengiriman == null) return;
        cmbKurirPengiriman.removeAllItems();
        cmbKurirPengiriman.addItem(new Kurir(0, "-- Pilih Kurir --", "", "", ""));
        for (Kurir k : kurirController.getAll()) {
            cmbKurirPengiriman.addItem(k);
        }
    }

    private void loadPengirimanCombo() {
        if (cmbPengirimanTracking == null) return;
        cmbPengirimanTracking.removeAllItems();
        Pengiriman empty = new Pengiriman();
        empty.setId(0);
        empty.setNoResi("-- Pilih Pengiriman --");
        cmbPengirimanTracking.addItem(empty);
        for (Pengiriman p : pengirimanController.getAll()) {
            cmbPengirimanTracking.addItem(p);
        }
    }

    private void loadPengirimanPembayaranCombo() {
        if (cmbPengirimanPembayaran == null) return;
        cmbPengirimanPembayaran.removeAllItems();
        Pengiriman empty = new Pengiriman();
        empty.setId(0);
        empty.setNoResi("-- Pilih Pengiriman --");
        cmbPengirimanPembayaran.addItem(empty);
        for (Pengiriman p : pengirimanController.getAll()) {
            cmbPengirimanPembayaran.addItem(p);
        }
    }

    private void tambahKurir() {
        if (!validasiKurir()) return;
        Kurir k = new Kurir();
        k.setNamaKurir(txtNamaKurir.getText());
        k.setNoHp(txtNoHpKurir.getText());
        k.setWilayah(txtWilayahKurir.getText());
        k.setStatusKurir(cmbStatusKurir.getSelectedItem().toString());
        if (kurirController.insert(k)) {
            JOptionPane.showMessageDialog(this, "Kurir berhasil ditambahkan.");
            resetKurir();
            loadAllData();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menambahkan kurir.");
        }
    }

    private void ubahKurir() {
        if (selectedKurirId == 0) {
            JOptionPane.showMessageDialog(this, "Pilih data kurir dulu.");
            return;
        }
        if (!validasiKurir()) return;
        Kurir k = new Kurir(selectedKurirId, txtNamaKurir.getText(), txtNoHpKurir.getText(), txtWilayahKurir.getText(), cmbStatusKurir.getSelectedItem().toString());
        if (kurirController.update(k)) {
            JOptionPane.showMessageDialog(this, "Kurir berhasil diubah.");
            resetKurir();
            loadAllData();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal mengubah kurir.");
        }
    }

    private void hapusKurir() {
        if (selectedKurirId == 0) {
            JOptionPane.showMessageDialog(this, "Pilih data kurir dulu.");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "Hapus data kurir?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            if (kurirController.delete(selectedKurirId)) {
                JOptionPane.showMessageDialog(this, "Kurir berhasil dihapus.");
                resetKurir();
                loadAllData();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menghapus kurir. Bisa jadi kurir masih dipakai data pengiriman.");
            }
        }
    }

    private boolean validasiKurir() {
        if (txtNamaKurir.getText().isBlank() || txtNoHpKurir.getText().isBlank() || txtWilayahKurir.getText().isBlank()) {
            JOptionPane.showMessageDialog(this, "Nama, No HP, dan wilayah kurir wajib diisi.");
            return false;
        }
        return true;
    }

    private void pilihKurir() {
        int row = tblKurir.getSelectedRow();
        if (row < 0) return;
        selectedKurirId = Integer.parseInt(modelKurir.getValueAt(row, 0).toString());
        txtNamaKurir.setText(modelKurir.getValueAt(row, 1).toString());
        txtNoHpKurir.setText(modelKurir.getValueAt(row, 2).toString());
        txtWilayahKurir.setText(modelKurir.getValueAt(row, 3).toString());
        cmbStatusKurir.setSelectedItem(modelKurir.getValueAt(row, 4).toString());
    }

    private void resetKurir() {
        selectedKurirId = 0;
        txtNamaKurir.setText("");
        txtNoHpKurir.setText("");
        txtWilayahKurir.setText("");
        txtCariKurir.setText("");
        cmbStatusKurir.setSelectedIndex(0);
        tblKurir.clearSelection();
    }

    private Pengiriman buildPengirimanFromForm() {
        String jenis = cmbJenisPengiriman.getSelectedItem().toString();
        Pengiriman p = "Express".equalsIgnoreCase(jenis) ? new PengirimanExpress() : new PengirimanReguler();
        p.setId(selectedPengirimanId);
        p.setNoResi(txtNoResi.getText());
        p.setNamaPengirim(txtNamaPengirim.getText());
        p.setNamaPenerima(txtNamaPenerima.getText());
        p.setAlamatTujuan(txtAlamatTujuan.getText());
        p.setBarang(new Barang(txtNamaBarang.getText(), Double.parseDouble(txtBeratKg.getText())));
        p.setJarakKm(Integer.parseInt(txtJarakKm.getText()));
        p.setTanggalKirim(txtTanggalKirim.getText());
        p.setEstimasiHari(p.hitungEstimasi(p.getJarakKm()));
        p.setStatusPengiriman(cmbStatusPengiriman.getSelectedItem().toString());
        p.setKurir((Kurir) cmbKurirPengiriman.getSelectedItem());
        return p;
    }

    private void hitungEstimasiPengiriman() {
        try {
            String jenis = cmbJenisPengiriman.getSelectedItem().toString();
            Pengiriman p = "Express".equalsIgnoreCase(jenis) ? new PengirimanExpress() : new PengirimanReguler();
            int jarak = Integer.parseInt(txtJarakKm.getText());
            txtEstimasiHari.setText(String.valueOf(p.hitungEstimasi(jarak)));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Jarak harus berupa angka.");
        }
    }

    private void tambahPengiriman() {
        if (!validasiPengiriman()) return;
        Pengiriman p = buildPengirimanFromForm();
        if (pengirimanController.insert(p)) {
            JOptionPane.showMessageDialog(this, "Pengiriman berhasil ditambahkan.");
            resetPengiriman();
            loadAllData();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menambahkan pengiriman. Cek no resi, format tanggal, atau koneksi database.");
        }
    }

    private void ubahPengiriman() {
        if (selectedPengirimanId == 0) {
            JOptionPane.showMessageDialog(this, "Pilih data pengiriman dulu.");
            return;
        }
        if (!validasiPengiriman()) return;
        Pengiriman p = buildPengirimanFromForm();
        if (pengirimanController.update(p)) {
            JOptionPane.showMessageDialog(this, "Pengiriman berhasil diubah.");
            resetPengiriman();
            loadAllData();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal mengubah pengiriman.");
        }
    }

    private void hapusPengiriman() {
        if (selectedPengirimanId == 0) {
            JOptionPane.showMessageDialog(this, "Pilih data pengiriman dulu.");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "Hapus data pengiriman? Tracking dan pembayaran terkait akan ikut terhapus.", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            if (pengirimanController.delete(selectedPengirimanId)) {
                JOptionPane.showMessageDialog(this, "Pengiriman berhasil dihapus.");
                resetPengiriman();
                loadAllData();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menghapus pengiriman.");
            }
        }
    }

    private boolean validasiPengiriman() {
        if (txtNoResi.getText().isBlank() || txtNamaPengirim.getText().isBlank() || txtNamaPenerima.getText().isBlank()
                || txtAlamatTujuan.getText().isBlank() || txtNamaBarang.getText().isBlank() || txtBeratKg.getText().isBlank()
                || txtJarakKm.getText().isBlank() || txtTanggalKirim.getText().isBlank()) {
            JOptionPane.showMessageDialog(this, "Semua field pengiriman wajib diisi.");
            return false;
        }
        try {
            Double.parseDouble(txtBeratKg.getText());
            Integer.parseInt(txtJarakKm.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Berat dan jarak harus angka.");
            return false;
        }
        return true;
    }

    private void pilihPengiriman() {
        int row = tblPengiriman.getSelectedRow();
        if (row < 0) return;
        selectedPengirimanId = Integer.parseInt(modelPengiriman.getValueAt(row, 0).toString());
        Pengiriman p = pengirimanController.getById(selectedPengirimanId);
        if (p == null) return;
        txtNoResi.setText(p.getNoResi());
        txtNamaPengirim.setText(p.getNamaPengirim());
        txtNamaPenerima.setText(p.getNamaPenerima());
        txtAlamatTujuan.setText(p.getAlamatTujuan());
        txtNamaBarang.setText(p.getBarang().getNamaBarang());
        txtBeratKg.setText(String.valueOf(p.getBarang().getBeratKg()));
        txtJarakKm.setText(String.valueOf(p.getJarakKm()));
        txtTanggalKirim.setText(p.getTanggalKirim());
        cmbJenisPengiriman.setSelectedItem(p.getJenisPengiriman());
        txtEstimasiHari.setText(String.valueOf(p.getEstimasiHari()));
        cmbStatusPengiriman.setSelectedItem(p.getStatusPengiriman());
        selectKurirCombo(p.getKurir());
    }

    private void selectKurirCombo(Kurir selected) {
        if (selected == null) {
            cmbKurirPengiriman.setSelectedIndex(0);
            return;
        }
        for (int i = 0; i < cmbKurirPengiriman.getItemCount(); i++) {
            Kurir k = cmbKurirPengiriman.getItemAt(i);
            if (k.getId() == selected.getId()) {
                cmbKurirPengiriman.setSelectedIndex(i);
                return;
            }
        }
    }

    private void resetPengiriman() {
        selectedPengirimanId = 0;
        txtNoResi.setText("");
        txtNamaPengirim.setText("");
        txtNamaPenerima.setText("");
        txtAlamatTujuan.setText("");
        txtNamaBarang.setText("");
        txtBeratKg.setText("");
        txtJarakKm.setText("");
        txtTanggalKirim.setText("2026-06-26");
        cmbJenisPengiriman.setSelectedIndex(0);
        txtEstimasiHari.setText("");
        cmbStatusPengiriman.setSelectedIndex(0);
        if (cmbKurirPengiriman.getItemCount() > 0) cmbKurirPengiriman.setSelectedIndex(0);
        txtCariPengiriman.setText("");
        tblPengiriman.clearSelection();
    }

    private TrackingPengiriman buildTrackingFromForm() {
        TrackingPengiriman t = new TrackingPengiriman();
        t.setId(selectedTrackingId);
        t.setPengiriman((Pengiriman) cmbPengirimanTracking.getSelectedItem());
        t.setTanggalUpdate(txtTanggalUpdate.getText());
        t.setLokasi(txtLokasiTracking.getText());
        t.setStatus(cmbStatusTracking.getSelectedItem().toString());
        t.setKeterangan(txtKeteranganTracking.getText());
        return t;
    }

    private void tambahTracking() {
        if (!validasiTracking()) return;
        TrackingPengiriman t = buildTrackingFromForm();
        if (trackingController.insert(t)) {
            JOptionPane.showMessageDialog(this, "Tracking berhasil ditambahkan.");
            resetTracking();
            loadTrackingData();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menambahkan tracking. Cek format tanggal atau data pengiriman.");
        }
    }

    private void ubahTracking() {
        if (selectedTrackingId == 0) {
            JOptionPane.showMessageDialog(this, "Pilih data tracking dulu.");
            return;
        }
        if (!validasiTracking()) return;
        TrackingPengiriman t = buildTrackingFromForm();
        if (trackingController.update(t)) {
            JOptionPane.showMessageDialog(this, "Tracking berhasil diubah.");
            resetTracking();
            loadTrackingData();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal mengubah tracking.");
        }
    }

    private void hapusTracking() {
        if (selectedTrackingId == 0) {
            JOptionPane.showMessageDialog(this, "Pilih data tracking dulu.");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "Hapus data tracking?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            if (trackingController.delete(selectedTrackingId)) {
                JOptionPane.showMessageDialog(this, "Tracking berhasil dihapus.");
                resetTracking();
                loadTrackingData();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menghapus tracking.");
            }
        }
    }

    private boolean validasiTracking() {
        Pengiriman p = (Pengiriman) cmbPengirimanTracking.getSelectedItem();
        if (p == null || p.getId() == 0) {
            JOptionPane.showMessageDialog(this, "Pilih no resi pengiriman dulu.");
            return false;
        }
        if (txtTanggalUpdate.getText().isBlank() || txtLokasiTracking.getText().isBlank()) {
            JOptionPane.showMessageDialog(this, "Tanggal update dan lokasi wajib diisi.");
            return false;
        }
        return true;
    }

    private void pilihTracking() {
        int row = tblTracking.getSelectedRow();
        if (row < 0) return;
        selectedTrackingId = Integer.parseInt(modelTracking.getValueAt(row, 0).toString());
        String noResi = modelTracking.getValueAt(row, 1).toString();
        selectPengirimanTrackingCombo(noResi);
        txtTanggalUpdate.setText(modelTracking.getValueAt(row, 2).toString());
        txtLokasiTracking.setText(modelTracking.getValueAt(row, 3).toString());
        cmbStatusTracking.setSelectedItem(modelTracking.getValueAt(row, 4).toString());
        txtKeteranganTracking.setText(modelTracking.getValueAt(row, 5) == null ? "" : modelTracking.getValueAt(row, 5).toString());
    }

    private void selectPengirimanTrackingCombo(String noResi) {
        for (int i = 0; i < cmbPengirimanTracking.getItemCount(); i++) {
            Pengiriman p = cmbPengirimanTracking.getItemAt(i);
            if (p.getNoResi() != null && p.getNoResi().equals(noResi)) {
                cmbPengirimanTracking.setSelectedIndex(i);
                return;
            }
        }
    }

    private void resetTracking() {
        selectedTrackingId = 0;
        if (cmbPengirimanTracking.getItemCount() > 0) cmbPengirimanTracking.setSelectedIndex(0);
        txtTanggalUpdate.setText("2026-06-26 10:00:00");
        txtLokasiTracking.setText("");
        cmbStatusTracking.setSelectedIndex(0);
        txtKeteranganTracking.setText("");
        txtCariTracking.setText("");
        tblTracking.clearSelection();
    }

    private Pembayaran buildPembayaranFromForm() {
        Pembayaran b = new Pembayaran();
        b.setId(selectedPembayaranId);
        b.setPengiriman((Pengiriman) cmbPengirimanPembayaran.getSelectedItem());
        b.setTanggalPembayaran(txtTanggalPembayaran.getText());
        b.setMetodePembayaran(cmbMetodePembayaran.getSelectedItem().toString());
        b.setTotalBayar(Double.parseDouble(txtTotalBayar.getText()));
        b.setStatusPembayaran(cmbStatusPembayaran.getSelectedItem().toString());
        b.setKeterangan(txtKeteranganPembayaran.getText());
        return b;
    }

    private void tambahPembayaran() {
        if (!validasiPembayaran()) return;
        Pembayaran b = buildPembayaranFromForm();
        if (pembayaranController.insert(b)) {
            JOptionPane.showMessageDialog(this, "Pembayaran berhasil ditambahkan.");
            resetPembayaran();
            loadPembayaranData();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menambahkan pembayaran. Cek format tanggal, total bayar, atau data pengiriman.");
        }
    }

    private void ubahPembayaran() {
        if (selectedPembayaranId == 0) {
            JOptionPane.showMessageDialog(this, "Pilih data pembayaran dulu.");
            return;
        }
        if (!validasiPembayaran()) return;
        Pembayaran b = buildPembayaranFromForm();
        if (pembayaranController.update(b)) {
            JOptionPane.showMessageDialog(this, "Pembayaran berhasil diubah.");
            resetPembayaran();
            loadPembayaranData();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal mengubah pembayaran.");
        }
    }

    private void hapusPembayaran() {
        if (selectedPembayaranId == 0) {
            JOptionPane.showMessageDialog(this, "Pilih data pembayaran dulu.");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "Hapus data pembayaran?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            if (pembayaranController.delete(selectedPembayaranId)) {
                JOptionPane.showMessageDialog(this, "Pembayaran berhasil dihapus.");
                resetPembayaran();
                loadPembayaranData();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menghapus pembayaran.");
            }
        }
    }

    private boolean validasiPembayaran() {
        Pengiriman p = (Pengiriman) cmbPengirimanPembayaran.getSelectedItem();
        if (p == null || p.getId() == 0) {
            JOptionPane.showMessageDialog(this, "Pilih no resi pengiriman dulu.");
            return false;
        }
        if (txtTanggalPembayaran.getText().isBlank() || txtTotalBayar.getText().isBlank()) {
            JOptionPane.showMessageDialog(this, "Tanggal pembayaran dan total bayar wajib diisi.");
            return false;
        }
        try {
            double total = Double.parseDouble(txtTotalBayar.getText());
            if (total < 0) {
                JOptionPane.showMessageDialog(this, "Total bayar tidak boleh negatif.");
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Total bayar harus berupa angka.");
            return false;
        }
        return true;
    }

    private void pilihPembayaran() {
        int row = tblPembayaran.getSelectedRow();
        if (row < 0) return;
        selectedPembayaranId = Integer.parseInt(modelPembayaran.getValueAt(row, 0).toString());
        String noResi = modelPembayaran.getValueAt(row, 1).toString();
        selectPengirimanPembayaranCombo(noResi);
        txtTanggalPembayaran.setText(modelPembayaran.getValueAt(row, 2).toString());
        cmbMetodePembayaran.setSelectedItem(modelPembayaran.getValueAt(row, 3).toString());
        txtTotalBayar.setText(modelPembayaran.getValueAt(row, 4).toString());
        cmbStatusPembayaran.setSelectedItem(modelPembayaran.getValueAt(row, 5).toString());
        txtKeteranganPembayaran.setText(modelPembayaran.getValueAt(row, 6) == null ? "" : modelPembayaran.getValueAt(row, 6).toString());
    }

    private void selectPengirimanPembayaranCombo(String noResi) {
        for (int i = 0; i < cmbPengirimanPembayaran.getItemCount(); i++) {
            Pengiriman p = cmbPengirimanPembayaran.getItemAt(i);
            if (p.getNoResi() != null && p.getNoResi().equals(noResi)) {
                cmbPengirimanPembayaran.setSelectedIndex(i);
                return;
            }
        }
    }

    private void resetPembayaran() {
        selectedPembayaranId = 0;
        if (cmbPengirimanPembayaran.getItemCount() > 0) cmbPengirimanPembayaran.setSelectedIndex(0);
        txtTanggalPembayaran.setText("2026-06-26");
        cmbMetodePembayaran.setSelectedIndex(0);
        txtTotalBayar.setText("");
        cmbStatusPembayaran.setSelectedIndex(0);
        txtKeteranganPembayaran.setText("");
        txtCariPembayaran.setText("");
        tblPembayaran.clearSelection();
    }

}
