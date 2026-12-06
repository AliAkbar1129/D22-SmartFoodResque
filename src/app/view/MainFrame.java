package app.view;

import app.config.DataStore;
import app.config.DemoData;
import app.controller.DistributionStrategy;
import app.controller.FoodRescueService;
import app.controller.NearestStrategy;
import app.controller.PriorityStrategy;
import app.model.*;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class MainFrame extends javax.swing.JFrame {

    private FoodRescueService service;
    private final DataStore dataStore = new DataStore();
    private final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public MainFrame() {
        initComponents();
        setLocationRelativeTo(null);
        initData();
    }

    private void initData() {
        if (dataStore.exists()) {
            try {
                service = dataStore.load();
            } catch (Exception e) {
                service = DemoData.createDefaultService();
            }
        } else {
            service = DemoData.createDefaultService();
        }
        refreshAll();
    }

    private void refreshAll() {
        lblWaktuSimulasi.setText("Waktu Simulasi: " + service.getNow().format(dtf));
        refreshDonorCombo();
        refreshStokTable();
        refreshDistribusiTable();
        refreshMasterTables();
        txtAreaLaporan.setText(service.report());
    }

    private void refreshDonorCombo() {
        cmbDonor.removeAllItems();
        for (Donor d : service.getDonors()) {
            cmbDonor.addItem(d.getId() + " - " + d.getName() + " (" + d.getType() + ")");
        }
    }

    private void refreshStokTable() {
        DefaultTableModel model = (DefaultTableModel) tblStok.getModel();
        model.setRowCount(0);
        String filter = (String) cmbFilterStok.getSelectedItem();

        for (FoodItem item : service.getStock()) {
            boolean layak = item.isEligible(service.getNow());
            String statusText = item.isExpired(service.getNow())
                    ? "Kedaluwarsa"
                    : (item.getAvailablePortions() == 0 ? "Habis Teralokasi" : (layak ? "Layak Salur" : "Di Bawah Batas Aman"));

            if ("Hanya Layak Salur".equals(filter) && !layak) {
                continue;
            }
            if ("Kedaluwarsa / Tidak Layak".equals(filter) && layak) {
                continue;
            }

            model.addRow(new Object[]{
                item.getId(),
                item.getName(),
                item.getCategory(),
                item.getDonor().getName(),
                item.getAvailablePortions() + " / " + item.getTotalPortions(),
                item.getExpiry().format(dtf),
                String.format("%.1f jam", Math.max(0.0, item.hoursLeft(service.getNow()))),
                statusText
            });
        }
    }

    private void refreshDistribusiTable() {
        DefaultTableModel model = (DefaultTableModel) tblDistribusi.getModel();
        model.setRowCount(0);
        for (Distribution d : service.getDistributions()) {
            model.addRow(new Object[]{
                d.getId(),
                d.getItem().getName(),
                d.getRecipient().getName() + " (" + d.getRecipient().getType() + ")",
                d.getPortions() + " porsi",
                d.getPlannedAt().format(dtf),
                d.getStatus().name()
            });
        }
    }

    private void refreshMasterTables() {
        DefaultTableModel mDonor = (DefaultTableModel) tblDonor.getModel();
        mDonor.setRowCount(0);
        for (Donor d : service.getDonors()) {
            mDonor.addRow(new Object[]{d.getId(), d.getName(), d.getType(), d.getAddress(), d.getHandlingNote()});
        }

        DefaultTableModel mRec = (DefaultTableModel) tblPenerima.getModel();
        mRec.setRowCount(0);
        for (Recipient r : service.getRecipients()) {
            mRec.addRow(new Object[]{
                r.getId(), r.getName(), r.getType(), r.getDistanceKm() + " km",
                r.getReceived() + " / " + r.getDailyNeed(), String.format("%.1f", r.priorityScore())
            });
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        bgStrategi = new javax.swing.ButtonGroup();
        pnlHeader = new javax.swing.JPanel();
        lblJudul = new javax.swing.JLabel();
        lblWaktuSimulasi = new javax.swing.JLabel();
        btnSimpanData = new javax.swing.JButton();
        btnMuatData = new javax.swing.JButton();
        btnResetDemo = new javax.swing.JButton();
        tabUtama = new javax.swing.JTabbedPane();
        pnlTabDonasi = new javax.swing.JPanel();
        pnlFormDonasi = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        cmbDonor = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        cmbKategori = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        txtNamaMakanan = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtJumlahPorsi = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtJamExpiry = new javax.swing.JTextField();
        btnTambahDonasi = new javax.swing.JButton();
        btnResetForm = new javax.swing.JButton();
        pnlTabelStok = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        cmbFilterStok = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblStok = new javax.swing.JTable();
        pnlTabDistribusi = new javax.swing.JPanel();
        pnlKontrolDistribusi = new javax.swing.JPanel();
        rbPrioritas = new javax.swing.JRadioButton();
        rbTerdekat = new javax.swing.JRadioButton();
        btnBuatRencana = new javax.swing.JButton();
        btnKonfirmasiKirim = new javax.swing.JButton();
        btnBatalkanDistribusi = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblDistribusi = new javax.swing.JTable();
        pnlTabMaster = new javax.swing.JPanel();
        pnlMasterDonor = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        txtIdDonor = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        txtNamaDonor = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        cmbTipeDonor = new javax.swing.JComboBox<>();
        jLabel10 = new javax.swing.JLabel();
        txtAlamatDonor = new javax.swing.JTextField();
        btnTambahDonor = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblDonor = new javax.swing.JTable();
        pnlMasterPenerima = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        txtIdPenerima = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        txtNamaPenerima = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        cmbTipePenerima = new javax.swing.JComboBox<>();
        jLabel14 = new javax.swing.JLabel();
        txtJarakKm = new javax.swing.JTextField();
        jLabel15 = new javax.swing.JLabel();
        txtKebutuhanHarian = new javax.swing.JTextField();
        btnTambahPenerima = new javax.swing.JButton();
        jScrollPane4 = new javax.swing.JScrollPane();
        tblPenerima = new javax.swing.JTable();
        pnlTabLaporan = new javax.swing.JPanel();
        pnlSimulasiWaktu = new javax.swing.JPanel();
        jLabel16 = new javax.swing.JLabel();
        txtMajukanJam = new javax.swing.JTextField();
        btnMajukanWaktu = new javax.swing.JButton();
        jScrollPane5 = new javax.swing.JScrollPane();
        txtAreaLaporan = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Smart Food Rescue and Distribution System (D22)");

        pnlHeader.setBackground(new java.awt.Color(26, 68, 52));

        lblJudul.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        lblJudul.setForeground(new java.awt.Color(255, 255, 255));
        lblJudul.setText("SMART FOOD RESCUE & DISTRIBUTION SYSTEM");

        lblWaktuSimulasi.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        lblWaktuSimulasi.setForeground(new java.awt.Color(209, 250, 229));
        lblWaktuSimulasi.setText("Waktu Simulasi: 2026-12-02 20:00");

        btnSimpanData.setText("Simpan Data");
        btnSimpanData.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanDataActionPerformed(evt);
            }
        });

        btnMuatData.setText("Muat Data");
        btnMuatData.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMuatDataActionPerformed(evt);
            }
        });

        btnResetDemo.setText("Reset Demo");
        btnResetDemo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetDemoActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlHeaderLayout = new javax.swing.GroupLayout(pnlHeader);
        pnlHeader.setLayout(pnlHeaderLayout);
        pnlHeaderLayout.setHorizontalGroup(
            pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHeaderLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblJudul)
                    .addComponent(lblWaktuSimulasi))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnSimpanData)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnMuatData)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnResetDemo)
                .addGap(16, 16, 16))
        );
        pnlHeaderLayout.setVerticalGroup(
            pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHeaderLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblJudul)
                    .addComponent(btnSimpanData)
                    .addComponent(btnMuatData)
                    .addComponent(btnResetDemo))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblWaktuSimulasi)
                .addContainerGap(12, Short.MAX_VALUE))
        );

        pnlFormDonasi.setBorder(javax.swing.BorderFactory.createTitledBorder("Input Donasi Makanan Berlebih"));

        jLabel1.setText("Mitra Donor:");

        jLabel2.setText("Kategori Makanan:");

        cmbKategori.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "COOKED", "FRESH", "PACKAGED" }));
        cmbKategori.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbKategoriActionPerformed(evt);
            }
        });

        jLabel3.setText("Nama Makanan:");

        jLabel4.setText("Jumlah Porsi:");

        jLabel5.setText("Kedaluwarsa (Jam ke depan):");

        btnTambahDonasi.setText("+ Tambah Donasi");
        btnTambahDonasi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTambahDonasiActionPerformed(evt);
            }
        });

        btnResetForm.setText("Reset");
        btnResetForm.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetFormActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlFormDonasiLayout = new javax.swing.GroupLayout(pnlFormDonasi);
        pnlFormDonasi.setLayout(pnlFormDonasiLayout);
        pnlFormDonasiLayout.setHorizontalGroup(
            pnlFormDonasiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFormDonasiLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlFormDonasiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cmbDonor, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(cmbKategori, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtNamaMakanan)
                    .addComponent(txtJumlahPorsi)
                    .addComponent(txtJamExpiry)
                    .addGroup(pnlFormDonasiLayout.createSequentialGroup()
                        .addGroup(pnlFormDonasiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5))
                        .addGap(0, 74, Short.MAX_VALUE))
                    .addGroup(pnlFormDonasiLayout.createSequentialGroup()
                        .addComponent(btnTambahDonasi, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnResetForm)))
                .addContainerGap())
        );
        pnlFormDonasiLayout.setVerticalGroup(
            pnlFormDonasiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFormDonasiLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cmbDonor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cmbKategori, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtNamaMakanan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtJumlahPorsi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtJamExpiry, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(pnlFormDonasiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnTambahDonasi)
                    .addComponent(btnResetForm))
                .addContainerGap(80, Short.MAX_VALUE))
        );

        pnlTabelStok.setBorder(javax.swing.BorderFactory.createTitledBorder("Inventaris Stok Makanan"));

        jLabel6.setText("Filter Status:");

        cmbFilterStok.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Semua Stok", "Hanya Layak Salur", "Kedaluwarsa / Tidak Layak" }));
        cmbFilterStok.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbFilterStokActionPerformed(evt);
            }
        });

        tblStok.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Nama Makanan", "Kategori", "Donor", "Sisa / Total", "Kedaluwarsa", "Sisa Waktu", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblStok);

        javax.swing.GroupLayout pnlTabelStokLayout = new javax.swing.GroupLayout(pnlTabelStok);
        pnlTabelStok.setLayout(pnlTabelStokLayout);
        pnlTabelStokLayout.setHorizontalGroup(
            pnlTabelStokLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTabelStokLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlTabelStokLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 648, Short.MAX_VALUE)
                    .addGroup(pnlTabelStokLayout.createSequentialGroup()
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cmbFilterStok, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        pnlTabelStokLayout.setVerticalGroup(
            pnlTabelStokLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTabelStokLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlTabelStokLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(cmbFilterStok, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout pnlTabDonasiLayout = new javax.swing.GroupLayout(pnlTabDonasi);
        pnlTabDonasi.setLayout(pnlTabDonasiLayout);
        pnlTabDonasiLayout.setHorizontalGroup(
            pnlTabDonasiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTabDonasiLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlFormDonasi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnlTabelStok, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        pnlTabDonasiLayout.setVerticalGroup(
            pnlTabDonasiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTabDonasiLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlTabDonasiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlFormDonasi, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnlTabelStok, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        tabUtama.addTab("1. Donasi & Stok Makanan", pnlTabDonasi);

        pnlKontrolDistribusi.setBorder(javax.swing.BorderFactory.createTitledBorder("Strategi & Aksi Distribusi"));

        bgStrategi.add(rbPrioritas);
        rbPrioritas.setSelected(true);
        rbPrioritas.setText("Strategi Prioritas Penerima");

        bgStrategi.add(rbTerdekat);
        rbTerdekat.setText("Strategi Jarak Terdekat");

        btnBuatRencana.setText("Buat Rencana Distribusi");
        btnBuatRencana.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuatRencanaActionPerformed(evt);
            }
        });

        btnKonfirmasiKirim.setText("Konfirmasi Pengiriman");
        btnKonfirmasiKirim.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKonfirmasiKirimActionPerformed(evt);
            }
        });

        btnBatalkanDistribusi.setText("Batalkan Distribusi");
        btnBatalkanDistribusi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBatalkanDistribusiActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlKontrolDistribusiLayout = new javax.swing.GroupLayout(pnlKontrolDistribusi);
        pnlKontrolDistribusi.setLayout(pnlKontrolDistribusiLayout);
        pnlKontrolDistribusiLayout.setHorizontalGroup(
            pnlKontrolDistribusiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlKontrolDistribusiLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(rbPrioritas)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(rbTerdekat)
                .addGap(18, 18, 18)
                .addComponent(btnBuatRencana)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 102, Short.MAX_VALUE)
                .addComponent(btnKonfirmasiKirim)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnBatalkanDistribusi)
                .addContainerGap())
        );
        pnlKontrolDistribusiLayout.setVerticalGroup(
            pnlKontrolDistribusiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlKontrolDistribusiLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlKontrolDistribusiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(rbPrioritas)
                    .addComponent(rbTerdekat)
                    .addComponent(btnBuatRencana)
                    .addComponent(btnKonfirmasiKirim)
                    .addComponent(btnBatalkanDistribusi))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        tblDistribusi.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID Distribusi", "Makanan", "Penerima Bantuan", "Jumlah Porsi", "Waktu Rencana", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane2.setViewportView(tblDistribusi);

        javax.swing.GroupLayout pnlTabDistribusiLayout = new javax.swing.GroupLayout(pnlTabDistribusi);
        pnlTabDistribusi.setLayout(pnlTabDistribusiLayout);
        pnlTabDistribusiLayout.setHorizontalGroup(
            pnlTabDistribusiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTabDistribusiLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlTabDistribusiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlKontrolDistribusi, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane2))
                .addContainerGap())
        );
        pnlTabDistribusiLayout.setVerticalGroup(
            pnlTabDistribusiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTabDistribusiLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlKontrolDistribusi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 336, Short.MAX_VALUE)
                .addContainerGap())
        );

        tabUtama.addTab("2. Rencana & Status Distribusi", pnlTabDistribusi);

        pnlMasterDonor.setBorder(javax.swing.BorderFactory.createTitledBorder("Registrasi & Daftar Mitra Donor"));

        jLabel7.setText("ID:");

        jLabel8.setText("Nama:");

        jLabel9.setText("Tipe:");

        cmbTipeDonor.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Restoran", "Hotel", "Supermarket" }));

        jLabel10.setText("Alamat:");

        btnTambahDonor.setText("Simpan Donor");
        btnTambahDonor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTambahDonorActionPerformed(evt);
            }
        });

        tblDonor.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Nama Mitra", "Kategori", "Alamat", "Catatan Penanganan"
            }
        ));
        jScrollPane3.setViewportView(tblDonor);

        javax.swing.GroupLayout pnlMasterDonorLayout = new javax.swing.GroupLayout(pnlMasterDonor);
        pnlMasterDonor.setLayout(pnlMasterDonorLayout);
        pnlMasterDonorLayout.setHorizontalGroup(
            pnlMasterDonorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMasterDonorLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlMasterDonorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane3)
                    .addGroup(pnlMasterDonorLayout.createSequentialGroup()
                        .addComponent(jLabel7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtIdDonor, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtNamaDonor, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cmbTipeDonor, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtAlamatDonor, javax.swing.GroupLayout.DEFAULT_SIZE, 250, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnTambahDonor)))
                .addContainerGap())
        );
        pnlMasterDonorLayout.setVerticalGroup(
            pnlMasterDonorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMasterDonorLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlMasterDonorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(txtIdDonor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8)
                    .addComponent(txtNamaDonor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel9)
                    .addComponent(cmbTipeDonor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10)
                    .addComponent(txtAlamatDonor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnTambahDonor))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 125, Short.MAX_VALUE)
                .addContainerGap())
        );

        pnlMasterPenerima.setBorder(javax.swing.BorderFactory.createTitledBorder("Registrasi & Daftar Penerima Bantuan"));

        jLabel11.setText("ID:");

        jLabel12.setText("Nama:");

        jLabel13.setText("Jenis:");

        cmbTipePenerima.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Panti Asuhan", "Panti Jompo", "Dapur Umum" }));

        jLabel14.setText("Jarak (km):");

        jLabel15.setText("Kebutuhan/Hari:");

        btnTambahPenerima.setText("Simpan Penerima");
        btnTambahPenerima.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTambahPenerimaActionPerformed(evt);
            }
        });

        tblPenerima.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Nama Penerima", "Jenis", "Jarak", "Terpenuhi / Kebutuhan", "Skor Prioritas"
            }
        ));
        jScrollPane4.setViewportView(tblPenerima);

        javax.swing.GroupLayout pnlMasterPenerimaLayout = new javax.swing.GroupLayout(pnlMasterPenerima);
        pnlMasterPenerima.setLayout(pnlMasterPenerimaLayout);
        pnlMasterPenerimaLayout.setHorizontalGroup(
            pnlMasterPenerimaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMasterPenerimaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlMasterPenerimaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane4)
                    .addGroup(pnlMasterPenerimaLayout.createSequentialGroup()
                        .addComponent(jLabel11)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtIdPenerima, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel12)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtNamaPenerima, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel13)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cmbTipePenerima, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel14)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtJarakKm, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel15)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtKebutuhanHarian, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 24, Short.MAX_VALUE)
                        .addComponent(btnTambahPenerima)))
                .addContainerGap())
        );
        pnlMasterPenerimaLayout.setVerticalGroup(
            pnlMasterPenerimaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMasterPenerimaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlMasterPenerimaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(txtIdPenerima, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel12)
                    .addComponent(txtNamaPenerima, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel13)
                    .addComponent(cmbTipePenerima, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel14)
                    .addComponent(txtJarakKm, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel15)
                    .addComponent(txtKebutuhanHarian, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnTambahPenerima))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane4, javax.swing.GroupLayout.DEFAULT_SIZE, 134, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout pnlTabMasterLayout = new javax.swing.GroupLayout(pnlTabMaster);
        pnlTabMaster.setLayout(pnlTabMasterLayout);
        pnlTabMasterLayout.setHorizontalGroup(
            pnlTabMasterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTabMasterLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlTabMasterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlMasterDonor, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnlMasterPenerima, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        pnlTabMasterLayout.setVerticalGroup(
            pnlTabMasterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTabMasterLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlMasterDonor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnlMasterPenerima, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        tabUtama.addTab("3. Data Master (Donor & Penerima)", pnlTabMaster);

        pnlSimulasiWaktu.setBorder(javax.swing.BorderFactory.createTitledBorder("Kontrol Simulasi Waktu"));

        jLabel16.setText("Majukan Waktu Simulasi (Jam):");

        txtMajukanJam.setText("2");

        btnMajukanWaktu.setText("Majukan Waktu & Evaluasi Kedaluwarsa");
        btnMajukanWaktu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMajukanWaktuActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlSimulasiWaktuLayout = new javax.swing.GroupLayout(pnlSimulasiWaktu);
        pnlSimulasiWaktu.setLayout(pnlSimulasiWaktuLayout);
        pnlSimulasiWaktuLayout.setHorizontalGroup(
            pnlSimulasiWaktuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlSimulasiWaktuLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel16)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtMajukanJam, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnMajukanWaktu)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlSimulasiWaktuLayout.setVerticalGroup(
            pnlSimulasiWaktuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlSimulasiWaktuLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlSimulasiWaktuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel16)
                    .addComponent(txtMajukanJam, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnMajukanWaktu))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        txtAreaLaporan.setEditable(false);
        txtAreaLaporan.setColumns(20);
        txtAreaLaporan.setFont(new java.awt.Font("Monospaced", 0, 13)); // NOI18N
        txtAreaLaporan.setRows(5);
        jScrollPane5.setViewportView(txtAreaLaporan);

        javax.swing.GroupLayout pnlTabLaporanLayout = new javax.swing.GroupLayout(pnlTabLaporan);
        pnlTabLaporan.setLayout(pnlTabLaporanLayout);
        pnlTabLaporanLayout.setHorizontalGroup(
            pnlTabLaporanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTabLaporanLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlTabLaporanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlSimulasiWaktu, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane5, javax.swing.GroupLayout.DEFAULT_SIZE, 938, Short.MAX_VALUE))
                .addContainerGap())
        );
        pnlTabLaporanLayout.setVerticalGroup(
            pnlTabLaporanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTabLaporanLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlSimulasiWaktu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane5, javax.swing.GroupLayout.DEFAULT_SIZE, 336, Short.MAX_VALUE)
                .addContainerGap())
        );

        tabUtama.addTab("4. Simulasi Waktu & Laporan", pnlTabLaporan);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlHeader, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(tabUtama)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlHeader, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tabUtama)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnTambahDonasiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahDonasiActionPerformed
        try {
            if (cmbDonor.getSelectedItem() == null) {
                throw new DataNotFoundException("Pilih mitra donor terlebih dahulu");
            }
            String donorStr = cmbDonor.getSelectedItem().toString();
            String donorId = donorStr.split(" - ")[0].trim();
            String kategori = cmbKategori.getSelectedItem().toString();
            String nama = txtNamaMakanan.getText();
            int porsi = Integer.parseInt(txtJumlahPorsi.getText().trim());
            int jam = Integer.parseInt(txtJamExpiry.getText().trim());

            Donation dn = service.startDonation(donorId);
            FoodItem item = service.addFood(dn.getId(), kategori, nama, porsi, service.getNow().plusHours(jam));
            refreshAll();
            JOptionPane.showMessageDialog(this,
                    "Berhasil menambahkan: [" + item.getId() + "] " + item.getName() + " (" + porsi + " porsi)",
                    "Donasi Tercatat", JOptionPane.INFORMATION_MESSAGE);
            txtNamaMakanan.setText("");
            txtJumlahPorsi.setText("");
            txtJamExpiry.setText("");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Jumlah porsi dan jam kedaluwarsa harus berupa angka bulat!",
                    "Kesalahan Input", JOptionPane.WARNING_MESSAGE);
        } catch (FoodExpiredException | DataNotFoundException | IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(),
                    "Validasi Donasi", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_btnTambahDonasiActionPerformed

    private void btnResetFormActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetFormActionPerformed
        txtNamaMakanan.setText("");
        txtJumlahPorsi.setText("");
        txtJamExpiry.setText("");
    }//GEN-LAST:event_btnResetFormActionPerformed

    private void cmbFilterStokActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbFilterStokActionPerformed
        refreshStokTable();
    }//GEN-LAST:event_cmbFilterStokActionPerformed

    private void btnBuatRencanaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuatRencanaActionPerformed
        try {
            DistributionStrategy strategy = rbTerdekat.isSelected()
                    ? new NearestStrategy()
                    : new PriorityStrategy();
            List<Distribution> hasil = service.planDistribution(strategy);
            refreshAll();
            JOptionPane.showMessageDialog(this,
                    "Strategi: " + strategy.getName() + "\nJumlah rencana distribusi dibuat: " + hasil.size(),
                    "Rencana Distribusi", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Kesalahan Alokasi", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnBuatRencanaActionPerformed

    private void btnKonfirmasiKirimActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKonfirmasiKirimActionPerformed
        int row = tblDistribusi.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Pilih baris transaksi distribusi pada tabel terlebih dahulu!",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String distId = tblDistribusi.getValueAt(row, 0).toString();
        try {
            service.confirmDelivery(distId);
            refreshAll();
            JOptionPane.showMessageDialog(this, "Pengiriman " + distId + " berhasil dikonfirmasi (DELIVERED).",
                    "Konfirmasi Sukses", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            refreshAll();
            JOptionPane.showMessageDialog(this, e.getMessage(), "Konfirmasi Gagal", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_btnKonfirmasiKirimActionPerformed

    private void btnBatalkanDistribusiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBatalkanDistribusiActionPerformed
        int row = tblDistribusi.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Pilih baris transaksi distribusi yang ingin dibatalkan!",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String distId = tblDistribusi.getValueAt(row, 0).toString();
        try {
            service.cancelDistribution(distId);
            refreshAll();
            JOptionPane.showMessageDialog(this, "Distribusi " + distId + " dibatalkan. Stok & kuota kebutuhan dikembalikan.",
                    "Pembatalan Sukses", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Pembatalan Gagal", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_btnBatalkanDistribusiActionPerformed

    private void btnTambahDonorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahDonorActionPerformed
        try {
            String id = txtIdDonor.getText().trim();
            String nama = txtNamaDonor.getText().trim();
            String tipe = cmbTipeDonor.getSelectedItem().toString();
            String alamat = txtAlamatDonor.getText().trim();

            Donor donor;
            switch (tipe) {
                case "Hotel":
                    donor = new Hotel(id, nama, alamat);
                    break;
                case "Supermarket":
                    donor = new Supermarket(id, nama, alamat);
                    break;
                default:
                    donor = new Restaurant(id, nama, alamat);
                    break;
            }
            service.registerDonor(donor);
            refreshAll();
            txtIdDonor.setText("");
            txtNamaDonor.setText("");
            txtAlamatDonor.setText("");
            JOptionPane.showMessageDialog(this, "Mitra donor berhasil didaftarkan.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Gagal Tambah Donor", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_btnTambahDonorActionPerformed

    private void btnTambahPenerimaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahPenerimaActionPerformed
        try {
            String id = txtIdPenerima.getText().trim();
            String nama = txtNamaPenerima.getText().trim();
            String tipe = cmbTipePenerima.getSelectedItem().toString();
            double jarak = Double.parseDouble(txtJarakKm.getText().trim());
            int kebutuhan = Integer.parseInt(txtKebutuhanHarian.getText().trim());

            Recipient rec;
            switch (tipe) {
                case "Panti Jompo":
                    rec = new ElderlyHome(id, nama, "Tasikmalaya", jarak, kebutuhan);
                    break;
                case "Dapur Umum":
                    rec = new CommunityKitchen(id, nama, "Tasikmalaya", jarak, kebutuhan);
                    break;
                default:
                    rec = new Orphanage(id, nama, "Tasikmalaya", jarak, kebutuhan);
                    break;
            }
            service.registerRecipient(rec);
            refreshAll();
            txtIdPenerima.setText("");
            txtNamaPenerima.setText("");
            txtJarakKm.setText("");
            txtKebutuhanHarian.setText("");
            JOptionPane.showMessageDialog(this, "Penerima bantuan berhasil didaftarkan.");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Jarak (km) dan Kebutuhan Harian harus berupa angka!",
                    "Kesalahan Input", JOptionPane.WARNING_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Gagal Tambah Penerima", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_btnTambahPenerimaActionPerformed

    private void btnMajukanWaktuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMajukanWaktuActionPerformed
        try {
            int jam = Integer.parseInt(txtMajukanJam.getText().trim());
            int sebelum = service.getWastedPortions();
            service.advanceHours(jam);
            int selisihTerbuang = service.getWastedPortions() - sebelum;
            refreshAll();
            JOptionPane.showMessageDialog(this,
                    "Waktu simulasi dimajukan " + jam + " jam.\nPorsi kedaluwarsa yang ditarik: " + selisihTerbuang + " porsi.",
                    "Simulasi Waktu", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Masukkan jumlah jam dalam angka bulat!",
                    "Kesalahan Input", JOptionPane.WARNING_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Simulasi Waktu", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_btnMajukanWaktuActionPerformed

    private void btnSimpanDataActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanDataActionPerformed
        try {
            dataStore.save(service);
            JOptionPane.showMessageDialog(this, "Data berhasil disimpan ke berkas foodrescue.dat");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan: " + e.getMessage(),
                    "Error Penyimpanan", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnSimpanDataActionPerformed

    private void btnMuatDataActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMuatDataActionPerformed
        try {
            if (!dataStore.exists()) {
                JOptionPane.showMessageDialog(this, "Berkas foodrescue.dat belum ditemukan.");
                return;
            }
            service = dataStore.load();
            refreshAll();
            JOptionPane.showMessageDialog(this, "Data berhasil dimuat dari foodrescue.dat");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data: " + e.getMessage(),
                    "Error Pemuatan", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnMuatDataActionPerformed

    private void btnResetDemoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetDemoActionPerformed
        service = DemoData.createDefaultService();
        refreshAll();
        JOptionPane.showMessageDialog(this, "Data simulasi awal (DemoData) berhasil dimuat ulang.");
    }//GEN-LAST:event_btnResetDemoActionPerformed

    private void cmbKategoriActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbKategoriActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbKategoriActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup bgStrategi;
    private javax.swing.JButton btnBatalkanDistribusi;
    private javax.swing.JButton btnBuatRencana;
    private javax.swing.JButton btnKonfirmasiKirim;
    private javax.swing.JButton btnMajukanWaktu;
    private javax.swing.JButton btnMuatData;
    private javax.swing.JButton btnResetDemo;
    private javax.swing.JButton btnResetForm;
    private javax.swing.JButton btnSimpanData;
    private javax.swing.JButton btnTambahDonasi;
    private javax.swing.JButton btnTambahDonor;
    private javax.swing.JButton btnTambahPenerima;
    private javax.swing.JComboBox<String> cmbDonor;
    private javax.swing.JComboBox<String> cmbFilterStok;
    private javax.swing.JComboBox<String> cmbKategori;
    private javax.swing.JComboBox<String> cmbTipeDonor;
    private javax.swing.JComboBox<String> cmbTipePenerima;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JLabel lblWaktuSimulasi;
    private javax.swing.JPanel pnlFormDonasi;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JPanel pnlKontrolDistribusi;
    private javax.swing.JPanel pnlMasterDonor;
    private javax.swing.JPanel pnlMasterPenerima;
    private javax.swing.JPanel pnlSimulasiWaktu;
    private javax.swing.JPanel pnlTabDistribusi;
    private javax.swing.JPanel pnlTabDonasi;
    private javax.swing.JPanel pnlTabLaporan;
    private javax.swing.JPanel pnlTabMaster;
    private javax.swing.JPanel pnlTabelStok;
    private javax.swing.JRadioButton rbPrioritas;
    private javax.swing.JRadioButton rbTerdekat;
    private javax.swing.JTabbedPane tabUtama;
    private javax.swing.JTable tblDistribusi;
    private javax.swing.JTable tblDonor;
    private javax.swing.JTable tblPenerima;
    private javax.swing.JTable tblStok;
    private javax.swing.JTextField txtAlamatDonor;
    private javax.swing.JTextArea txtAreaLaporan;
    private javax.swing.JTextField txtIdDonor;
    private javax.swing.JTextField txtIdPenerima;
    private javax.swing.JTextField txtJamExpiry;
    private javax.swing.JTextField txtJarakKm;
    private javax.swing.JTextField txtJumlahPorsi;
    private javax.swing.JTextField txtKebutuhanHarian;
    private javax.swing.JTextField txtMajukanJam;
    private javax.swing.JTextField txtNamaDonor;
    private javax.swing.JTextField txtNamaMakanan;
    private javax.swing.JTextField txtNamaPenerima;
    // End of variables declaration//GEN-END:variables
}
