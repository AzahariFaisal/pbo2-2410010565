package id.ac.uniska.pbo2.p06;

public class FormAnggotaPerpustakaan extends javax.swing.JFrame {

    public FormAnggotaPerpustakaan() {
        initComponents();
        lblJudul.putClientProperty("FlatLaf.styleClass", "h2");
        txtEmail.putClientProperty("JTextField.placeholderText", "nama@contoh.com");
        txtTelepon.putClientProperty("JTextField.placeholderText", "08xxxxxxxxxx");
        getRootPane().setDefaultButton(btnDaftar);
        pack();
        setMinimumSize(getSize());
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        lblJudul = new javax.swing.JLabel();
        lblNama = new javax.swing.JLabel();
        txtNama = new javax.swing.JTextField();
        errNama = new javax.swing.JLabel();
        lblNpm = new javax.swing.JLabel();
        txtNpm = new javax.swing.JTextField();
        errNpm = new javax.swing.JLabel();
        lblEmail = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        errEmail = new javax.swing.JLabel();
        lblTelepon = new javax.swing.JLabel();
        txtTelepon = new javax.swing.JTextField();
        errTelepon = new javax.swing.JLabel();
        lblProdi = new javax.swing.JLabel();
        cmbProdi = new javax.swing.JComboBox<>();
        errProdi = new javax.swing.JLabel();
        lblPesan = new javax.swing.JLabel();
        btnBatal = new javax.swing.JButton();
        btnDaftar = new javax.swing.JButton();
        formPanel = new javax.swing.JPanel();
        tombolPanel = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Pendaftaran Anggota");

        formPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 20, 0, 20));
        formPanel.setLayout(new java.awt.GridBagLayout());

        lblJudul.setText("Form Anggota Perpustakaan");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(0, 4, 12, 4);
        formPanel.add(lblJudul, gridBagConstraints);

        lblNama.setText("Nama");
        lblNama.setDisplayedMnemonic('N');
        lblNama.setLabelFor(txtNama);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(2, 4, 2, 12);
        formPanel.add(lblNama, gridBagConstraints);

        txtNama.setColumns(22);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(2, 4, 2, 4);
        formPanel.add(txtNama, gridBagConstraints);

        errNama.setText(" ");
        errNama.setForeground(new java.awt.Color(198, 40, 40));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(0, 4, 4, 4);
        formPanel.add(errNama, gridBagConstraints);

        lblNpm.setText("NPM");
        lblNpm.setDisplayedMnemonic('P');
        lblNpm.setLabelFor(txtNpm);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(2, 4, 2, 12);
        formPanel.add(lblNpm, gridBagConstraints);

        txtNpm.setToolTipText("NPM terdiri dari 10 digit angka");
        txtNpm.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtNpmKeyTyped(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(2, 4, 2, 4);
        formPanel.add(txtNpm, gridBagConstraints);

        errNpm.setText(" ");
        errNpm.setForeground(new java.awt.Color(198, 40, 40));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(0, 4, 4, 4);
        formPanel.add(errNpm, gridBagConstraints);

        lblEmail.setText("Email");
        lblEmail.setDisplayedMnemonic('E');
        lblEmail.setLabelFor(txtEmail);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(2, 4, 2, 12);
        formPanel.add(lblEmail, gridBagConstraints);

        txtEmail.setToolTipText("Contoh: nama@contoh.com");
        txtEmail.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtEmailFocusLost(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(2, 4, 2, 4);
        formPanel.add(txtEmail, gridBagConstraints);

        errEmail.setText(" ");
        errEmail.setForeground(new java.awt.Color(198, 40, 40));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 6;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(0, 4, 4, 4);
        formPanel.add(errEmail, gridBagConstraints);

        lblTelepon.setText("Nomor HP");
        lblTelepon.setDisplayedMnemonic('H');
        lblTelepon.setLabelFor(txtTelepon);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 7;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(2, 4, 2, 12);
        formPanel.add(lblTelepon, gridBagConstraints);

        txtTelepon.setToolTipText("10-13 digit angka");
        txtTelepon.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtTeleponKeyTyped(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 7;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(2, 4, 2, 4);
        formPanel.add(txtTelepon, gridBagConstraints);

        errTelepon.setText(" ");
        errTelepon.setForeground(new java.awt.Color(198, 40, 40));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 8;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(0, 4, 4, 4);
        formPanel.add(errTelepon, gridBagConstraints);

        lblProdi.setText("Program Studi");
        lblProdi.setDisplayedMnemonic('S');
        lblProdi.setLabelFor(cmbProdi);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 9;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(2, 4, 2, 12);
        formPanel.add(lblProdi, gridBagConstraints);

        cmbProdi.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-- Pilih Program Studi --", "Teknik Informatika", "Sistem Informasi", "Manajemen", "Akuntansi" }));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 9;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(2, 4, 2, 4);
        formPanel.add(cmbProdi, gridBagConstraints);

        errProdi.setText(" ");
        errProdi.setForeground(new java.awt.Color(198, 40, 40));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 10;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(0, 4, 4, 4);
        formPanel.add(errProdi, gridBagConstraints);

        lblPesan.setText(" ");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 11;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(8, 4, 0, 4);
        formPanel.add(lblPesan, gridBagConstraints);

        getContentPane().add(formPanel, java.awt.BorderLayout.CENTER);

        tombolPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 20, 16, 20));
        tombolPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 8, 0));

        btnBatal.setText("Batal");
        btnBatal.setMnemonic('B');
        btnBatal.setBackground(new java.awt.Color(198, 40, 40));
        btnBatal.setForeground(new java.awt.Color(255, 255, 255));
        btnBatal.addActionListener(this::btnBatalActionPerformed);
        tombolPanel.add(btnBatal);

        btnDaftar.setText("Daftar");
        btnDaftar.setMnemonic('D');
        btnDaftar.setBackground(new java.awt.Color(46, 125, 50));
        btnDaftar.setForeground(new java.awt.Color(255, 255, 255));
        btnDaftar.addActionListener(this::btnDaftarActionPerformed);
        tombolPanel.add(btnDaftar);

        getContentPane().add(tombolPanel, java.awt.BorderLayout.PAGE_END);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtNpmKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtNpmKeyTyped
        char karakter = evt.getKeyChar();
        boolean penuh = txtNpm.getText().length() >= 10 && txtNpm.getSelectedText() == null;
        if (!Character.isISOControl(karakter) && (!Character.isDigit(karakter) || penuh)) {
            evt.consume();
        }
    }//GEN-LAST:event_txtNpmKeyTyped

    private void txtTeleponKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtTeleponKeyTyped
        char karakter = evt.getKeyChar();
        boolean penuh = txtTelepon.getText().length() >= 13 && txtTelepon.getSelectedText() == null;
        if (!Character.isISOControl(karakter) && (!Character.isDigit(karakter) || penuh)) {
            evt.consume();
        }
    }//GEN-LAST:event_txtTeleponKeyTyped

    private void txtEmailFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtEmailFocusLost
        if (!evt.isTemporary() && evt.getOppositeComponent() != btnBatal) {
            tandai(txtEmail, errEmail, Validator.email(txtEmail.getText().trim()));
        }
    }//GEN-LAST:event_txtEmailFocusLost

    private void btnDaftarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDaftarActionPerformed
        javax.swing.JComponent[] isian = {txtNama, txtNpm, txtEmail, txtTelepon, cmbProdi};
        javax.swing.JLabel[] label = {errNama, errNpm, errEmail, errTelepon, errProdi};
        String[] pesan = {
            Validator.nama(txtNama.getText().trim()),
            Validator.npm(txtNpm.getText().trim()),
            Validator.email(txtEmail.getText().trim()),
            Validator.telepon(txtTelepon.getText().trim()),
            Validator.programStudi(cmbProdi.getSelectedIndex())
        };
        
        int jumlah = 0;
        javax.swing.JComponent pertama = null;
        for (int i = 0; i < isian.length; i++) {
            tandai(isian[i], label[i], pesan[i]);
            if (!pesan[i].isEmpty()) {
                jumlah++;
                if (pertama == null) {
                    pertama = isian[i];
                }
            }
        }
        
        if (jumlah > 0) {
            lblPesan.setForeground(new java.awt.Color(198, 40, 40));
            lblPesan.setText("Ada " + jumlah + " isian yang perlu diperbaiki.");
            pertama.requestFocusInWindow();
        } else {
            lblPesan.setForeground(new java.awt.Color(46, 125, 50));
            lblPesan.setText("Data berhasil divalidasi.");
        }
    }//GEN-LAST:event_btnDaftarActionPerformed

    private void btnBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBatalActionPerformed
        boolean adaData = !txtNama.getText().isEmpty() || !txtNpm.getText().isEmpty()
                || !txtEmail.getText().isEmpty() || !txtTelepon.getText().isEmpty()
                || cmbProdi.getSelectedIndex() > 0;
        if (adaData && javax.swing.JOptionPane.showConfirmDialog(this,
                "Kosongkan semua isian?", "Konfirmasi",
                javax.swing.JOptionPane.YES_NO_OPTION) != javax.swing.JOptionPane.YES_OPTION) {
            return;
        }
        txtNama.setText("");
        txtNpm.setText("");
        txtEmail.setText("");
        txtTelepon.setText("");
        cmbProdi.setSelectedIndex(0);
        tandai(txtNama, errNama, "");
        tandai(txtNpm, errNpm, "");
        tandai(txtEmail, errEmail, "");
        tandai(txtTelepon, errTelepon, "");
        tandai(cmbProdi, errProdi, "");
        lblPesan.setText(" ");
        txtNama.requestFocusInWindow();
    }//GEN-LAST:event_btnBatalActionPerformed

    /** Memberi garis merah pada isian dan menulis pesan di bawahnya. */
    private void tandai(javax.swing.JComponent isian, javax.swing.JLabel label, String pesan) {
        isian.putClientProperty("JComponent.outline", pesan.isEmpty() ? null : "error");
        label.setText(pesan.isEmpty() ? " " : pesan);
    }

    public static void main(String args[]) {
        com.formdev.flatlaf.FlatLightLaf.setup();
        java.awt.EventQueue.invokeLater(() -> new FormAnggotaPerpustakaan().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBatal;
    private javax.swing.JButton btnDaftar;
    private javax.swing.JComboBox<String> cmbProdi;
    private javax.swing.JLabel errEmail;
    private javax.swing.JLabel errNama;
    private javax.swing.JLabel errNpm;
    private javax.swing.JLabel errProdi;
    private javax.swing.JLabel errTelepon;
    private javax.swing.JPanel formPanel;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JLabel lblNama;
    private javax.swing.JLabel lblNpm;
    private javax.swing.JLabel lblPesan;
    private javax.swing.JLabel lblProdi;
    private javax.swing.JLabel lblTelepon;
    private javax.swing.JPanel tombolPanel;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtNama;
    private javax.swing.JTextField txtNpm;
    private javax.swing.JTextField txtTelepon;
    // End of variables declaration//GEN-END:variables
}
