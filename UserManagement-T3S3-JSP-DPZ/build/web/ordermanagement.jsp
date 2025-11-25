<%@page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<%@page import="sample.user.UserDTO"%>
<%@page import="sample.order.OrderDTO"%>
<%@page import="java.util.ArrayList"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Admin: Order Management</title>
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/css/bootstrap.min.css" rel="stylesheet">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.0/font/bootstrap-icons.css" rel="stylesheet">
        <style>
            body {
                background-color: #f8f9fa;
                font-family: 'Segoe UI', sans-serif;
            }

            h1 {
                margin-top: 30px;
                margin-bottom: 25px;
                font-weight: bold;
                color: #343a40;
            }

            .error-message {
                color: #dc3545;
                font-weight: 500;
                margin-bottom: 15px;
            }
            
            .success-message {
                color: #198754;
                font-weight: 500;
                margin-bottom: 15px;
            }

            .table th {
                background-color: #dee2e6;
            }

            .table td {
                vertical-align: middle;
            }

            .btn-sm {
                min-width: 80px;
            }

            .search-bar {
                background-color: #ffffff;
                border: 1px solid #dee2e6;
                padding: 15px;
                border-radius: 8px;
            }

            .text-muted {
                margin-top: 20px;
                font-style: italic;
            }
        </style>
    </head>
    <body>

        <c:if test="${ empty LOGIN_USER or 'AD' ne LOGIN_USER.roleID }">
            <c:redirect url="login.jsp"/> 
        </c:if>

        <div class="container">
            <h1 class="text-center">Order Management</h1>

            <!-- Back to Admin -->
            <form action="MainController" class="mb-3">
                <input type="submit" class="btn btn-outline-secondary btn-sm" value="Back"/>
                <input type="hidden" name="action" value="ViewAdminPage"/> 
            </form>

            <!-- Search Form -->
            <form action="MainController" class="row g-3 align-items-center mb-4 search-bar">
                <div class="col-md-auto">
                    <label for="searchType" class="col-form-label fw-bold">Search by:</label>
                </div>
                <div class="col-md-auto">
                    <c:set var="searchType" value="${param.searchType}" />
                    <select class="form-select form-select-sm" name="searchType" id="searchType">
                        <option value="orderID" <c:if test="${searchType eq 'orderID'}">selected</c:if>>Order ID</option>
                        <option value="userID" <c:if test="${searchType eq 'userID'}">selected</c:if>>User ID</option>
                        </select>
                    </div>
                    <div class="col-md-auto">
                        <input type="text" class="form-control form-control-sm" name="search" value="${param.search}" placeholder="Enter keyword"/>
                </div>
                <div class="col-md-auto">
                    <button type="submit" class="btn btn-primary btn-sm">
                        <i class="bi bi-search"></i> Search
                    </button>
                    <input type="hidden" name="action" value="SearchOrder"/>
                </div>
                <small>
                    Notice: ID is unique, so type the exact ID or leave blank to search all.
                </small>
            </form>

            <!-- Error Message -->
            <c:if test="${not empty requestScope.ERROR_MESSAGE}">
                <p class="error-message">${requestScope.ERROR_MESSAGE}</p>
            </c:if>
            <c:if test="${not empty requestScope.SUCCESS_MESSAGE}">
                <p class="success-message">${requestScope.SUCCESS_MESSAGE}</p>
            </c:if>

            <!-- Orders Table -->
            <c:choose>
                <c:when test="${not empty LIST_ORDER}">
                    <div class="table-responsive">
                        <table class="table table-bordered table-striped text-center align-middle">
                            <thead>
                                <tr>
                                    <th>No</th>
                                    <th>Order ID</th>
                                    <th>User ID</th>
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
                                        <td>${order.userID}</td>
                                        <td>${order.date}</td>
                                        <td>${order.total}$</td>
                                        <td>
                                            <form action="MainController" method="POST" class="d-inline">
                                                <input type="hidden" name="action" value="ViewOrderDetailAdmin"/>
                                                <input type="hidden" name="orderID" value="${order.orderID}"/>
                                                <input type="submit" class="btn btn-info btn-sm" value="Detail"/>
                                            </form>
                                        </td>
                                        <td>
                                            <a href="MainController?action=RemoveOrderAdmin&orderID=${order.orderID}" 
                                               class="btn btn-danger btn-sm">Remove</a>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </div>
                </c:when>
                <c:otherwise>
                    <p class="text-muted text-center">No order found.</p>
                </c:otherwise>
            </c:choose>
        </div>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js"></script>
    </body>
</html>
