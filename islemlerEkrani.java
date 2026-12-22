import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

public class islemlerEkrani extends javax.swing.JFrame {
    private Connection con = null;
    private Statement statement = null;
    private PreparedStatement preparedStatement = null;

    public islemlerEkrani() {
        initComponents();
        dbBilgileri();
        verileriGetir();
        kayitSayisi();
    }
private void idGuncelle() {
String url = "jdbc:mysql://" + databaseBilgileri.host + ":" + databaseBilgileri.port + "/" + databaseBilgileri.dbIsmi;
    try (Connection con = DriverManager.getConnection(url, databaseBilgileri.kullaniciAdi, databaseBilgileri.sifre)) {
        String numaraAta = "SET @num := 0;";
        String idUpdate = "UPDATE kayitlar SET id = @num := (@num + 1);";
        String idBaslat = "ALTER TABLE kayitlar AUTO_INCREMENT = 1;";
        // SQL sorgularýný sýrayla yürüt
        try (PreparedStatement numaraAtaCalistir = con.prepareStatement(numaraAta);
             PreparedStatement idUpdateCalistir = con.prepareStatement(idUpdate);
             PreparedStatement idBaslatCalistir = con.prepareStatement(idBaslat)) {
            numaraAtaCalistir.execute();
            idUpdateCalistir.execute();
            idBaslatCalistir.execute();
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">
    // ...
    // </editor-fold>

    private void temizle() {
        txKimlik.setText("");
        txAd.setText("");
        txSoyad.setText("");
        txDogumyeri.setText("");
        txDogumTarihi.setText("");
        cbKurs.setSelectedIndex(-1);
        txBasvuruTarihi.setText("");
        txtCepNo.setText("");
    }

private void kayitSayisi() {
    String url = "jdbc:mysql://localhost:3306/dershane";
    try (Connection connection = DriverManager.getConnection(url, databaseBilgileri.kullaniciAdi, databaseBilgileri.sifre)) {
        String sql = "SELECT COUNT(*) FROM kayitlar";
        try (Statement statement = connection.createStatement()) {
            ResultSet resultSet = statement.executeQuery(sql);
            if (resultSet.next()) {
                int kayitSayisi = resultSet.getInt(1);
                lbkayitsayisi.setText("Kayýt Sayýsý: " + kayitSayisi);
            }
        }
    } catch (Exception e) {
    }
}

private void dbBilgileri() {
  String url = "jdbc:mysql://" + databaseBilgileri.host + ":" + databaseBilgileri.port + "/"
            + databaseBilgileri.dbIsmi + "?useSSL=false&serverTimezone=UTC&characterEncoding=utf8";
    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        con = DriverManager.getConnection(url, databaseBilgileri.kullaniciAdi, databaseBilgileri.sifre);
        System.out.println("Baðlantý baþarýlý");
    } catch (ClassNotFoundException | SQLException e) {
        con = null;
        System.out.println("Baðlantý baþarýsýz");
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Baðlantý hatasý: " + e.getMessage());
    }
}
private void verileriGetir() {
    String sorgu = "Select * From kayitlar";
    try {
        DefaultTableModel model = (DefaultTableModel) kayitTablosu.getModel();
        model.setRowCount(0); // Eðer tabloda veri varsa önce tüm satýrlarý temizle
        statement = con.createStatement();
        ResultSet rs = statement.executeQuery(sorgu);
        while (rs.next()) {
            Object[] row = new Object[9];
            row[0] = rs.getInt("id");
            row[1] = rs.getString("tckimlik");
            row[2] = rs.getString("ad");
            row[3] = rs.getString("soyad");
            row[4] = rs.getString("dogumyeri");
            row[5] = rs.getString("dogumtarihi");
            row[6] = rs.getString("basvurulankurs");
            row[7] = rs.getString("basvurutarihi");
            row[8] = rs.getString("ceptelefonu");
            model.addRow(row);
        }
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Hata var.", "Hata!", JOptionPane.ERROR_MESSAGE);
        e.printStackTrace();
    }
}
private void aramaAlaniKeyReleased(java.awt.event.KeyEvent evt) {
    temizle();
    DefaultTableModel model = (DefaultTableModel) kayitTablosu.getModel();
    String ara = aramaAlani.getText();
    TableRowSorter<DefaultTableModel> tr = new TableRowSorter<>(model);
    kayitTablosu.setRowSorter(tr);
    tr.setRowFilter(RowFilter.regexFilter(ara));
}

private void kayitTablosuMouseClicked(java.awt.event.MouseEvent evt) {
    DefaultTableModel model = (DefaultTableModel) kayitTablosu.getModel();
    int secili_row = kayitTablosu.getSelectedRow();
    txKimlik.setText(model.getValueAt(secili_row, 1).toString());
    txAd.setText(model.getValueAt(secili_row, 2).toString());
    txSoyad.setText(model.getValueAt(secili_row, 3).toString());
    txDogumyeri.setText(model.getValueAt(secili_row, 4).toString());
    txDogumTarihi.setText(model.getValueAt(secili_row, 5).toString());
    cbKurs.setSelectedItem(model.getValueAt(secili_row, 6).toString());
    txBasvuruTarihi.setText(model.getValueAt(secili_row, 7).toString());
    txtCepNo.setText(model.getValueAt(secili_row, 8).toString());
}
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        aramaAlani = new javax.swing.JTextField();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel2 = new javax.swing.JLabel();
        txKimlik = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txAd = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txSoyad = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txDogumyeri = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txBasvuruTarihi = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        txtCepNo = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        txDogumTarihi = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        cbKurs = new javax.swing.JComboBox<>();
        btnKursiyerEkle = new javax.swing.JButton();
        btnKursiyerGuncelle = new javax.swing.JButton();
        btnKursiyerSil = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        kayitTablosu = new javax.swing.JTable();
        jSeparator2 = new javax.swing.JSeparator();
        lbkayitsayisi = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        lblogo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("ARA");

        aramaAlani.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel2.setText("T.C. Kimlik No");

        txKimlik.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setText("Ad");

        txAd.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel4.setText("Soyad");

        txSoyad.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel5.setText("Doðum Yeri");

        txDogumyeri.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel6.setText("Baþvuru Tarihi");

        txBasvuruTarihi.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel7.setText("Cep Telefonu");

        txtCepNo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel8.setText("Doðum Tarihi");

        txDogumTarihi.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel9.setText("Kurs Seçimi");

        cbKurs.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cbKurs.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Bilgisayar", "Gitar", "Futbol", "Halk Oyunlarý" }));
        cbKurs.setSelectedIndex(-1);

        btnKursiyerEkle.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        btnKursiyerEkle.setText("EKLE");
        btnKursiyerEkle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKursiyerEkleActionPerformed(evt);
            }
        });

        btnKursiyerGuncelle.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        btnKursiyerGuncelle.setText("GÜNCELLE");
        btnKursiyerGuncelle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKursiyerGuncelleActionPerformed(evt);
            }
        });

        btnKursiyerSil.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        btnKursiyerSil.setText("SÝL");
        btnKursiyerSil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKursiyerSilActionPerformed(evt);
            }
        });

        kayitTablosu.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "T.C. Kimlik No", "Ad", "Soyad", "Doðum Yeri", "Doðum Tarihi", "Baþvurulan Kurs", "Baþvuru Tarihi", "Cep Telefonu"
            }
        ));
        jScrollPane1.setViewportView(kayitTablosu);

        lbkayitsayisi.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblogo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addComponent(lblogo, javax.swing.GroupLayout.DEFAULT_SIZE, 176, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 8, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jSeparator2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 1151, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jSeparator1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 1151, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(2, 2, 2))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(aramaAlani))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txKimlik, javax.swing.GroupLayout.PREFERRED_SIZE, 253, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txAd, javax.swing.GroupLayout.PREFERRED_SIZE, 253, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel4)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txSoyad, javax.swing.GroupLayout.PREFERRED_SIZE, 253, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel5)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txDogumyeri, javax.swing.GroupLayout.PREFERRED_SIZE, 253, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel8)
                            .addComponent(jLabel9)
                            .addComponent(jLabel6)
                            .addComponent(jLabel7))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtCepNo, javax.swing.GroupLayout.DEFAULT_SIZE, 253, Short.MAX_VALUE)
                            .addComponent(txBasvuruTarihi, javax.swing.GroupLayout.DEFAULT_SIZE, 253, Short.MAX_VALUE)
                            .addComponent(txDogumTarihi, javax.swing.GroupLayout.DEFAULT_SIZE, 253, Short.MAX_VALUE)
                            .addComponent(cbKurs, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(btnKursiyerEkle, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnKursiyerGuncelle, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 161, Short.MAX_VALUE)
                            .addComponent(btnKursiyerSil, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lbkayitsayisi, javax.swing.GroupLayout.PREFERRED_SIZE, 227, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1150, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(aramaAlani, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel2)
                                .addComponent(txKimlik, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel3)
                                .addComponent(txAd, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel9)
                                .addComponent(cbKurs, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(18, 18, 18)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel4)
                                .addComponent(txSoyad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel6)
                                .addComponent(txBasvuruTarihi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(18, 18, 18)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel5)
                                .addComponent(txDogumyeri, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel7)
                                .addComponent(txtCepNo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel8)
                            .addComponent(txDogumTarihi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                            .addComponent(btnKursiyerEkle, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(btnKursiyerGuncelle, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(btnKursiyerSil)))
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 467, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lbkayitsayisi, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnKursiyerEkleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKursiyerEkleActionPerformed
idGuncelle();
DefaultTableModel model = (DefaultTableModel) kayitTablosu.getModel();
try {
    String tcKimlik = txKimlik.getText();
    String ad = txAd.getText();
    String soyad = txSoyad.getText();
    String dogumyeri = txDogumyeri.getText();
    String dogumtarihi = txDogumTarihi.getText();
    String kurs = cbKurs.getSelectedItem().toString();
    String basvuruTarihi = txBasvuruTarihi.getText();
    String cepTel = txtCepNo.getText();
    String sorgu = "INSERT INTO kayitlar (tckimlik, ad, soyad, dogumyeri, dogumtarihi, basvurulankurs, basvurutarihi, ceptelefonu) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
    preparedStatement = con.prepareStatement(sorgu);
    preparedStatement.setString(1, tcKimlik);
    preparedStatement.setString(2, ad);
    preparedStatement.setString(3, soyad);
    preparedStatement.setString(4, dogumyeri);
    preparedStatement.setString(5, dogumtarihi);
    preparedStatement.setString(6, kurs);
    preparedStatement.setString(7, basvuruTarihi);
    preparedStatement.setString(8, cepTel);
    int sonuc = preparedStatement.executeUpdate();
    if (sonuc > 0) {
        JOptionPane.showMessageDialog(this, "Kayýt eklendi");
        temizle();
        verileriGetir();
        kayitSayisi();
    } else {
        JOptionPane.showMessageDialog(this, "Kayýt eklenirken bir hata oluþtu", "Hata", JOptionPane.ERROR_MESSAGE);
    }
} catch (SQLException e) {
    e.printStackTrace();
    JOptionPane.showMessageDialog(this, "Baðlantýda hata var", "Hata", JOptionPane.ERROR_MESSAGE);
}
    }//GEN-LAST:event_btnKursiyerEkleActionPerformed

public static void main(String args[]) {
    /* Set the Nimbus look and feel */
    //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
    // Look and feel setting code (optional)
    //</editor-fold>

    /* Create and display the form */
    java.awt.EventQueue.invokeLater(new Runnable() {
        public void run() {
            new islemlerEkrani().setVisible(true);
        }
    });
}
    private void btnKursiyerGuncelleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKursiyerGuncelleActionPerformed
        // TODO add your handling code here:
        DefaultTableModel model = (DefaultTableModel) kayitTablosu.getModel();
    int selectedRow = kayitTablosu.getSelectedRow();
    try {
        String tcKimlik = txKimlik.getText();
        String ad = txAd.getText();
        String soyad = txSoyad.getText();
        String dogumyeri = txDogumyeri.getText();
        String dogumtarihi = txDogumTarihi.getText();
        String kurs = cbKurs.getSelectedItem().toString();
        String basvuruTarihi = txBasvuruTarihi.getText();
        String cepTel = txtCepNo.getText();
        String sorgu = "UPDATE kayitlar SET tckimlik=?, ad=?, soyad=?, dogumyeri=?, dogumtarihi=?, basvurulankurs=?, basvurutarihi=?, ceptelefonu=? WHERE id=?";
        try (PreparedStatement pstmt = con.prepareStatement(sorgu)) {
            pstmt.setString(1, tcKimlik);
            pstmt.setString(2, ad);
            pstmt.setString(3, soyad);
            pstmt.setString(4, dogumyeri);
            pstmt.setString(5, dogumtarihi);
            pstmt.setString(6, kurs);
            pstmt.setString(7, basvuruTarihi);
            pstmt.setString(8, cepTel);
            pstmt.setInt(9, (int) model.getValueAt(selectedRow, 0));
            int sonuc = pstmt.executeUpdate();
            if (sonuc > 0) {
                JOptionPane.showMessageDialog(this, "Kayýt güncellendi");
            } else {
                JOptionPane.showMessageDialog(this, "Kayýt güncellenemedi", "Hata", JOptionPane.ERROR_MESSAGE);
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Baðlantýda hata oluþtu", "Hata", JOptionPane.ERROR_MESSAGE);
    }
    temizle();
    verileriGetir();
    }//GEN-LAST:event_btnKursiyerGuncelleActionPerformed

    private void btnKursiyerSilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKursiyerSilActionPerformed
        // TODO add your handling code here:
        DefaultTableModel model = (DefaultTableModel) kayitTablosu.getModel();
    int selectedRow = kayitTablosu.getSelectedRow();
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Lütfen silinecek bir kayýt seçin.", "Hata", JOptionPane.ERROR_MESSAGE);
        return;
    }
    int confirm = JOptionPane.showConfirmDialog(this, "Seçili kaydý silmek istediðinize emin misiniz?", "Silme Onayý", JOptionPane.YES_NO_OPTION);
    if (confirm == JOptionPane.YES_OPTION) {
        try {
            statement = con.createStatement();
            int id = (int) model.getValueAt(selectedRow, 0);
            String sorgu = "DELETE FROM kayitlar WHERE id = " + id;
            int sonuc = statement.executeUpdate(sorgu);
            if (sonuc > 0) {
                JOptionPane.showMessageDialog(this, "Kayýt silindi", "Ýþlem Sonucu", JOptionPane.INFORMATION_MESSAGE);
                model.removeRow(selectedRow);
                idGuncelle();
                verileriGetir();
                temizle();
                kayitSayisi();
            } else {
                JOptionPane.showMessageDialog(this, "Kayýt silinemedi", "Hata", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Baðlantýda hata oluþtu", "Hata", JOptionPane.ERROR_MESSAGE);
        }
    }
    }//GEN-LAST:event_btnKursiyerSilActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField aramaAlani;
    private javax.swing.JButton btnKursiyerEkle;
    private javax.swing.JButton btnKursiyerGuncelle;
    private javax.swing.JButton btnKursiyerSil;
    private javax.swing.JComboBox<String> cbKurs;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JTable kayitTablosu;
    private javax.swing.JLabel lbkayitsayisi;
    private javax.swing.JLabel lblogo;
    private javax.swing.JTextField txAd;
    private javax.swing.JTextField txBasvuruTarihi;
    private javax.swing.JTextField txDogumTarihi;
    private javax.swing.JTextField txDogumyeri;
    private javax.swing.JTextField txKimlik;
    private javax.swing.JTextField txSoyad;
    private javax.swing.JTextField txtCepNo;
    // End of variables declaration//GEN-END:variables
}
