/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sample.product;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import sample.utils.DBUtils;

/**
 *
 * @author Duy
 */
public class ProductDAO {

    private static final String GET_PRODUCT_BY_ID = "SELECT pID, name, price, quantity FROM tblProduct WHERE pID = ?";
    private static final String ADD = "INSERT INTO tblProduct (pID, name, price, quantity) VALUES(?, ?, ?, ?)";
    private static final String UPDATE = "UPDATE tblProduct SET name = ?, price = ?, quantity = ? WHERE pID = ?";
    private static final String DELETE = "DELETE FROM tblProduct WHERE pID = ?";
    private static final String UPDATEQUANTITY = "UPDATE tblProduct SET quantity = ? WHERE pID = ?";
    private static final String GET_CURRENT_QUANTITY = "SELECT quantity FROM tblProduct WHERE pID = ?";
    private static final String PRODUCTLIST = "SELECT pID, name, price, quantity FROM tblProduct";
    private static final String GET_LAST_PRODUCT = "SELECT TOP 1 pID, name, price, quantity FROM tblProduct ORDER BY pID DESC";
    private static final String SEARCH_BY_ID = "SELECT pID, name, price, quantity FROM tblProduct WHERE pID = ?";
    private static final String SEARCH_BY_NAME = "SELECT pID, name, price, quantity FROM tblProduct WHERE name LIKE ?";
    private static final String PAGING_PRODUCT_LIST = "SELECT * FROM tblProduct ORDER BY pID OFFSET ? ROWS FETCH NEXT ? ROWS ONLY";
    private static final String PAGING_SEARCH_BY_ID_PRODUCT_LIST = "SELECT * FROM tblProduct WHERE pID = ? ORDER BY pID OFFSET ? ROWS FETCH NEXT ? ROWS ONLY";
    private static final String PAGING_SEARCH_BY_NAME_PRODUCT_LIST = "SELECT * FROM tblProduct WHERE name LIKE ? ORDER BY pID OFFSET ? ROWS FETCH NEXT ? ROWS ONLY";
    private static final String COUNT_TOTAL_PRODUCTS = "SELECT COUNT(*) as total FROM tblProduct";

    public ArrayList<ProductDTO> getProductList() throws SQLException {
        ArrayList<ProductDTO> productList = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ptm = null;
        ResultSet rs = null;
        try {
            conn = DBUtils.getConnection();
            if (conn != null) {
                ptm = conn.prepareStatement(PRODUCTLIST);
                rs = ptm.executeQuery();
                while (rs.next()) {
                    String pID = rs.getString("pID");
                    String name = rs.getNString("name");
                    double price = rs.getDouble("price");
                    int quantity = rs.getInt("quantity");
                    productList.add(new ProductDTO(pID, name, price, quantity));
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
        return productList;
    }

    public boolean add(ProductDTO newProduct) throws SQLException {
        boolean result = false;
        Connection conn = null;
        PreparedStatement ptm = null;
        try {
            conn = DBUtils.getConnection();
            if (conn != null) {
                ptm = conn.prepareStatement(ADD);
                ptm.setString(1, newProduct.getId());
                ptm.setString(2, newProduct.getName());
                ptm.setDouble(3, newProduct.getPrice());
                ptm.setInt(4, newProduct.getQuantity());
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

    public ProductDTO deleteProduct(String pID) throws SQLException {
        ProductDTO deleteProduct = null;
        Connection conn = null;
        PreparedStatement ptm = null;
        try {
            conn = DBUtils.getConnection();
            if (conn != null) {
                deleteProduct = getProductByID(pID);
                ptm = conn.prepareStatement(DELETE);
                ptm.setString(1, pID);
                if (!(ptm.executeUpdate() > 0)) {
                    deleteProduct = null;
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
        return deleteProduct;
    }

    public int getCurrentQuantity(String pID) throws SQLException {
        int quantity = 0;
        Connection conn = null;
        PreparedStatement ptm = null;
        ResultSet rs = null;
        try {
            conn = DBUtils.getConnection();
            if (conn != null) {
                ptm = conn.prepareStatement(GET_CURRENT_QUANTITY);
                ptm.setString(1, pID);
                rs = ptm.executeQuery();
                if (rs.next()) {
                    quantity = rs.getInt("quantity");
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
        return quantity;
    }

    public ProductDTO getProductByID(String pID) throws SQLException {
        ProductDTO product = null;
        Connection conn = null;
        PreparedStatement ptm = null;
        ResultSet rs = null;
        try {
            conn = DBUtils.getConnection();
            if (conn != null) {
                ptm = conn.prepareStatement(GET_PRODUCT_BY_ID);
                ptm.setString(1, pID);
                rs = ptm.executeQuery();
                if (rs.next()) {
                    pID = rs.getString("pID");
                    String name = rs.getString("name");
                    double price = rs.getDouble("price");
                    int quantity = rs.getInt("quantity");
                    product = new ProductDTO(pID, name, price, quantity);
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
        return product;
    }

    public boolean updateQuantityByID(String pID, int quantity) throws SQLException {
        boolean result = false;
        Connection conn = null;
        PreparedStatement ptm = null;
        try {
            conn = DBUtils.getConnection();
            if (conn != null) {
                ptm = conn.prepareStatement(UPDATEQUANTITY);
                ptm.setInt(1, getCurrentQuantity(pID) - quantity);
                ptm.setString(2, pID);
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

    public boolean deactiveProductByID(String pID) throws SQLException {
        boolean result = false;
        Connection conn = null;
        PreparedStatement ptm = null;
        try {
            conn = DBUtils.getConnection();
            if (conn != null) {
                ptm = conn.prepareStatement(UPDATEQUANTITY);
                ptm.setInt(1, 0);
                ptm.setString(2, pID);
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

    public boolean restoreQuantityByID(String pID, int quantity) throws SQLException {
        boolean result = false;
        Connection conn = null;
        PreparedStatement ptm = null;
        try {
            conn = DBUtils.getConnection();
            if (conn != null) {
                ptm = conn.prepareStatement(UPDATEQUANTITY);
                ptm.setInt(1, getCurrentQuantity(pID) + quantity);
                ptm.setString(2, pID);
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

    public boolean updateProduct(ProductDTO updateProduct) throws SQLException {
        boolean result = false;
        Connection conn = null;
        PreparedStatement ptm = null;
        try {
            conn = DBUtils.getConnection();
            if (conn != null) {
                ptm = conn.prepareStatement(UPDATE);
                ptm.setString(1, updateProduct.getName());
                ptm.setDouble(2, updateProduct.getPrice());
                ptm.setInt(3, updateProduct.getQuantity());
                ptm.setString(4, updateProduct.getId());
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

    public ProductDTO getLastProduct() throws SQLException {
        ProductDTO product = null;
        Connection conn = null;
        PreparedStatement ptm = null;
        ResultSet rs = null;
        try {
            conn = DBUtils.getConnection();
            if (conn != null) {
                ptm = conn.prepareStatement(GET_LAST_PRODUCT);
                rs = ptm.executeQuery();
                if (rs.next()) {
                    String id = rs.getString("pID");
                    String name = rs.getNString("name");
                    double price = rs.getDouble("price");
                    int quantity = rs.getInt("quantity");
                    product = new ProductDTO(id, name, price, quantity);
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
        return product;
    }

    public ArrayList<ProductDTO> searchProductByID(String search) throws SQLException {
        ArrayList<ProductDTO> productList = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ptm = null;
        ResultSet rs = null;
        try {
            conn = DBUtils.getConnection();
            if (conn != null) {
                ptm = conn.prepareStatement(SEARCH_BY_ID);
                ptm.setString(1, search);
                rs = ptm.executeQuery();
                while (rs.next()) {
                    String pID = rs.getString("pID");
                    String name = rs.getNString("name");
                    double price = rs.getDouble("price");
                    int quantity = rs.getInt("quantity");
                    productList.add(new ProductDTO(pID, name, price, quantity));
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
        return productList;
    }

    public ArrayList<ProductDTO> searchProductByName(String search) throws SQLException {
        ArrayList<ProductDTO> productList = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ptm = null;
        ResultSet rs = null;
        try {
            conn = DBUtils.getConnection();
            if (conn != null) {
                ptm = conn.prepareStatement(SEARCH_BY_NAME);
                ptm.setString(1, "%" + search + "%");
                rs = ptm.executeQuery();
                while (rs.next()) {
                    String pID = rs.getString("pID");
                    String name = rs.getNString("name");
                    double price = rs.getDouble("price");
                    int quantity = rs.getInt("quantity");
                    productList.add(new ProductDTO(pID, name, price, quantity));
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
        return productList;
    }

    public ArrayList<ProductDTO> pagingSearchProductByID(String search, int offset, int limit) throws SQLException {
        ArrayList<ProductDTO> productList = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ptm = null;
        ResultSet rs = null;
        try {
            conn = DBUtils.getConnection();
            if (conn != null) {
                ptm = conn.prepareStatement(PAGING_SEARCH_BY_ID_PRODUCT_LIST);
                ptm.setString(1, search);
                ptm.setInt(2, offset);
                ptm.setInt(3, limit);
                rs = ptm.executeQuery();
                while (rs.next()) {
                    String pID = rs.getString("pID");
                    String name = rs.getNString("name");
                    double price = rs.getDouble("price");
                    int quantity = rs.getInt("quantity");
                    productList.add(new ProductDTO(pID, name, price, quantity));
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
        return productList;
    }

    public ArrayList<ProductDTO> pagingSearchProductByName(String search, int offset, int limit) throws SQLException {
        ArrayList<ProductDTO> productList = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ptm = null;
        ResultSet rs = null;
        try {
            conn = DBUtils.getConnection();
            if (conn != null) {
                ptm = conn.prepareStatement(PAGING_SEARCH_BY_NAME_PRODUCT_LIST);
                ptm.setString(1, "%" + search + "%");
                ptm.setInt(2, offset);
                ptm.setInt(3, limit);
                rs = ptm.executeQuery();
                while (rs.next()) {
                    String pID = rs.getString("pID");
                    String name = rs.getNString("name");
                    double price = rs.getDouble("price");
                    int quantity = rs.getInt("quantity");
                    productList.add(new ProductDTO(pID, name, price, quantity));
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
        return productList;
    }

    public ArrayList<ProductDTO> getProductListPaging(int offset, int limit) throws SQLException {
        ArrayList<ProductDTO> productList = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ptm = null;
        ResultSet rs = null;
        try {
            conn = DBUtils.getConnection();
            if (conn != null) {
                ptm = conn.prepareStatement(PAGING_PRODUCT_LIST);
                ptm.setInt(1, offset);
                ptm.setInt(2, limit);
                rs = ptm.executeQuery();
                while (rs.next()) {
                    String pID = rs.getString("pID");
                    String name = rs.getNString("name");
                    double price = rs.getDouble("price");
                    int quantity = rs.getInt("quantity");
                    productList.add(new ProductDTO(pID, name, price, quantity));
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
        return productList;
    }

    public int countTotalProducts() throws SQLException {
        int result = 0;
        Connection conn = null;
        PreparedStatement ptm = null;
        ResultSet rs = null;
        try {
            conn = DBUtils.getConnection();
            if (conn != null) {
                ptm = conn.prepareStatement(COUNT_TOTAL_PRODUCTS);
                rs = ptm.executeQuery();
                if (rs.next()) {
                    result = rs.getInt("total");
                }
            }
        } catch (Exception e) {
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
