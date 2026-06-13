import java.sql.*;
public class JDBC {
    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/college", "root", "Pksah@321");
            System.out.println("Hello world!,Connection Successful");

        }
        catch(Exception e){
            System.out.println(e);
        }
}