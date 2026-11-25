import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class select {
    public static void main(String[] args) throws Exception {
        String url="jdbc:mysql://localhost:3306/library_db";
        String username="root";
        String password="Hema@2004";
        String sql="select * from book";
        Connection c= DriverManager.getConnection(url,username,password);
        PreparedStatement p=c.prepareStatement(sql);
        ResultSet r=p.executeQuery();
        while (r.next())
        {
            System.out.println("Book ID is: "+r.getInt("id"));
            System.out.println("Book name is: "+r.getString("bookname"));
            System.out.println("Author of the book is: "+r.getString("author"));
            System.out.println("Book price is: "+r.getDouble("price"));
        }
    }
}
