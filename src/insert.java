import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class insert {
    public static void main(String[] args) throws Exception {
        String url="jdbc:mysql://localhost:3306/library_db";
        String username="root";
        String password="Hema@2004";
        String sql="insert into book values(?,?,?,?)";
        Connection c= DriverManager.getConnection(url,username,password);
        PreparedStatement p=c.prepareStatement(sql);
        p.setInt(1,107);
        p.setString(2,"Malegalali Madumagalu");
        p.setString(3,"Kuvempu");
        p.setDouble(4,540);
        int n=p.executeUpdate();
        System.out.println(n+" data inserted successfully");
    }
}
