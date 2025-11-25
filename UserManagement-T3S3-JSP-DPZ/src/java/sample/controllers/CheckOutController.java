/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package sample.controllers;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.time.LocalDate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import sample.order.OrderDAO;
import sample.order.OrderDTO;
import sample.orderdetail.OrderDetailDAO;
import sample.orderdetail.OrderDetailDTO;
import sample.product.Cart;
import sample.product.ProductDAO;
import sample.product.ProductDTO;
import sample.user.UserDTO;
import sample.utils.Utils;

/**
 *
 * @author Duy
 */
@WebServlet(name = "CheckOutController", urlPatterns = {"/CheckOutController"})
public class CheckOutController extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    private static final String ERROR = "login.jsp";
    private static final String SUCCESS = "ViewUserPageController";

    private static final Logger logger = LogManager.getLogger(CheckOutController.class);

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String url = ERROR;
        try {
            HttpSession session = request.getSession();
            UserDTO loginUser = (UserDTO) session.getAttribute("LOGIN_USER");
            Cart cart = (Cart) session.getAttribute("CART");
            if (loginUser != null) {
                String orderID = "";
                OrderDAO orderDAO = new OrderDAO();
                OrderDTO lastOrder = orderDAO.getLastOrder();
                if (lastOrder == null) {
                    orderID = Utils.generateID("ORD", "0");
                } else {
                    orderID = Utils.generateID(
                            Utils.getCharacterFromString(lastOrder.getOrderID()),
                            Utils.getNumberFromString(lastOrder.getOrderID()));
                }

                String userID = loginUser.getUserID();
                LocalDate date = LocalDate.now();

                double total = 0;
                for (ProductDTO product : cart.getCart().values()) {
                    total += (product.getPrice() * product.getQuantity());
                }

                OrderDTO newOrder = new OrderDTO(orderID, userID, date, total);
                orderDAO.add(newOrder);

                for (ProductDTO product : cart.getCart().values()) {
                    ProductDAO productDAO = new ProductDAO();
                    productDAO.updateQuantityByID(product.getId(), product.getQuantity());
                    String pID = product.getId();
                    double price = product.getPrice();
                    int quantity = product.getQuantity();
                    OrderDetailDAO orderDetailDAO = new OrderDetailDAO();
                    orderDetailDAO.add(new OrderDetailDTO(orderID, pID, price, quantity));
                }

                cart.getCart().clear();
                url = SUCCESS;
            } else {
                request.setAttribute("CHECKING_OUT", "true");
            }
        } catch (Exception e) {
            logger.error("Error at CheckOutController: " + e.toString());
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
