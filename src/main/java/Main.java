import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main extends UdetailFilling {
    public static void main(String[] args) {
        UdetailFilling udetailFilling = new UdetailFilling();

        DatabaseConnection databaseConnection = new DatabaseConnection();
        try (Connection conn = DatabaseConnection.getConnection()) {
            System.out.println("Connected to MySQL successfully!");
        } catch (SQLException e) {
            System.out.println("Database connection failed: " + e.getMessage());
        }

        Scanner scanner = new Scanner(System.in);
        for (int i = -1; i <0 ; i--) {
            udetailFilling.setUserDetails();
            System.out.println(" ");

            i  = udetailFilling.readInt("enter -1 if u want to continue");
        }


     
    }
}
