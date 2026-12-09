
package com.mahak.reservation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserService {

    public static boolean registerUser(
            String username, char[] password) {

        if (username == null || username.isBlank()
                || password == null || password.length == 0) {
            return false;
        }

        String sql = """
            INSERT INTO users (username, password)
            VALUES (?, ?)
            """;

        String hashedPassword = PasswordUtil.hashPassword(password);

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, username.trim());
            statement.setString(2, hashedPassword);

            statement.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Registration failed: " + e.getMessage());
            return false;
        }
    }

    public static boolean loginUser(
            String username, char[] password) {

        if (username == null || username.isBlank()
                || password == null || password.length == 0) {
            return false;
        }

        String sql = """
            SELECT password FROM users
            WHERE username = ?
            """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, username.trim());

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {
                    String storedPassword =
                            result.getString("password");

                    return PasswordUtil.verifyPassword(
                            password, storedPassword);
                }
            }

        } catch (SQLException e) {
            System.out.println("Login failed: " + e.getMessage());
        }

        return false;
    }
}
