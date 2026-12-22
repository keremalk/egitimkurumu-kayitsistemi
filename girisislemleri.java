import java.sql.*;
import javax.swing.JOptionPane;

public class girisislemleri {
    private Connection con=null;
    private Statement statement=null;
    private PreparedStatement prePreparedStatement=null;

    public boolean girisYap(String kullaniciAdi, String sifre){
        try {
            String sorgu="SELECT * FROM adminler WHERE kullaniciAdi = ? AND sifre = ?";
            prePreparedStatement = con.prepareStatement(sorgu);
            prePreparedStatement.setString(1, kullaniciAdi);
            prePreparedStatement.setString(2, sifre);
            ResultSet rs=prePreparedStatement.executeQuery();
            return rs.next();
        } catch (SQLException ex) {
            System.out.println("Baðlantýda hata var.");
            return false;
        }
    }
    public girisislemleri(){
    String url = "jdbc:mysql://" + databaseBilgileri.host + ":" + databaseBilgileri.port + "/" + databaseBilgileri.dbIsmi;
    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
    } catch (ClassNotFoundException e) {
        JOptionPane.showMessageDialog(null, "Veri tabaný driver'ý bulunamadý.", "Hata", JOptionPane.ERROR_MESSAGE);
    }
    try {
        con = DriverManager.getConnection(url, databaseBilgileri.kullaniciAdi, databaseBilgileri.sifre);
        System.out.println("Baðlantý baþarýlý");
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Veri tabaný baðlantýsýný kontrol ediniz.", "Hata", JOptionPane.ERROR_MESSAGE);
        System.exit(0);
    }
}
}