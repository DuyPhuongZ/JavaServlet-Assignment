<%@page import="java.util.ArrayList"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="sample.order.OrderDTO"%>
<%@page import="sample.user.UserDTO"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>User</title>
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/css/bootstrap.min.css"
              rel="stylesheet" 
              crossorigin="anonymous">
        <style>
            body {
                background-color: #f8f9fa;
                font-family: 'Segoe UI', sans-serif;
            }

            h2 {
                margin-top: 30px;
                color: #0d6efd;
                font-weight: bold;
            }

            .info-box {
                background-color: #ffffff;
                border: 1px solid #dee2e6;
                border-radius: 8px;
                padding: 20px;
                margin-bottom: 25px;
            }

            .info-box p {
                margin: 5px 0;
            }

            .btn-group-custom {
                margin-bottom: 25px;
            }

            .error-message {
                color: #dc3545;
                font-weight: 500;
                margin-top: 10px;
            }

            table {
                background-color: #ffffff;
            }

            .table th {
                background-color: #dee2e6;
                text-align: center;
            }

            .table td {
                vertical-align: middle;
            }
        </style>
    </head>
    <body>

        <c:if test="${ empty LOGIN_USER or 'US' ne LOGIN_USER.roleID }">
            <c:redirect url="login.jsp"/>
        </c:if> 

        <div class="container mt-4">

            <h2 class="text-center">Welcome, ${LOGIN_USER.fullName}</h2>

            <!-- User Info -->
            <div class="info-box">
                <h5 class="fw-bold mb-3">Your Information</h5>
                <p><strong>Name:</strong> ${LOGIN_USER.fullName}</p>
                <p><strong>Role:</strong> ${LOGIN_USER.roleID}</p>
                <p><strong>Password:</strong> ${LOGIN_USER.password}</p>
            </div>

            <!-- Buttons -->
            <div class="btn-group-custom d-flex flex-wrap gap-2">
                <form action="MainController">
                    <input type="submit" name="action" value="Logout" class="btn btn-outline-danger btn-sm"/>
                </form>

                <form action="MainController" method="GET">
                    <input type="submit" value="Order History" class="btn btn-outline-primary btn-sm"/>
                    <input type="hidden" name="action" value="ViewOrderHistory"/>
                </form>

                <form action="MainController">
                    <input type="submit" value="Shopping" class="btn btn-success btn-sm"/>
                    <input type="hidden" name="action" value="Shopping_Page"/>
                </form>
            </div>

            <!-- Order List -->
            <c:choose>
                <c:when test="${not empty LIST_ORDER}">
                    <div class="table-responsive">
                        <table class="table table-bordered table-striped text-center align-middle">
                            <thead>
                                <tr>
                                    <th>NO</th>
                                    <th>Order ID</th>
                                    <th>Date</th>
                                    <th>Total</th> 
                                    <th>Detail</th> 
                                    <th>Remove</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach items="${LIST_ORDER}" var="order" varStatus="loop">
                                    <tr>
                                        <td>${loop.count}</td>
                                        <td>${order.orderID}</td>
                                        <td>${order.date}</td>
                                        <td>${order.total}$</td>
                                        <td>
                                            <form action="MainController" method="GET" class="d-inline">
                                                <input type="submit" value="Detail" class="btn btn-info btn-sm"/>
                                                <input type="hidden" name="action" value="ViewOrderDetail"/>
                                                <input type="hidden" name="orderID" value="${order.orderID}"/>
                                            </form>
                                        </td>
                                        <td>
                                            <a href="MainController?action=RemoveOrder&orderID=${order.orderID}" 
                                               class="btn btn-danger btn-sm">Remove</a>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </div>
                </c:when>
                <c:otherwise>
                    <p class="error-message">${ERROR_MESSAGE}</p>
                </c:otherwise>
            </c:choose>
        </div>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js" crossorigin="anonymous"></script>
    </body>
</html>
