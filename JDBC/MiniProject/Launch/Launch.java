package JDBC.MiniProject.Launch;

import JDBC.MiniProject.Logic.Logic;

import java.sql.SQLException;

public class Launch {
    public static void main(String[] args) throws SQLException {
        Logic logic = new Logic();

        logic.doStart();
    }

}
