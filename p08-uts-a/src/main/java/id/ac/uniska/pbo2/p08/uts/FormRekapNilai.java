/*Azahari Faisal
2410010565
*/

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package id.ac.uniska.pbo2.p08.uts;
import javax.swing.JOptionPane;
import javax.swing.table.TableRowSorter;

/**
 *
 * @author User
 */
public class FormRekapNilai extends javax.swing.JFrame {
    private final ModelTabelNilai model = new ModelTabelNilai();
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FormRekapNilai.class.getName());

    /**
     * Creates new form FormRekapNilai
     */
    
    
    
private Double bacaNilai(javax.swing.JTextField field, String namaKolom) {
    String teks = field.getText().trim();

    if (teks.isEmpty()) {
        JOptionPane.showMessageDialog(
            this,
            namaKolom + " wajib diisi!",
            "Validasi Input",
            JOptionPane.WARNING_MESSAGE
        );
        field.requestFocusInWindow();
        return null;
    }

    double nilai;

    try {
        nilai = Double.parseDouble(teks);
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(
            this,
            namaKolom + " harus berupa angka!",
            "Validasi Input",
            JOptionPane.WARNING_MESSAGE
        );
        field.requestFocusInWindow();
        field.selectAll();
        return null;
    }

    if (!Double.isFinite(nilai) || nilai < 0 || nilai > 100) {
        JOptionPane.showMessageDialog(
            this,
            namaKolom + " harus berupa angka antara 0 sampai 100!",
            "Validasi Input",
            JOptionPane.WARNING_MESSAGE
        );
        field.requestFocusInWindow();
        field.selectAll();
        return null;
    }

    return nilai;
}


private void updateRekap() {
    int jumlah = model.getRowCount();

    if (jumlah == 0) {
        lblJumlah.setText("Jumlah Mahasiswa: 0");
        lblRataTugas.setText("Rata-rata Tugas: 0.00");
        lblRataUts.setText("Rata-rata UTS: 0.00");
        lblRataUas.setText("Rata-rata UAS: 0.00");
        lblRataAkhir.setText("Rata-rata Nilai Akhir: 0.00");
        return;
    }

    double totalTugas = 0;
    double totalUts = 0;
    double totalUas = 0;
    double totalAkhir = 0;

    for (int i = 0; i < jumlah; i++) {
        NilaiMahasiswa data = model.getData(i);

        totalTugas += data.getTugas();
        totalUts += data.getUts();
        totalUas += data.getUas();
        totalAkhir += data.getNilaiAkhir();
    }

    lblJumlah.setText("Jumlah Mahasiswa: " + jumlah);
    lblRataTugas.setText(
        String.format("Rata-rata Tugas: %.2f", totalTugas / jumlah)
    );
    lblRataUts.setText(
        String.format("Rata-rata UTS: %.2f", totalUts / jumlah)
    );
    lblRataUas.setText(
        String.format("Rata-rata UAS: %.2f", totalUas / jumlah)
    );
    lblRataAkhir.setText(
        String.format("Rata-rata Nilai Akhir: %.2f", totalAkhir / jumlah)
    );
}




private void tambahData() {
    String npm = txtNpm.getText().trim();
    String nama = txtNama.getText().trim();

    if (npm.isEmpty()) {
        JOptionPane.showMessageDialog(this, "NPM wajib diisi!");
        txtNpm.requestFocusInWindow();
        return;
    }

    if (nama.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Nama wajib diisi!");
        txtNama.requestFocusInWindow();
        return;
    }

    Double tugas = bacaNilai(txtTugas, "Nilai Tugas");
    if (tugas == null) return;

    Double uts = bacaNilai(txtUts, "Nilai UTS");
    if (uts == null) return;

    Double uas = bacaNilai(txtUas, "Nilai UAS");
    if (uas == null) return;

    for (int i = 0; i < model.getRowCount(); i++) {
        if (model.getData(i).getNpm().equals(npm)) {
            JOptionPane.showMessageDialog(this, "NPM sudah terdaftar!");
            txtNpm.requestFocusInWindow();
            txtNpm.selectAll();
            return;
        }
    }

    model.tambahData(
        new NilaiMahasiswa(npm, nama, tugas, uts, uas)
    );
    model.tambahData(
    new NilaiMahasiswa(npm, nama, tugas, uts, uas)
);

updateRekap();

resetForm();

    resetForm();

    JOptionPane.showMessageDialog(this, "Data berhasil ditambahkan!");
}

private void resetForm() {
    txtNpm.setText("");
    txtNama.setText("");
    txtTugas.setText("");
    txtUts.setText("");
    txtUas.setText("");
    tblNilai.clearSelection();
}

private void hapusData() {
    int baris = tblNilai.getSelectedRow();

    if (baris == -1) {
        JOptionPane.showMessageDialog(this, "Pilih data yang ingin dihapus!");
        return;
    }

    int konfirmasi = JOptionPane.showConfirmDialog(
        this, "Hapus data mahasiswa?", "Konfirmasi",
        JOptionPane.YES_NO_OPTION
    );

    if (konfirmasi == JOptionPane.YES_OPTION) {
        model.hapusData(tblNilai.convertRowIndexToModel(baris));
        resetForm();
    }
    updateRekap();
}


private void ubahData() {
    int baris = tblNilai.getSelectedRow();

    if (baris == -1) {
        JOptionPane.showMessageDialog(
            this, "Pilih data yang ingin diubah!"
        );
        return;
    }

    String npm = txtNpm.getText().trim();
    String nama = txtNama.getText().trim();

    if (npm.isEmpty()) {
        JOptionPane.showMessageDialog(this, "NPM wajib diisi!");
        txtNpm.requestFocusInWindow();
        return;
    }

    if (nama.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Nama wajib diisi!");
        txtNama.requestFocusInWindow();
        return;
    }

    Double tugas = bacaNilai(txtTugas, "Nilai Tugas");
    if (tugas == null) return;

    Double uts = bacaNilai(txtUts, "Nilai UTS");
    if (uts == null) return;

    Double uas = bacaNilai(txtUas, "Nilai UAS");
    if (uas == null) return;

    int barisModel = tblNilai.convertRowIndexToModel(baris);

    for (int i = 0; i < model.getRowCount(); i++) {
        if (i != barisModel &&
            model.getData(i).getNpm().equals(npm)) {

            JOptionPane.showMessageDialog(
                this, "NPM sudah digunakan!"
            );
            txtNpm.requestFocusInWindow();
            txtNpm.selectAll();
            return;
        }
    }
    

    model.ubahData(
        barisModel,
        new NilaiMahasiswa(npm, nama, tugas, uts, uas)
    );
    
    model.ubahData(
    barisModel,
    new NilaiMahasiswa(npm, nama, tugas, uts, uas)
);

updateRekap();
resetForm();

    resetForm();

    JOptionPane.showMessageDialog(
        this, "Data berhasil diubah!"
    );
}


    public FormRekapNilai() {
        initComponents();
        tblNilai.setModel(model);

model.tambahData(new NilaiMahasiswa("001", "Andi", 80, 85, 90));
model.tambahData(new NilaiMahasiswa("002", "Budi", 75, 80, 85));
model.tambahData(new NilaiMahasiswa("003", "Citra", 90, 90, 95));
model.tambahData(new NilaiMahasiswa("004", "Dina", 70, 75, 80));
model.tambahData(new NilaiMahasiswa("005", "Eko", 85, 80, 90));
updateRekap();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblJudul = new javax.swing.JLabel();
        txtNpm = new javax.swing.JTextField();
        txtNama = new javax.swing.JTextField();
        txtTugas = new javax.swing.JTextField();
        txtUts = new javax.swing.JTextField();
        txtUas = new javax.swing.JTextField();
        btnTambah = new javax.swing.JButton();
        btnUbah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnReset = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblNilai = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        lblJumlah = new javax.swing.JLabel();
        lblRataTugas = new javax.swing.JLabel();
        lblRataUts = new javax.swing.JLabel();
        lblRataUas = new javax.swing.JLabel();
        lblRataAkhir = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblJudul.setText("REKAP NILAI MAHASISWA");

        txtNama.addActionListener(this::txtNamaActionPerformed);

        txtUts.addActionListener(this::txtUtsActionPerformed);

        btnTambah.setText("Tambah");
        btnTambah.addActionListener(this::btnTambahActionPerformed);

        btnUbah.setText("Ubah");
        btnUbah.addActionListener(this::btnUbahActionPerformed);

        btnHapus.setText("Hapus");
        btnHapus.addActionListener(this::btnHapusActionPerformed);

        btnReset.setText("Reset");
        btnReset.addActionListener(this::btnResetActionPerformed);

        tblNilai.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "NPM", "Nama", "Tugas", "UTS", "UAS", "Nilai Akhir", "Huruf Mutu"
            }
        ));
        tblNilai.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblNilaiMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblNilai);

        jLabel1.setText("Nama");

        jLabel2.setText("Npm");

        jLabel3.setText("Tugas");

        jLabel4.setText("Uts");

        jLabel5.setText("Uas");

        lblJumlah.setText("Jumlah Mahasiswa: 0");

        lblRataTugas.setText("Rata-rata Tugas: 0");

        lblRataUts.setText("Rata-rata UTS: 0");

        lblRataUas.setText("Rata-rata UAS: 0");

        lblRataAkhir.setText("Rata-rata Nilai Akhir: 0");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 682, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnTambah)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnUbah)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnHapus)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnReset))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(lblJudul, javax.swing.GroupLayout.PREFERRED_SIZE, 168, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtUas))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtUts))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtTugas))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtNpm))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, 183, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addComponent(lblJumlah)
                    .addComponent(lblRataUts, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblRataUas, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(lblRataAkhir, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 133, Short.MAX_VALUE)
                        .addComponent(lblRataTugas, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(lblJudul)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNpm, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtTugas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtUts, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addGap(11, 11, 11)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtUas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnTambah)
                    .addComponent(btnUbah)
                    .addComponent(btnHapus)
                    .addComponent(btnReset))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblJumlah)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblRataTugas)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblRataUts)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblRataUas)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblRataAkhir)
                .addContainerGap(78, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahActionPerformed
    tambahData();
    }//GEN-LAST:event_btnTambahActionPerformed

    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahActionPerformed
    ubahData();
    }//GEN-LAST:event_btnUbahActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
    hapusData();
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetActionPerformed
    resetForm();
    }//GEN-LAST:event_btnResetActionPerformed

    private void tblNilaiMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblNilaiMouseClicked
    
int baris = tblNilai.getSelectedRow();

if (baris >= 0) {
    int index = tblNilai.convertRowIndexToModel(baris);
    NilaiMahasiswa m = model.getData(index);

    txtNpm.setText(m.getNpm());
    txtNama.setText(m.getNama());
    txtTugas.setText(String.valueOf(m.getTugas()));
    txtUts.setText(String.valueOf(m.getUts()));
    txtUas.setText(String.valueOf(m.getUas()));
}

    }//GEN-LAST:event_tblNilaiMouseClicked

    private void txtNamaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNamaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNamaActionPerformed

    private void txtUtsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtUtsActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtUtsActionPerformed

    /**
     * @param args the command line arguments
     */
    
public static void main(String args[]) {
    try {
        com.formdev.flatlaf.FlatLightLaf.setup();
    } catch (Exception e) {
        System.err.println("Gagal mengaktifkan FlatLaf: " + e.getMessage());
    }

    java.awt.EventQueue.invokeLater(() -> {
        new FormRekapNilai().setVisible(true);
    });
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnReset;
    private javax.swing.JButton btnTambah;
    private javax.swing.JButton btnUbah;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JLabel lblJumlah;
    private javax.swing.JLabel lblRataAkhir;
    private javax.swing.JLabel lblRataTugas;
    private javax.swing.JLabel lblRataUas;
    private javax.swing.JLabel lblRataUts;
    private javax.swing.JTable tblNilai;
    private javax.swing.JTextField txtNama;
    private javax.swing.JTextField txtNpm;
    private javax.swing.JTextField txtTugas;
    private javax.swing.JTextField txtUas;
    private javax.swing.JTextField txtUts;
    // End of variables declaration//GEN-END:variables
}

/*Azahari Faisal
2410010565
*/
