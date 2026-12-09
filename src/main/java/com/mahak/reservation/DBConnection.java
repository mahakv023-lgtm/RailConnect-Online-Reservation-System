
package com.mahak.reservation;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
            "jdbc:sqlite:database/reservation.db";

    public static Connection getConnection()
            throws SQLException {

        try {
            Files.createDirectories(Path.of("database"));

            return DriverManager.getConnection(URL);

        } catch (IOException e) {

            throw new SQLException(
                "Unable to create database directory.", e
            );
        }
    }
}
