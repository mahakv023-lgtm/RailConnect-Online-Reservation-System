
package com.mahak.reservation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TrainSearch {

    public static void searchTrain(int trainNumber) {

        String sql = """
            SELECT * FROM trains
            WHERE train_number = ?
            """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, trainNumber);

            ResultSet result = statement.executeQuery();

            if (result.next()) {

                System.out.println("Train Found!");
                System.out.println("Train Number: "
                        + result.getInt("train_number"));

                System.out.println("Train Name: "
                        + result.getString("train_name"));

                System.out.println("Source: "
                        + result.getString("source"));

                System.out.println("Destination: "
                        + result.getString("destination"));

            } else {

                System.out.println("Train not found!");
            }

            result.close();

        } catch (SQLException e) {

            System.out.println("Error searching train!");
            e.printStackTrace();
        }
    }
}
