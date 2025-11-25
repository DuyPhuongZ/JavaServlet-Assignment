/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package sample.controllers;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class MainController extends HttpServlet {

    private static final String WELCOME = "login.jsp";

    private static final String LOGIN = "Login";
    private static final String LOGIN_CONTROLLER = "LoginController";

    private static final String LOGOUT = "Logout";
    private static final String LOGOUT_CONTROLLER = "LogoutController";

    private static final String SEARCH = "Search";
    private static final String SEARCH_CONTROLLER = "SearchController";

    private static final String UPDATE = "Update";
    private static final String UPDATE_CONTROLLER = "UpdateController";

    private static final String DELETE = "Delete";
    private static final String DELETE_CONTROLLER = "DeleteController";

    private static final String CREATE_PAGE = "Create_Page";
    private static final String CREATE_PAGE_VIEW = "ViewCreateUserPage";

    private static final String CREATE = "Create";
    private static final String CREATE_CONTROLLER = "CreateController";

    private static final String SHOPPING_PAGE = "Shopping_Page";
    private static final String SHOPPING_PAGE_VIEW = "ShoppingPageController";

    private static final String ADD_TO_CART = "AddToCart";
    private static final String ADD_TO_CART_CONTROLLER = "AddController";

    private static final String VIEW = "View";
    private static final String VIEW_CART_PAGE = "ViewCartController";

    private static final String EDIT = "Edit";
    private static final String EDIT_CONTROLLER = "EditController";

    private static final String REMOVE = "Remove";
    private static final String REMOVE_CONTROLLER = "RemoveController";

    private static final String CHECKOUT = "CheckOut";
    private static final String CHECKOUT_CONTROLLER = "CheckOutController";

    private static final String VIEW_ORDER_HISTORY = "ViewOrderHistory";
    private static final String VIEW_ORDER_HISTORY_CONTROLLER = "ViewOrderHistoryController";

    private static final String VIEW_ORDER_DETAIL = "ViewOrderDetail";
    private static final String VIEW_ORDER_DETAIL_CONTROLLER = "ViewOrderDetailController";

    private static final String VIEW_ORDER_DETAIL_AMIN = "ViewOrderDetailAdmin";
    private static final String VIEW_ORDER_DETAIL_AMIN_CONTROLLER = "ViewOrderDetailAdminController";

    private static final String REMOVE_ORDER = "RemoveOrder";
    private static final String REMOVE_ORDER_CONTROLLER = "RemoveOrderController";

    private static final String REMOVE_ORDER_ADMIN = "RemoveOrderAdmin";
    private static final String REMOVE_ORDER_ADMIN_CONTROLLER = "RemoveOrderAdminController";

    private static final String PRODUCT_MANAGER = "ProductManager";
    private static final String PRODUCT_MANAGER_CONTROLLER = "ProductManagerController";

    private static final String EDIT_PRODUCT = "EditProduct";
    private static final String EDIT_PRODUCT_CONTROLLER = "EditProductController";

    private static final String DELETE_PRODUCT = "DeleteProduct";
    private static final String DELETE_PRODUCT_CONTROLLER = "DeleteProductController";

    private static final String ADD_PRODUCT = "AddProduct";
    private static final String ADD_PRODUCT_CONTROLLER = "AddProductController";

    private static final String VIEW_ADMIN_PAGE = "ViewAdminPage";
    private static final String VIEW_ADMIN_PAGE_CONTROLLER = "ViewAdminPageController";

    private static final String VIEW_USER_PAGE = "ViewUserPage";
    private static final String VIEW_USER_PAGE_CONTROLLER = "ViewUserPageController";

    private static final String VIEW_LOGIN_PAGE = "ViewLoginPage";
    private static final String VIEW_LOGIN_PAGE_CONTROLLER = "ViewLoginPageController";

    private static final String SEARCH_PRODUCT = "SearchProductStock";
    private static final String SEARCH_PRODUCT_CONTROLLER = "SearchProductStockController";

    private static final String ORDER_MANAGER = "OrderManager";
    private static final String ORDER_MANAGER_CONTROLLER = "OrderManagerController";

    private static final String SEARCH_ORDER = "SearchOrder";
    private static final String SEARCH_ORDER_CONTROLLER = "SearchOrderController";

    private static final String LOGIN_GOOGLE = "LoginGoogle";
    private static final String LOGIN_GOOGLE_CONTROLLER = "LoginGoogleController";

    private static final Logger logger = LogManager.getLogger(MainController.class);

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        String url = WELCOME;
        try {
            String action = request.getParameter("action");
            logger.info("MainController received HTTP request [action='{}', method={}, URI={}]",
                    action, request.getMethod(), request.getRequestURI());
            if (LOGIN.equals(action)) {
                url = LOGIN_CONTROLLER;
            } else if (SEARCH.equals(action)) {
                url = SEARCH_CONTROLLER;
            } else if (UPDATE.equals(action)) {
                url = UPDATE_CONTROLLER;
            } else if (DELETE.equals(action)) {
                url = DELETE_CONTROLLER;
            } else if (LOGOUT.equals(action)) {
                url = LOGOUT_CONTROLLER;
            } else if (CREATE_PAGE.equals(action)) {
                url = CREATE_PAGE_VIEW;
            } else if (CREATE.equals(action)) {
                url = CREATE_CONTROLLER;
            } else if (SHOPPING_PAGE.equals(action)) {
                url = SHOPPING_PAGE_VIEW;
            } else if (ADD_TO_CART.equals(action)) {
                url = ADD_TO_CART_CONTROLLER;
            } else if (VIEW.equals(action)) {
                url = VIEW_CART_PAGE;
            } else if (EDIT.equals(action)) {
                url = EDIT_CONTROLLER;
            } else if (REMOVE.equals(action)) {
                url = REMOVE_CONTROLLER;
            } else if (CHECKOUT.equals(action)) {
                url = CHECKOUT_CONTROLLER;
            } else if (VIEW_ORDER_HISTORY.equals(action)) {
                url = VIEW_ORDER_HISTORY_CONTROLLER;
            } else if (VIEW_ORDER_DETAIL.equals(action)) {
                url = VIEW_ORDER_DETAIL_CONTROLLER;
            } else if (REMOVE_ORDER.equals(action)) {
                url = REMOVE_ORDER_CONTROLLER;
            } else if (PRODUCT_MANAGER.equals(action)) {
                url = PRODUCT_MANAGER_CONTROLLER;
            } else if (EDIT_PRODUCT.equals(action)) {
                url = EDIT_PRODUCT_CONTROLLER;
            } else if (DELETE_PRODUCT.equals(action)) {
                url = DELETE_PRODUCT_CONTROLLER;
            } else if (ADD_PRODUCT.equals(action)) {
                url = ADD_PRODUCT_CONTROLLER;
            } else if (VIEW_ADMIN_PAGE.equals(action)) {
                url = VIEW_ADMIN_PAGE_CONTROLLER;
            } else if (VIEW_USER_PAGE.equals(action)) {
                url = VIEW_USER_PAGE_CONTROLLER;
            } else if (VIEW_LOGIN_PAGE.equals(action)) {
                url = VIEW_LOGIN_PAGE_CONTROLLER;
            } else if (SEARCH_PRODUCT.equals(action)) {
                url = SEARCH_PRODUCT_CONTROLLER;
            } else if (ORDER_MANAGER.equals(action)) {
                url = ORDER_MANAGER_CONTROLLER;
            } else if (SEARCH_ORDER.equals(action)) {
                url = SEARCH_ORDER_CONTROLLER;
            } else if (VIEW_ORDER_DETAIL_AMIN.equals(action)) {
                url = VIEW_ORDER_DETAIL_AMIN_CONTROLLER;
            } else if (REMOVE_ORDER_ADMIN.equals(action)) {
                url = REMOVE_ORDER_ADMIN_CONTROLLER;
            } else if (LOGIN_GOOGLE.equals(action)) {
                url = LOGIN_GOOGLE_CONTROLLER;
            }
        } catch (Exception e) {
            logger.error("Error at MainController: " + e.toString());
        } finally {
            request.getRequestDispatcher(url).forward(request, response);
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
