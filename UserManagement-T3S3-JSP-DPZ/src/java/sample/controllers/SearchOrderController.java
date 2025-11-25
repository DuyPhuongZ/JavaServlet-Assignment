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
import java.util.ArrayList;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import sample.order.OrderDAO;
import sample.order.OrderDTO;

/**
 *
 * @author Duy
 */
@WebServlet(name = "SearchOrderController", urlPatterns = {"/SearchOrderController"})
public class SearchOrderController extends HttpServlet {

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
    private static final String SUCCESS = "ordermanagement.jsp";

    private static final Logger logger = LogManager.getLogger(SearchOrderController.class);

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        String url = ERROR;
        try {
            String searchType = request.getParameter("searchType");
            String search = request.getParameter("search");
            if (search.equals("")) {
                OrderDAO orderDAO = new OrderDAO();
                ArrayList<OrderDTO> orderList = orderDAO.getOrderList();
                request.setAttribute("LIST_ORDER", orderList);
                if (orderList.isEmpty()) {
                    request.setAttribute("ERROR_MESSAGE", "No order found");
                }
                url = SUCCESS;
            } else if ("orderID".equals(searchType)) {
                OrderDAO orderDAO = new OrderDAO();
                ArrayList<OrderDTO> orderList = new ArrayList<>();
                OrderDTO foundOrder = orderDAO.findOrderByOrderID(search);
                if (foundOrder != null) {
                    orderList.add(foundOrder);
                }
                request.setAttribute("LIST_ORDER", orderList);
                if (foundOrder == null) {
                    request.setAttribute("ERROR_MESSAGE", "No order found");
                }
                url = SUCCESS;
            } else if ("userID".equals(searchType)) {
                OrderDAO orderDAO = new OrderDAO();
                ArrayList<OrderDTO> orderList = orderDAO.getOrderListByUserID(search);
                request.setAttribute("LIST_ORDER", orderList);
                if (orderList.isEmpty()) {
                    request.setAttribute("ERROR_MESSAGE", "No order found");
                }
                url = SUCCESS;
            } else {
                request.setAttribute("ERROR_MESSAGE", "Search Type is not supported");
            }
        } catch (Exception e) {
            logger.error("Error at SearchOrderController: " + e.toString());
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
