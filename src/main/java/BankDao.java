import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;



    public class BankDao {

        public int createUser(String name, long phone, String email, int initialBalance) throws SQLException {
            String sql = "INSERT INTO users (name, phone, email, balance) VALUES (?, ?, ?, ?)";
            try (Connection conn = DatabaseConnection.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

                ps.setString(1, name);
                ps.setLong(2, phone);
                ps.setString(3, email);
                ps.setInt(4, initialBalance);
                ps.executeUpdate();

                try (ResultSet keys = ps.getGeneratedKeys()) {
                    if (keys.next()) {
                        return keys.getInt(1);
                    }
                }
            }
            throw new SQLException("Failed to create user in database.");
        }

        public UserDetails getUserById(int userId) throws SQLException {
            String sql = "SELECT id, name, phone, email, balance FROM users WHERE id = ?";
            try (Connection conn = DatabaseConnection.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, userId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) {
                        return null;
                    }
                    return new UserDetails(
                            rs.getString("name"),
                            rs.getInt("balance"),
                            rs.getLong("phone"),
                            rs.getString("email"),
                            rs.getInt("id")
                    );
                }
            }
        }

        public List<UserDetails> getAllUsers() throws SQLException {
            String sql = "SELECT id, name, phone, email, balance FROM users ORDER BY id";
            List<UserDetails> list = new ArrayList<>();

            try (Connection conn = DatabaseConnection.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    list.add(new UserDetails(
                            rs.getString("name"),
                            rs.getInt("balance"),
                            rs.getLong("phone"),
                            rs.getString("email"),
                            rs.getInt("id")
                    ));
                }
            }
            return list;
        }

        public boolean updateBalance(int userId, int newBalance) throws SQLException {
            String sql = "UPDATE users SET balance = ? WHERE id = ?";
            try (Connection conn = DatabaseConnection.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, newBalance);
                ps.setInt(2, userId);
                return ps.executeUpdate() > 0;
            }
        }
        public void recordTransaction(int userId, String txnType, int amount) throws SQLException {
            String sql = "INSERT INTO transactions (user_id, txn_type, amount) VALUES (?, ?, ?)";
            try (Connection conn = DatabaseConnection.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, userId);
                ps.setString(2, txnType);
                ps.setInt(3, amount);
                ps.executeUpdate();
            }
        }
    }

