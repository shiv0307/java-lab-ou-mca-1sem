import java.sql.*;

class CallableStatementDemo {
    public static void main(String[] args) {

        try {
            // Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Create Connection
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/college",
                    "root",
                    "root"
            );

            // Call Stored Procedure
            CallableStatement cs =
                    con.prepareCall("{call getAllStudents()}");

            ResultSet rs = cs.executeQuery();

            System.out.println("ID  Name   Course");
            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + "   " +
                                rs.getString("name") + "   " +
                                rs.getString("course")
                );
            }

            // Call Function
            CallableStatement cs1 =
                    con.prepareCall("{? = call getCourseById(?)}");

            cs1.registerOutParameter(1, Types.VARCHAR);
            cs1.setInt(2, 1);
            cs1.execute();

            System.out.println("\nCourse of Student ID 1: "
                    + cs1.getString(1));

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
