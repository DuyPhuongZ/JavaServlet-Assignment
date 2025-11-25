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
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import sample.product.Cart;
import sample.product.ProductDAO;
import sample.product.ProductDTO;

/**
 *
 * @author Duy
 */
@WebServlet(name = "AddController", urlPatterns = {"/AddController"})
public class AddController extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    private static final String ERROR = "ShoppingPageController";
    private static final String SUCCESS = "ShoppingPageController";

    private static final Logger logger = LogManager.getLogger(AddController.class);

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        String url = ERROR;
        try {
            String strProduct = request.getParameter("product");
            String[] tmp = strProduct.split("-");
            String id = tmp[0];
            String name = tmp[1];
            double price = Double.parseDouble(tmp[2]);
            int quantity = Integer.parseInt(request.getParameter("quantity"));
            HttpSession session = request.getSession();
            if (session != null) {
                Cart cart = (Cart) session.getAttribute("CART");
                if (cart == null) {
                    cart = new Cart();
                }
                ProductDAO productDAO = new ProductDAO();
                if (productDAO.getCurrentQuantity(id) >= quantity) {
                    if (cart.getCart() != null && cart.getCart().containsKey(id)) {
                        boolean checkDouble = cart.getCart().get(id).getQuantity() + quantity < productDAO.getCurrentQuantity(id);
                        if (checkDouble) {
                            ProductDTO product = new ProductDTO(id, name, price, quantity);
                            boolean check = cart.add(product);
                            if (check) {
                                url = SUCCESS;
                                session.setAttribute("CART", cart);
                                request.setAttribute("SUCCESS_MESSAGE", "Added " + name + ", quantity: " + quantity);
                            }
                        } else {
                            request.setAttribute("ERROR_MESSAGE", "Don't have enough quantity");
                        }
                    } else {
                        ProductDTO product = new ProductDTO(id, name, price, quantity);
                        boolean check = cart.add(product);
                        if (check) {
                            url = SUCCESS;
                            session.setAttribute("CART", cart);
                            request.setAttribute("SUCCESS_MESSAGE", "Added " + name + ", quantity: " + quantity);
                        }
                    }
                } else {
                    int stock = productDAO.getCurrentQuantity(id);
                    request.setAttribute("ERROR_MESSAGE", "Sorry, not enough stock for this product. Only " + stock + " item(s) left in stock.");
                }
            }
        } catch (Exception e) {
            logger.error("Error at AddController: " + e.toString());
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
