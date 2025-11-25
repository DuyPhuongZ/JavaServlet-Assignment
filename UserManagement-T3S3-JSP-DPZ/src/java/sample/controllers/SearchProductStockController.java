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
import sample.product.ProductDAO;
import sample.product.ProductDTO;

/**
 *
 * @author Duy
 */
@WebServlet(name = "SearchProductStockController", urlPatterns = {"/SearchProductStockController"})
public class SearchProductStockController extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    private static final String ERROR = "productmanagement.jsp";
    private static final String SUCCESS = "productmanagement.jsp";

    private static final String SEARCH_BY_ID = "byID";
    private static final String SEARCH_BY_NAME = "byName";
    private static final int PAGE_SIZE = 10;

    private static final Logger logger = LogManager.getLogger(SearchProductStockController.class);

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        String url = ERROR;
        try {
            String currentStr = request.getParameter("page");
            int totalPages = 0;
            int currentPage = Integer.parseInt(currentStr != null ? currentStr : "1");
            int offset = (currentPage - 1) * 10;
            String typeSearch = request.getParameter("searchType");
            String search = request.getParameter("search");
            if (SEARCH_BY_ID.equals(typeSearch)) {
                ProductDAO productDAO = new ProductDAO();
                ArrayList<ProductDTO> foundProduct = productDAO.pagingSearchProductByID(search, offset, PAGE_SIZE);
                int numberOfProducts = foundProduct.size();
                totalPages = (int) Math.ceil((double) numberOfProducts / 10);
                request.setAttribute("LIST_PRODUCT", foundProduct);
                request.setAttribute("CURRENT_PAGE", currentPage);
                request.setAttribute("TOTAL_PAGES", totalPages);
                if (foundProduct.isEmpty()) {
                    request.setAttribute("ERROR_MESSAGE", "No product found");
                }
            } else if (SEARCH_BY_NAME.equals(typeSearch)) {
                ProductDAO productDAO = new ProductDAO();
                ArrayList<ProductDTO> foundProducts = productDAO.pagingSearchProductByName(search, offset, PAGE_SIZE);
                int numberOfProducts = productDAO.searchProductByName(search).size();
                totalPages = (int) Math.ceil((double) numberOfProducts / 10);
                request.setAttribute("LIST_PRODUCT", foundProducts);
                request.setAttribute("CURRENT_PAGE", currentPage);
                request.setAttribute("TOTAL_PAGES", totalPages);
                if (foundProducts.isEmpty()) {
                    request.setAttribute("ERROR_MESSAGE", "No product found");
                }
            }
            request.setAttribute("CURRENT_ACTION", "SearchProductStock");
            url = SUCCESS;
        } catch (Exception e) {
            logger.error("Error at SearchProductStockController: " + e.toString());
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
