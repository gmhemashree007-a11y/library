import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class update {
    public static void main(String[] args) throws Exception {
        String url="jdbc:mysql://localhost:3306/library_db";
        String username="root";
        String password="Hema@2004";
        String sql="update book set price=? where id=?";
        Connection c= DriverManager.getConnection(url,username,password);
        PreparedStatement p=c.prepareStatement(sql);
        p.setDouble(1,263);
        p.setInt(2,102);
        int n=p.executeUpdate();
        System.out.println(n+" data updated successfully");
    }
}
