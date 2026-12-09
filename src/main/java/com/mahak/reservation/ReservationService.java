
package com.mahak.reservation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.UUID;

public class ReservationService {

    public static String bookTicket(
            String passengerName,
            int trainNumber,
            String classType,
            String journeyDate) {

        String findTrain =
                "SELECT train_name, source, destination " +
                "FROM trains WHERE train_number = ?";

        String insertReservation = """
            INSERT INTO reservations
            (pnr, passenger_name, train_number, train_name,
             class_type, journey_date, source, destination)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
            """;

        try (Connection connection = DBConnection.getConnection()) {

            String trainName;
            String source;
            String destination;

            try (PreparedStatement search =
                    connection.prepareStatement(findTrain)) {

                search.setInt(1, trainNumber);

                try (ResultSet result = search.executeQuery()) {

                    if (!result.next()) {
                        return null;
                    }

                    trainName = result.getString("train_name");
                    source = result.getString("source");
                    destination = result.getString("destination");
                }
            }

            String pnr = UUID.randomUUID()
                    .toString()
                    .replace("-", "")
                    .substring(0, 10)
                    .toUpperCase();

            try (PreparedStatement statement =
                    connection.prepareStatement(insertReservation)) {

                statement.setString(1, pnr);
                statement.setString(2, passengerName);
                statement.setInt(3, trainNumber);
                statement.setString(4, trainName);
                statement.setString(5, classType);
                statement.setString(6, journeyDate);
                statement.setString(7, source);
                statement.setString(8, destination);

                statement.executeUpdate();
            }

            return pnr;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
