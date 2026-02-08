import java.sql.*;

class TransactionDemo {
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

            // Disable Auto Commit
            con.setAutoCommit(false);

            Statement stmt = con.createStatement();

            // Add batch statements
            stmt.addBatch(
                    "INSERT INTO student VALUES (10,'Arun','MCA')");
            stmt.addBatch(
                    "INSERT INTO student VALUES (11,'Kiran','MBA')");
            stmt.addBatch(
                    "UPDATE student SET course='M.Tech' WHERE id=10");

            // Execute batch
            stmt.executeBatch();

            // Commit transaction
            con.commit();

            System.out.println(
                    "Transaction completed successfully");

            con.close();

        } catch (Exception e) {
            System.out.println(e);
            try {
                // Rollback in case of error
                Connection con = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/college",
                        "root",
                        "root"
                );
                con.rollback();
            } catch (Exception ex) {
                System.out.println(ex);
            }
        }
    }
}
