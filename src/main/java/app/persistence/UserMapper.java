package app.persistence;

import app.entities.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserMapper
{
    public static User login(String username, String password) {
        User user = null;

        String query = "SELECT * FROM users WHERE username = ? AND password = ?";

        try {
            Connection connection = ConnectionPool.getInstance().getConnection();
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                // WUHU vi har fundet match!
                user = new User(username, password);
            }
            else
            {
                // fejl håndtér at der ikke er fundet nogen forekomst med det pågældende navn og kode i databasen.
            }
        } catch (Exception e) {

            // 2- send fejlbesked.

            e.printStackTrace();
        }

        return user;
    }
}
