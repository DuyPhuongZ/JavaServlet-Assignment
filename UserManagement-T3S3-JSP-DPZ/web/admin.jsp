<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="sample.user.UserDTO" %>
<%@ page import="java.util.List" %>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Admin: Dashboard</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/css/bootstrap.min.css" rel="stylesheet"
              integrity="sha384-LN+7fdVzj6u52u30Kp6M/trliBMCMKTyK833zpbD+pXdCLuTusPj697FH4R/5mcr"
              crossorigin="anonymous">
        <style>
            body {
                background-color: #f8f9fa;
                font-family: 'Segoe UI', sans-serif;
            }

            .dashboard-container {
                max-width: 1200px;
                margin: 50px auto;
                background: #ffffff;
                padding: 30px;
                border-radius: 12px;
                box-shadow: 0 4px 16px rgba(0, 0, 0, 0.05);
            }

            h1 {
                font-size: 28px;
                font-weight: bold;
                color: #343a40;
                margin-bottom: 25px;
            }

            .summary-box {
                background-color: #e9ecef;
                border-left: 5px solid #0d6efd;
                padding: 20px;
                border-radius: 8px;
                margin-bottom: 30px;
            }

            .summary-box p {
                margin: 5px 0;
                font-size: 16px;
                font-weight: 500;
            }

            .btn-custom {
                background-color: #0d6efd;
                color: white;
            }

            .btn-custom:hover {
                background-color: #0b5ed7;
            }

            .form-inline {
                display: inline-block;
                margin-right: 10px;
                margin-bottom: 10px;
            }

            .input-group {
                max-width: 320px;
            }

            .table th {
                background-color: #dee2e6;
                text-align: center;
            }

            .table td {
                vertical-align: middle;
            }

            .error-message {
                color: #dc3545;
                font-weight: 600;
                margin-top: 15px;
            }
            
            .success-message {
                color: #198754;
                font-weight: 600;
                margin-top: 15px;
            }

            input.form-control[readonly] {
                background-color: #e9ecef;
            }
        </style>
    </head>
    <body>

        <c:if test="${ empty LOGIN_USER or 'AD' ne LOGIN_USER.roleID }">
            <c:redirect url="login.jsp"/> 
        </c:if>

        <div class="dashboard-container">
            <h1>Welcome, ${ LOGIN_USER.fullName }</h1>

            <div class="summary-box">
                <p>Total Orders: ${requestScope.TOTAL_ORDER}</p>
                <p>Orders Today: ${requestScope.TOTAL_ORDER_TODAY}</p> 
                <p>Total Revenue: ${requestScope.TOTAL_REVENUE} $</p> 
                <p>Today’s Revenue: ${requestScope.TOTAL_REVENUE_TODAY} $</p>
            </div>

            <div class="mb-4">
                <form action="MainController" class="form-inline">
                    <input type="submit" name="action" value="Logout" class="btn btn-danger"/>
                </form>
                <form action="MainController" class="form-inline">
                    <input type="submit" value="Create User" class="btn btn-custom"/>
                    <input type="hidden" name="action" value="Create_Page"/>
                </form>
                <form action="MainController" class="form-inline">
                    <input type="submit" value="Stock" class="btn btn-custom"/>
                    <input type="hidden" name="action" value="ProductManager"/>
                </form>
                <form action="MainController" class="form-inline">
                    <input type="submit" value="Orders" class="btn btn-custom"/>
                    <input type="hidden" name="action" value="OrderManager"/>
                </form>
                <form action="MainController" class="form-inline">
                    <div class="input-group">
                        <span class="input-group-text">Search</span>
                        <input type="text" name="search" value="${ search }" class="form-control"/>
                        <input type="submit" name="action" value="Search" class="btn btn-outline-secondary"/>
                    </div>
                </form>
            </div>

            <p class="error-message">${ requestScope.ERROR_MESSAGE }</p>
            <p class="success-message">${ requestScope.SUCCESS_MESSAGE }</p>

            <c:if test="${not empty LIST_USER}">
                <table class="table table-bordered table-hover align-middle">
                    <thead>
                        <tr>
                            <th>No</th>
                            <th>UserID</th>
                            <th>Full Name</th>
                            <th>Role ID</th>
                            <th>Password</th>
                            <th>Update</th>
                            <th>Delete</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach items="${ LIST_USER }" var="user" varStatus="loop">
                        <form action="MainController" method="POST">
                            <tr>
                                <td class="text-center">${ loop.count }</td>
                                <td><input type="text" name="userID" value="${ user.userID }" readonly class="form-control"/></td>
                                <td><input type="text" name="fullName" value="${ user.fullName }" required class="form-control"/></td>
                                <td><input type="text" name="roleID" value="${ user.roleID }" required="" class="form-control"/></td>
                                <td class="text-center">${ user.password }</td>
                                <td class="text-center">
                                    <input type="submit" name="action" value="Update" class="btn btn-warning btn-sm"/>
                                    <input type="hidden" name="search" value="${ search }"/>
                                </td>
                                <td class="text-center">
                                    <a href="MainController?search=${ search }&action=Delete&userID=${ user.userID }" class="btn btn-outline-danger btn-sm">Delete</a>
                                </td>
                            </tr>
                        </form>
                    </c:forEach>
                    </tbody>
                </table>
            </c:if>
        </div>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js"
                integrity="sha384-ndDqU0Gzau9qJ1lfW4pNLlhNTkCfHzAVBReH9diLvGRem5+R9g2FzA8ZGN954O5Q"
        crossorigin="anonymous"></script>
    </body>
</html>
