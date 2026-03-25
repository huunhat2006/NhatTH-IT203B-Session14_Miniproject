package MiniprojectSS14;

import DataBase.DataBaseManage;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class BankManage {
    public static void trandsferMoney(String fromID, String toID, double amount) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(DataBaseManage.url, DataBaseManage.user, DataBaseManage.password);

            connection.setAutoCommit(false);
            String checkSql = "SELECT balance FROM Accounts WHERE Account_id = ?";
            try (PreparedStatement psCheck = connection.prepareStatement(checkSql)) {
                psCheck.setString(1, fromID);
                psCheck.setString(2, toID);
                psCheck.execute();
            }
        } catch (SQLException e) {

        }
    }

    public static void main(String[] args) {
        String fromID = "001";
        String toID = "002";
        double amount = 1000;

        trandsferMoney(fromID, toID, amount);
    }
}
