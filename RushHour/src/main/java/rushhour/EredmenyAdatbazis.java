package rushhour;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class EredmenyAdatbazis {
    private static final Logger log = LoggerFactory.getLogger(EredmenyAdatbazis.class);
    private final String url;

    public EredmenyAdatbazis() { this("jdbc:sqlite:rushhour.db"); }
    public EredmenyAdatbazis(String url) {
        this.url = url;
        createTable();
    }

    private Connection connect() throws SQLException { return DriverManager.getConnection(url); }

    private void createTable() {
        String sql = "CREATE TABLE IF NOT EXISTS scores (name TEXT PRIMARY KEY, wins INTEGER NOT NULL)";
        try (Connection connection = connect(); Statement statement = connection.createStatement()) {
            statement.execute(sql);
        } catch (SQLException exception) {
            log.error("Could not create score table", exception);
        }
    }

    public void addWin(String name) {
        String update = "INSERT INTO scores(name, wins) VALUES(?, 1) "
                + "ON CONFLICT(name) DO UPDATE SET wins = wins + 1";
        try (Connection connection = connect(); PreparedStatement statement = connection.prepareStatement(update)) {
            statement.setString(1, name);
            statement.executeUpdate();
        } catch (SQLException exception) {
            log.error("Could not save score", exception);
        }
    }

    public void printTop() {
        String sql = "SELECT name, wins FROM scores ORDER BY wins DESC LIMIT 10";
        System.out.println("--- HIGH SCORES ---");
        try (Connection connection = connect(); Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery(sql)) {
            int place = 1;
            while (result.next()) {
                System.out.println(place++ + ". " + result.getString("name") + " - "
                        + result.getInt("wins") + " wins");
            }
        } catch (SQLException exception) {
            log.error("Could not read scores", exception);
        }
    }
}
