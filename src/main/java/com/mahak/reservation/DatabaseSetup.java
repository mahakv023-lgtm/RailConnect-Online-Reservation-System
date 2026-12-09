
package com.mahak.reservation;

import java.sql.Connection;
import java.sql.Statement;

public class DatabaseSetup {

    public static void createTables() {

        String usersTable = """
            CREATE TABLE IF NOT EXISTS users (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                username TEXT UNIQUE NOT NULL,
                password TEXT NOT NULL
            )
            """;

        String trainsTable = """
            CREATE TABLE IF NOT EXISTS trains (
                train_number INTEGER PRIMARY KEY,
                train_name TEXT NOT NULL,
                source TEXT NOT NULL,
                destination TEXT NOT NULL
            )
            """;

        String reservationsTable = """
            CREATE TABLE IF NOT EXISTS reservations (
                pnr TEXT PRIMARY KEY,
                passenger_name TEXT NOT NULL,
                train_number INTEGER NOT NULL,
                train_name TEXT NOT NULL,
                class_type TEXT NOT NULL,
                journey_date TEXT NOT NULL,
                source TEXT NOT NULL,
                destination TEXT NOT NULL,
                FOREIGN KEY (train_number)
                REFERENCES trains(train_number)
            )
            """;

        try (Connection connection = DBConnection.getConnection();
             Statement statement = connection.createStatement()) {

            statement.execute(usersTable);
            statement.execute(trainsTable);
            statement.execute(reservationsTable);

            System.out.println("Database connected successfully!");
            System.out.println("All tables created successfully!");

        } catch (Exception e) {
            System.out.println("Database setup failed!");
            e.printStackTrace();
        }
    }
}
