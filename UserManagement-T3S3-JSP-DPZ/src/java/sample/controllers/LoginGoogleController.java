/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package sample.controllers;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import sample.user.UserDAO;
import sample.user.UserDTO;

/**
 *
 * @author Duy
 */
@WebServlet(name = "LoginGoogleController", urlPatterns = {"/LoginGoogleController"})
public class LoginGoogleController extends HttpServlet {

    private static final String CLIENT_ID = "CLIENT_ID";
    private static final String CLIENT_SECRET = "CLIENT_SECRET";
    private static final String REDIRECT_URI = "http://localhost:8080/UserManagement-T3S3-JSP-DPZ/LoginGoogleController";

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String code = request.getParameter("code");

        if (code == null || code.isEmpty()) {
            String checkingOut = request.getParameter("CHECKING_OUT");
            if ("true".equals(checkingOut)) {
                request.getSession().setAttribute("CHECKING_OUT", "true");
            }
            String googleUrl = "https://accounts.google.com/o/oauth2/auth"
                    + "?scope=email%20profile"
                    + "&redirect_uri=" + REDIRECT_URI
                    + "&response_type=code"
                    + "&client_id=" + CLIENT_ID
                    + "&approval_prompt=force";

            response.sendRedirect(googleUrl);
            return;
        }

        try {
            String accessToken = getAccessToken(code);

            JsonObject userJson = getUserInfo(accessToken);
            String email = userJson.get("email").getAsString();
            String name = userJson.get("name").getAsString();

            UserDAO dao = new UserDAO();
            if (!dao.isUserExist(email)) {
                dao.createGoogleUser(email, name);
            }

            UserDTO loginUser = new UserDTO(email, name, "US", "GOOGLE");
            HttpSession session = request.getSession();
            session.setAttribute("LOGIN_USER", loginUser);
            String checkingOut = (String) session.getAttribute("CHECKING_OUT");
            if (checkingOut == null) {
                checkingOut = "";
            }
            if (checkingOut.equals("true")) {
                response.sendRedirect("CheckOutController");
            } else {
                response.sendRedirect("user.jsp");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("login.jsp?ERROR_MESSAGE=LoginGoogleError");
        }
    }

    private String getAccessToken(String code) throws IOException {
        String tokenUrl = "https://oauth2.googleapis.com/token";
        String params = "code=" + code
                + "&client_id=" + CLIENT_ID
                + "&client_secret=" + CLIENT_SECRET
                + "&redirect_uri=" + REDIRECT_URI
                + "&grant_type=authorization_code";

        HttpURLConnection conn = (HttpURLConnection) new URL(tokenUrl).openConnection();
        conn.setRequestMethod("POST");
        conn.setDoOutput(true);
        try ( OutputStream os = conn.getOutputStream()) {
            os.write(params.getBytes());
        }

        BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        StringBuilder resp = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            resp.append(line);
        }
        reader.close();

        JsonObject tokenJson = JsonParser.parseString(resp.toString()).getAsJsonObject();
        return tokenJson.get("access_token").getAsString();
    }

    private JsonObject getUserInfo(String accessToken) throws IOException {
        URL infoUrl = new URL("https://www.googleapis.com/oauth2/v2/userinfo?access_token=" + accessToken);
        HttpURLConnection conn = (HttpURLConnection) infoUrl.openConnection();

        BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream(), "UTF-8"));
        StringBuilder resp = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            resp.append(line);
        }
        reader.close();

        System.out.println("Full JSON from Google: " + resp.toString()); // in để kiểm tra
        return JsonParser.parseString(resp.toString()).getAsJsonObject();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Handles login via Google OAuth using UserDTO";
    }
}
