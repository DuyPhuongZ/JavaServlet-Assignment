/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sample.utils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author Duy
 */
public class Utils {

    public static String getNumberFromString(String str) {
        String result = str.replaceAll("[^0-9]", "");
        return result;
    }

    public static String getCharacterFromString(String str) {
        String result = str.replaceAll("[^A-Za-z]", "");
        return result;
    }

    public static String generateID(String charPart, String numberPart) {
        int numPart = Integer.parseInt(numberPart) + 1;
        
        if (numPart < 10) {
            numberPart = "00" + numPart;
        } else if (numPart >= 10 && numPart < 100) {
            numberPart = "0" + numPart;
        } else {
            numberPart = numPart + "";
        }
        return charPart + numberPart;
    }

    public static void closeConnection(Connection conn, PreparedStatement ptm, ResultSet rs) throws SQLException {
        if (rs != null) {
            rs.close();
        }
        if (ptm != null) {
            ptm.close();
        }
        if (conn != null) {
            conn.close();
        }
    }

    public static void closeConnection(Connection conn, PreparedStatement ptm) throws SQLException {
        if (ptm != null) {
            ptm.close();
        }
        if (conn != null) {
            conn.close();
        }
    }
}
