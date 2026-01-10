import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class SmallFormProject {
    static String url = "jdbc:mysql://localhost:3306/testdb";
    static String user = "root";
    static String password = "root";

    static void createform() {
        Connection con = null;
        PreparedStatement pmpt = null;
        try {
            Scanner sc = new Scanner(System.in);
            System.out.println("Welcome to the register form ......");
            con = DriverManager.getConnection(url, user, password);
            String query = "insert into student (name, age, phoneNo) values (?, ?, ?)";
            pmpt = con.prepareStatement(query);
            System.out.println("enter the student name");
            pmpt.setString(1, sc.next());
            System.out.println("enter the student age");
            pmpt.setInt(2, sc.nextInt());
            System.out.println("enter the student phoneNo");
            pmpt.setString(3, sc.next());
            pmpt.execute();
            System.out.println("Successfully register your form");
            con.close();
            pmpt.close();
            sc.close();
        } catch (Exception e) {
            System.out.println(" Something went wrong");
        }

    }

    static void updateform() {
        Connection con = null;
        PreparedStatement pmpt = null;
        try {
            Scanner sc = new Scanner(System.in);

            con = DriverManager.getConnection(url, user, password);
            System.out.println("edit to the register form ......");
            String query = "update student set name = ?,  age = ?, phoneNo = ? where id = ?";
            pmpt = con.prepareStatement(query);
            System.out.println("enter the student name");
            pmpt.setString(1, sc.next());
            System.out.println("enter the student age");
            pmpt.setInt(2, sc.nextInt());
            System.out.println("enter the student phoneNo");
            pmpt.setString(3, sc.next());
            System.out.println("enter the student id");
            pmpt.setInt(4, sc.nextInt());
            pmpt.executeUpdate();
            System.out.println("Successfully updated your form");
            con.close();
            pmpt.close();
            sc.close();
        } catch (Exception e) {
            System.out.println(" Something went wrong");
        }
    }

    static void viewDetails() {
        Connection con = null;
        PreparedStatement pmpt = null;
        try {
            Scanner sc = new Scanner(System.in);

            con = DriverManager.getConnection(url, user, password);
            System.out.println("view the your details ......");
            String query = "select * from student where id = ?";
            pmpt = con.prepareStatement(query);
            System.out.println("enter the student id");
            pmpt.setInt(1, sc.nextInt());
            ResultSet rs = pmpt.executeQuery();
            System.out.println("Successfully get your form details");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + "  " + rs.getString("name") +
                        "  " + rs.getString("age") + " " + rs.getString("phoneNo"));
            }
            con.close();
            pmpt.close();
            sc.close();
        } catch (Exception e) {
            System.out.println(" Something went wrong");
        }
    }

    static void deleteform() {
        Connection con = null;
        PreparedStatement pmpt = null;
        try {
            Scanner sc = new Scanner(System.in);

            con = DriverManager.getConnection(url, user, password);
            System.out.println("delete  your form ......");
            String query = "delete from student where id = ?";
            pmpt = con.prepareStatement(query);
            System.out.println("enter the student id");
            pmpt.setInt(1, sc.nextInt());
            pmpt.executeUpdate();
            System.out.println("Successfully delete your form details");
            con.close();
            pmpt.close();
            sc.close();
        } catch (Exception e) {
            System.out.println(" Something went wrong");
        }
    }


    public static void main(String[] args) {
        Scanner sci = new Scanner(System.in);
        while (true) {
            System.out.println("welcome to the form");
            System.out.println(" 1 . you want to register the form");
            System.out.println(" 2 . you want to edit the form");
            System.out.println(" 3 . you want to see your form Details");
            System.out.println(" 4 . you want to delete the form");

            int choice = sci.nextInt();

            switch (choice) {
                case 1:
                    createform();
                    break;
                case 2:
                    updateform();
                    break;
                case 3:
                    viewDetails();
                    break;
                case 4:
                    deleteform();
                    break;
                default:
                    System.out.println(" form page has 404 error try again later");
            }
            try {
                Thread.sleep(2000);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
