/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sample.order;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import sample.utils.DBUtils;
import sample.utils.Utils;

/**
 *
 * @author Duy
 */
public class OrderDAO {

    private static final String ADD = "INSERT INTO tblOrder (orderID, userID, date, total) VALUES(?, ?, ?, ?)";
    private static final String REMOVE = "DELETE FROM tblOrder WHERE orderID = ?";
    private static final String ORDER_LIST = "SELECT orderID, userID, date, total FROM tblOrder";
    private static final String LAST_ORDER = "SELECT TOP 1 orderID, userID, date, total FROM tblOrder ORDER BY orderID DESC";
    private static final String FIND_ORDER_BY_ID = "SELECT orderID, userID, date, total FROM tblOrder WHERE orderID = ?";
    private static final String TOTAL_ORDER = "SELECT COUNT(*) as totalOrder FROM tblOrder";
    private static final String TOTAL_ORDER_TODAY = "SELECT COUNT(*) as totalOrder FROM tblOrder WHERE CAST([date] AS DATE) = CAST(GETDATE() AS DATE)";
    private static final String TOTAL_REVENUE = "SELECT ISNULL(SUM(total), 0) AS totalRevenue FROM tblOrder";
    private static final String TOTAL_REVENUE_TODAY = "SELECT ISNULL(SUM(total), 0) AS totalRevenue FROM tblOrder WHERE CAST([date] AS DATE) = CAST(GETDATE() AS DATE)";
    private static final String ORDER_LIST_BY_USERID = "SELECT orderID, userID, date, total FROM tblOrder WHERE userID = ?";

    public ArrayList<OrderDTO> getOrderList() throws SQLException {
        ArrayList<OrderDTO> orderList = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ptm = null;
        ResultSet rs = null;
        try {
            conn = DBUtils.getConnection();
            if (conn != null) {
                ptm = conn.prepareStatement(ORDER_LIST);
                rs = ptm.executeQuery();
                while (rs.next()) {
                    String orderID = rs.getString("orderID");
                    String userID = rs.getNString("userID");
                    LocalDate date = rs.getDate("date").toLocalDate();
                    int total = rs.getInt("total");
                    orderList.add(new OrderDTO(orderID, userID, date, total));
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
        return orderList;
    }

    public ArrayList<OrderDTO> getOrderListByUserID(String id) throws SQLException {
        ArrayList<OrderDTO> orderList = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ptm = null;
        ResultSet rs = null;
        try {
            conn = DBUtils.getConnection();
            if (conn != null) {
                ptm = conn.prepareStatement(ORDER_LIST_BY_USERID);
                ptm.setString(1, id);
                rs = ptm.executeQuery();
                while (rs.next()) {
                    String orderID = rs.getString("orderID");
                    String userID = rs.getNString("userID");
                    LocalDate date = rs.getDate("date").toLocalDate();
                    int total = rs.getInt("total");
                    orderList.add(new OrderDTO(orderID, userID, date, total));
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
        return orderList;
    }

    public OrderDTO getLastOrder() throws SQLException {
        OrderDTO order = null;
        Connection conn = null;
        PreparedStatement ptm = null;
        ResultSet rs = null;
        try {
            conn = DBUtils.getConnection();
            ptm = conn.prepareStatement(LAST_ORDER);
            rs = ptm.executeQuery();
            if (rs.next()) {
                String orderID = rs.getString("orderID");
                String userID = rs.getNString("userID");
                LocalDate date = rs.getDate("date").toLocalDate();
                double total = rs.getDouble("total");
                order = new OrderDTO(orderID, userID, date, total);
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
        return order;
    }

    public OrderDTO findOrderByOrderID(String orderID) throws SQLException {
        OrderDTO order = null;
        Connection conn = null;
        PreparedStatement ptm = null;
        ResultSet rs = null;
        try {
            conn = DBUtils.getConnection();
            if (conn != null) {
                ptm = conn.prepareStatement(FIND_ORDER_BY_ID);
                ptm.setString(1, orderID);
                rs = ptm.executeQuery();
                if (rs.next()) {
                    String userID = rs.getString("userID");
                    LocalDate date = rs.getDate("date").toLocalDate();
                    double total = rs.getDouble("total");
                    order = new OrderDTO(orderID, userID, date, total);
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
        return order;
    }

    public boolean add(OrderDTO newOrder) throws SQLException {
        boolean checkAdd = false;
        Connection conn = null;
        PreparedStatement ptm = null;
        try {
            conn = DBUtils.getConnection();
            if (conn != null) {
                ptm = conn.prepareStatement(ADD);
                ptm.setString(1, newOrder.orderID);
                ptm.setString(2, newOrder.userID);
                ptm.setDate(3, java.sql.Date.valueOf(newOrder.date));
                ptm.setDouble(4, newOrder.getTotal());
                checkAdd = ptm.executeUpdate() > 0;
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
        return checkAdd;
    }

    public OrderDTO removeByOrderID(String orderID) throws SQLException {
        OrderDTO removeOrder = null;
        Connection conn = null;
        PreparedStatement ptm = null;
        try {
            removeOrder = findOrderByOrderID(orderID);
            if (removeOrder != null) {
                conn = DBUtils.getConnection();
                if (conn != null) {
                    ptm = conn.prepareStatement(REMOVE);
                    ptm.setString(1, orderID);
                    boolean result = ptm.executeUpdate() > 0;
                }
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
        return removeOrder;
    }

    public int getTotalOrder() throws SQLException {
        int result = 0;
        Connection conn = null;
        PreparedStatement ptm = null;
        ResultSet rs = null;
        try {
            conn = DBUtils.getConnection();
            if (conn != null) {
                ptm = conn.prepareStatement(TOTAL_ORDER);
                rs = ptm.executeQuery();
                if (rs.next()) {
                    result = rs.getInt("totalOrder");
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
        return result;
    }

    public int getTotalOrderToday() throws SQLException {
        int result = 0;
        Connection conn = null;
        PreparedStatement ptm = null;
        ResultSet rs = null;
        try {
            conn = DBUtils.getConnection();
            if (conn != null) {
                ptm = conn.prepareStatement(TOTAL_ORDER_TODAY);
                rs = ptm.executeQuery();
                if (rs.next()) {
                    result = rs.getInt("totalOrder");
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
        return result;
    }

    public int getTotalRevenue() throws SQLException {
        int result = 0;
        Connection conn = null;
        PreparedStatement ptm = null;
        ResultSet rs = null;
        try {
            conn = DBUtils.getConnection();
            if (conn != null) {
                ptm = conn.prepareStatement(TOTAL_REVENUE);
                rs = ptm.executeQuery();
                if (rs.next()) {
                    result = rs.getInt("totalRevenue");
                }
            }
        } catch (Exception e) {
            // Bạn có thể log e ở đây
            e.printStackTrace();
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
        return result;
    }

    public int getTotalRevenueToday() throws SQLException {
        int result = 0;
        Connection conn = null;
        PreparedStatement ptm = null;
        ResultSet rs = null;
        try {
            conn = DBUtils.getConnection();
            if (conn != null) {
                ptm = conn.prepareStatement(TOTAL_REVENUE_TODAY);
                rs = ptm.executeQuery();
                if (rs.next()) {
                    result = rs.getInt("totalRevenue");
                }
            }
        } catch (Exception e) {
            // Bạn có thể log e ở đây
            e.printStackTrace();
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
        return result;
    }
}
