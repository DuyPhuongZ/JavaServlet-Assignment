/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sample.orderdetail;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import sample.product.ProductDTO;
import sample.utils.DBUtils;

/**
 *
 * @author Duy
 */
public class OrderDetailDAO {

    public static final String ADD = "INSERT INTO tblOrderDetail(orderID, pID, price, quantity) VALUES(?, ?, ?, ?)";
    public static final String GETORDERDETAIL = "SELECT orderID, pID, price, quantity FROM tblOrderDetail WHERE orderID = ?";
    public static final String REMOVE = "DELETE FROM tblOrderDetail WHERE orderID = ?";

    public final boolean add(OrderDetailDTO orderDetail) throws SQLException {
        boolean result = false;
        Connection conn = null;
        PreparedStatement ptm = null;
        try {
            conn = DBUtils.getConnection();
            if (conn != null) {
                ptm = conn.prepareStatement(ADD);
                ptm.setString(1, orderDetail.getOrderID());
                ptm.setString(2, orderDetail.getpID());
                ptm.setDouble(3, orderDetail.getPrice());
                ptm.setInt(4, orderDetail.getQuantity());
                result = ptm.executeUpdate() > 0;
            }
        } catch (Exception e) {
        } finally {
            if (ptm != null) {
                ptm.close();
            }
            if (conn != null) {
                conn.close();
            }
        }
        return result = true;
    }

    public ArrayList<OrderDetailDTO> getOrderDetailByOrderID(String orderID) throws SQLException {
        ArrayList<OrderDetailDTO> orderDetailList = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ptm = null;
        ResultSet rs = null;
        try {
            conn = DBUtils.getConnection();
            if (conn != null) {
                ptm = conn.prepareStatement(GETORDERDETAIL);
                ptm.setString(1, orderID);
                rs = ptm.executeQuery();
                while (rs.next()) {
                    String pID = rs.getString("pID");
                    double price = rs.getDouble("price");
                    int quantity = rs.getInt("quantity");
                    orderDetailList.add(new OrderDetailDTO(orderID, pID, price, quantity));
                }
            }
        } catch (Exception e) {
        } finally {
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
        return orderDetailList;
    }

    public boolean remove(String orderID) throws SQLException {
        boolean result = false;
        Connection conn = null;
        PreparedStatement ptm = null;
        try {
            conn = DBUtils.getConnection();
            if (conn != null) {
                ptm = conn.prepareStatement(REMOVE);
                ptm.setString(1, orderID);
                result = ptm.executeUpdate() > 0;
            }
        } catch (Exception e) {
        } finally {
            if (ptm != null) {
                ptm.close();
            }
            if (conn != null) {
                conn.close();
            }
        }
        return result;
    }
}
