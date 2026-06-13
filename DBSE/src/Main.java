import java.sql.*;
public class Main {
    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/college", "root", "123456789Gaurav");
            System.out.println("Hello world!,Connection Successful");

        }
        catch(Exception e){
            System.out.println(e);
        }
    }
}