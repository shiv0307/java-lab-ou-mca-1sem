import java.sql.*;

class JDBCDemo {
    public static void main(String[] args) {

        try {
            // Step 1: Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 2: Create Connection
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/college",
                    "root",
                    "root"
            );

            Statement stmt = con.createStatement();

            // INSERT
            String insert =
                    "INSERT INTO student VALUES (1,'Ramesh','MCA')";
            stmt.executeUpdate(insert);

            // UPDATE
            String update =
                    "UPDATE student SET course='MBA' WHERE id=1";
            stmt.executeUpdate(update);

            // DELETE
            String delete =
                    "DELETE FROM student WHERE id=1";
            stmt.executeUpdate(delete);

            // SELECT
            ResultSet rs =
                    stmt.executeQuery("SELECT * FROM student");

            System.out.println("ID  Name   Course");
            while (rs.next()) {
                System.out.println(
                        rs.getInt(1) + "   " +
                                rs.getString(2) + "   " +
                                rs.getString(3)
                );
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
