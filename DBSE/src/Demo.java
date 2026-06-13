import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Demo {
    public static void main(String args[]) throws Exception{
        String sql="select * from student";
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/college", "root", "123456789Gaurav");
        Statement st=con.createStatement();
        ResultSet rs=st.executeQuery(sql);

        while(rs.next()){
            String id=rs.getString(1);
            String name=rs.getString(2);
            String age=rs.getString(3);
            System.out.println(id+" "+name+" "+age);
        }
        con.close();
    }
}