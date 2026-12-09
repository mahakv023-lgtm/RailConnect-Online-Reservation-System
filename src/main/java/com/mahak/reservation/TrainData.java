
package com.mahak.reservation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class TrainData {

    public static void insertSampleTrains() {

        String sql = """
            INSERT OR IGNORE INTO trains
            (train_number, train_name, source, destination)
            VALUES (?, ?, ?, ?)
            """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            Object[][] trains = {
                {12001, "Shatabdi Express", "Bhopal", "New Delhi"},
                {12155, "Habibganj Express", "Bhopal", "Mumbai"},
                {12615, "Grand Trunk Express", "Chennai", "New Delhi"},
                {11057, "Amritsar Express", "Mumbai", "Amritsar"}
            };

            for (Object[] train : trains) {

                statement.setInt(1, (int) train[0]);
                statement.setString(2, (String) train[1]);
                statement.setString(3, (String) train[2]);
                statement.setString(4, (String) train[3]);

                statement.executeUpdate();
            }

            System.out.println("Sample trains inserted successfully!");

        } catch (SQLException e) {

            System.out.println("Error inserting train data!");
            e.printStackTrace();
        }
    }
}
