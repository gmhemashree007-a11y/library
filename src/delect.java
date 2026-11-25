import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class delect {
    public static void main(String[] args) throws Exception{
        String url="jdbc:mysql://localhost:3306/library_db";
        String username="root";
        String password="Hema@2004";
        String sql="delete from book where id=?";
        Connection c= DriverManager.getConnection(url,username,password);
        PreparedStatement p=c.prepareStatement(sql);
        p.setInt(1,107);
        int n=p.executeUpdate();
        System.out.println(n+" data deleted successfully");
    }
}
