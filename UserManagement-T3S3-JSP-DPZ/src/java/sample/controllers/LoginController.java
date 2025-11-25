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
import sample.user.UserDAO;
import sample.user.UserDTO;
import sample.utils.VerifyUtils;

/**
 *
 * @author Duy
 */
@WebServlet(name = "LoginController", urlPatterns = {"/LoginController"})
public class LoginController extends HttpServlet {

    private static final String ERROR = "login.jsp";

    private static final String AD = "AD";
    private static final String US = "US";

    private static final String USER_PAGE = "user.jsp";
    private static final String ADMIN_PAGE = "admin.jsp";

    private static final String ADMIN_PAGE_CONTROLLER = "ViewAdminPageController";
    private static final String USER_PAGE_CONTROLLER = "ViewUserPageController";
    private static final String CHECKOUT_CONTROLLER = "CheckOutController";

    private static final String INCORRECT_MESSAGE = "Incorrect UserID or Password !";
    private static final String NOT_SUPPORT_MESSAGE = "Your Account's Role is not supported !";

    private static final Logger logger = LogManager.getLogger(LoginController.class);

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        String url = ERROR;
        try {
            String gRecaptchaResponse = request.getParameter("g-recaptcha-response");

            boolean valid = VerifyUtils.verify(gRecaptchaResponse);
            if (valid) {
                String checkingOut = request.getParameter("CHECKING_OUT");
                String userID = request.getParameter("userID");
                String password = request.getParameter("password");
                UserDAO dao = new UserDAO();
                UserDTO loginUser = dao.checkLogin(userID, password);

                if (loginUser != null) {
                    String roleID = loginUser.getRoleID();
                    HttpSession session = request.getSession();
                    session.setAttribute("LOGIN_USER", loginUser);

                    if (AD.equals(roleID)) {
                        url = ADMIN_PAGE_CONTROLLER;
                        logger.info(">>> User '{}' logged in successfully as '{}'", loginUser.getUserID(), loginUser.getRoleID());
                    } else if (US.equals(roleID)) {
                        url = USER_PAGE;
                        logger.info(">>> User '{}' logged in successfully as '{}'", loginUser.getUserID(), loginUser.getRoleID());
                    } else {
                        session.invalidate();
                        request.setAttribute("ERROR_MESSAGE", NOT_SUPPORT_MESSAGE);
                    }

                    if (checkingOut != null && checkingOut.equals("true")) {
                        url = CHECKOUT_CONTROLLER;
                    }
                } else {
                    if (checkingOut != null && checkingOut.equals("true")) {
                        request.setAttribute("CHECKING_OUT", "true");
                    }
                    request.setAttribute("ERROR_MESSAGE", INCORRECT_MESSAGE);
                }
            } else {
                request.setAttribute("ERROR_MESSAGE", "Captcha không hợp lệ.");
            }
        } catch (Exception e) {
            logger.error("Error at LoginController: " + e.toString());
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
