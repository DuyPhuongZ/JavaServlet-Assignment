/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package sample.controllers;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import sample.order.OrderDAO;
import sample.order.OrderDTO;
import sample.orderdetail.OrderDetailDAO;
import sample.orderdetail.OrderDetailDTO;
import sample.product.ProductDAO;

/**
 *
 * @author Duy
 */
@WebServlet(name = "RemoveOrderAdminController", urlPatterns = {"/RemoveOrderAdminController"})
public class RemoveOrderAdminController extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    private static final String ERROR = "OrderManagerController";
    private static final String SUCCESS = "OrderManagerController";

    private static final Logger logger = LogManager.getLogger(RemoveOrderAdminController.class);

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        String url = ERROR;
        try {
            String orderID = request.getParameter("orderID");
            if (orderID != null || orderID.equals("")) {
                OrderDetailDAO orderDetailDAO = new OrderDetailDAO();
                ArrayList<OrderDetailDTO> orderDetailList = orderDetailDAO.getOrderDetailByOrderID(orderID);
                for (OrderDetailDTO orderDetail : orderDetailList) {
                    ProductDAO productDAO = new ProductDAO();
                    productDAO.restoreQuantityByID(orderDetail.getpID(), orderDetail.getQuantity());
                }

                orderDetailDAO.remove(orderID);

                OrderDAO orderDAO = new OrderDAO();
                OrderDTO deleteOrder = orderDAO.removeByOrderID(orderID);
                if (deleteOrder != null) {
                    request.setAttribute("DELETE_ORDER", deleteOrder);
                    request.setAttribute("SUCCESS_MESSAGE", "Deleted order successfully");
                    url = SUCCESS;
                } else {
                    request.setAttribute("ERROR_MESSAGE", "Delete failed");
                }
            } else {
                request.setAttribute("ERROR_MESSAGE", "Delete failed");
            }
        } catch (Exception e) {
            logger.error("Error at RemoveOrderAdminController: " + e.toString());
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
