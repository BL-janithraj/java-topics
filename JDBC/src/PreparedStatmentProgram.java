import java.sql.*;

public class PreparedStatmentProgram {

    static void deleteMethod() {
        Connection con = null;
        PreparedStatement pmt = null;

        try {
            String url = "jdbc:mysql://localhost:3306/testdb";
            String user = "root";
            String password = "root";
            con = DriverManager.getConnection(url, user, password);
            pmt = con.prepareStatement("delete from student where id = ?");
            pmt.setInt(1, 1);
            pmt.executeUpdate();
            System.out.println("Succesfully delete the datas");


        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                if (con != null) {
                    con.close();
                }

                if (pmt != null) {
                    pmt.close();
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }



    static void updateMethod() {
        Connection con = null;
        PreparedStatement pmt = null;

        try {
            String url = "jdbc:mysql://localhost:3306/testdb";
            String user = "root";
            String password = "root";
            con = DriverManager.getConnection(url, user, password);
            pmt = con.prepareStatement("update student set name = ?, age = ?, phoneNo = ? where id = ?");
            pmt.setString(1, "kumar");
            pmt.setString(2, "25");
            pmt.setString(3, "9874561230");
            pmt.setInt(4, 1);
            pmt.executeUpdate();
            System.out.println("Succesfully updated the datas");


        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                if (con != null) {
                    con.close();
                }

                if (pmt != null) {
                    pmt.close();
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    static void normalStatementMethod() {
        Connection con = null;
        // PreparedStatement  psmt = null;
        Statement stm = null;
        try {
          Class.forName("com.mysql.cj.jdbc.Driver");
            String url = "jdbc:mysql://localhost:3306/testdb";
            String user = "root";
            String password = "root";
            con = DriverManager.getConnection(url, user, password);
            stm =  con.createStatement();
            stm.execute("insert into student (name, age, phoneNo) values ('vengi', 25, 987654320)");
            System.out.println(" by using statement we insert the data");

        } catch (Exception e) {
            System.out.println("Somenthing Went wrong");
        }  finally {
            try {
                if(con!=null) {
                    con.close();
                }

                if(stm!=null) {
                    stm.close();
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    static void preparedStatement() {
        Connection con = null;
        PreparedStatement  psmt = null;
        try {

            String url = "jdbc:mysql://localhost:3306/testdb";
            String user = "root";
            String password = "root";

            con = DriverManager.getConnection(url, user, password);
            psmt = con.prepareStatement("insert into student (name, age, phoneNo) values (?, ?, ?)");
            psmt.setString(1, "sentamil");
            psmt.setString(2, "28");
            psmt.setString(3, "958574635246");
            psmt.execute();

            System.out.println(" by using prepared statement we insert the data");

        } catch (Exception e) {
            System.out.println("Somenthing Went wrong");
        }  finally {
            try {
                if(con!=null) {
                    con.close();
                }

                if(psmt!=null) {
                    psmt.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }


        }
    }

    public static void main(String[] args) {
       // PreparedStatmentProgram.normalStatementMethod();
      //  PreparedStatmentProgram.preparedStatement();
      //  PreparedStatmentProgram.updateMethod();
        PreparedStatmentProgram.deleteMethod();

    }
}
