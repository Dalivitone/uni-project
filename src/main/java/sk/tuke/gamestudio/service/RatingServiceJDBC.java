package sk.tuke.gamestudio.service;

import sk.tuke.gamestudio.entity.Rating;

import java.sql.*;

public class RatingServiceJDBC implements RatingService {
    private static final String URL = "jdbc:postgresql://localhost/gamestudio";
    private static final String USER = "postgres";
    private static final String PASSWORD = "password";
    private static final String SELECT_ONE = "SELECT rating FROM rating WHERE game = ? AND player = ?";
    private static final String INSERT = "INSERT INTO rating (player, game, rating, rated_on) VALUES (?, ?, ?, ?)";
    private static final String UPDATE =  "UPDATE rating SET rating = ?, rated_on = ? WHERE player = ? AND game = ?";
    private static final String SELECT_AVG = "SELECT AVG(rating) FROM rating WHERE game = ?";
    private static final String DELETE = "DELETE FROM rating";

    @Override
    public void setRating(Rating rating) throws RatingException {
        try(Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement selectStatement = connection.prepareStatement(SELECT_ONE)) {
            selectStatement.setString(1, rating.getGame());
            selectStatement.setString(2, rating.getPlayer());
            try(ResultSet rs = selectStatement.executeQuery()) {
                if(rs.next()) {
                    try (PreparedStatement updateStatement = connection.prepareStatement(UPDATE)) {
                        updateStatement.setInt(1, rating.getRating());
                        updateStatement.setTimestamp(2, new Timestamp(rating.getRatedOn().getTime()));
                        updateStatement.setString(3, rating.getPlayer());
                        updateStatement.setString(4, rating.getGame());
                        updateStatement.executeUpdate();
                    }
                } else {
                    try(PreparedStatement insertStatement = connection.prepareStatement(INSERT)) {
                        insertStatement.setString(1, rating.getPlayer());
                        insertStatement.setString(2, rating.getGame());
                        insertStatement.setInt(3, rating.getRating());
                        insertStatement.setTimestamp(4, new Timestamp(rating.getRatedOn().getTime()));
                        insertStatement.executeUpdate();
                    }
                }
            }
        } catch (SQLException e) {
            throw new RatingException("Error saving rating", e);
        }
    }

    @Override
    public int getAverageRating(String game) throws RatingException {
        try(Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            PreparedStatement statement = connection.prepareStatement(SELECT_AVG)) {
            statement.setString(1, game);
            try(ResultSet rs = statement.executeQuery()) {
                if(rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch(SQLException e) {
            throw new RatingException("Error getting average rating", e);
        }
        return 0;
    }

    @Override
    public int getRating(String game, String player) throws RatingException {
        try(Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            PreparedStatement statement = connection.prepareStatement(SELECT_ONE)) {
            statement.setString(1, game);
            statement.setString(2, player);
            try(ResultSet rs = statement.executeQuery()) {
                if(rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch(SQLException e) {
            throw new RatingException("Error getting rating", e);
        }
        return 0;
    }

    @Override
    public void reset() throws RatingException {
        try(Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            Statement statement = connection.createStatement()) {
            statement.executeUpdate(DELETE);
        } catch(SQLException e) {
            throw new RatingException("Error deleting ratings", e);
        }
    }
}
