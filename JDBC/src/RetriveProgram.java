import java.sql.*;

public class RetriveProgram {
    static void excute () {

    }
    public static void main(String[] args) {
        Connection con  = null;
        Statement stm = null;
        try {
            String url = "jdbc:mysql://localhost:3306/testdb";
            String user = "root";
            String password = "root";
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url, user, password);
          stm =   con.createStatement();

           ResultSet rs =  stm.executeQuery("select * from student");
           System.out.println("kjj");
            while(rs.next()) {
                int id = rs.getInt("id");
                String name  =  rs.getString(2);
                String age = rs.getString(3);
                String phoneNo = rs.getString(4);
                System.out.println(id + "  " + name +"  " + age +"  " + phoneNo);
            }

        } catch (Exception e) {
            System.out.println("Something went wrong");

        } finally {
            try {
                con.close();
            } catch ( SQLException e) {
                e.printStackTrace();
            }

        }
         ;

    }
    }

