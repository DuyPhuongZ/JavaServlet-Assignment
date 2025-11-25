<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Admin: Order Detail</title>
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/css/bootstrap.min.css" rel="stylesheet" crossorigin="anonymous">
        <style>
            body {
                background-color: #f8f9fa;
                font-family: 'Segoe UI', sans-serif;
            }

            h1 {
                margin-top: 30px;
                text-align: center;
                color: #0d6efd;
                font-weight: bold;
            }

            table th {
                background-color: #dee2e6;
                text-align: center;
            }

            table td {
                vertical-align: middle;
            }

            .total-price {
                font-size: 20px;
                font-weight: bold;
                color: #198754;
                text-align: right;
                margin-top: 20px;
            }

            .btn-back {
                margin-top: 30px;
                display: block;
                text-align: center;
            }

            .btn-back a {
                color: #0d6efd;
                font-weight: 500;
                text-decoration: none;
            }

            .btn-back a:hover {
                text-decoration: underline;
            }
        </style>
    </head>
    <body>

        <c:if test="${empty sessionScope.LOGIN_USER or sessionScope.LOGIN_USER.roleID ne 'AD'}">
            <c:redirect url="login.jsp" />
        </c:if>

        <div class="container mt-4">

            <h1>Order Detail</h1>

            <c:set var="orderDetailList" value="${requestScope.LIST_ORDERDETAIL}" />

            <c:if test="${not empty orderDetailList}">
                <div class="table-responsive">
                    <table class="table table-bordered table-striped text-center align-middle mt-4">
                        <thead>
                            <tr>
                                <th>No</th>
                                <th>Order ID</th>
                                <th>Product ID</th>
                                <th>Price</th>
                                <th>Quantity</th>
                                <th>Total</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:set var="orderTotal" value="0" />
                            <c:forEach var="orderDetail" items="${orderDetailList}" varStatus="loop">
                                <c:set var="lineTotal" value="${orderDetail.price * orderDetail.quantity}" />
                                <c:set var="orderTotal" value="${orderTotal + lineTotal}" />
                                <tr>
                                    <td>${loop.count}</td>
                                    <td>${orderDetail.orderID}</td>
                                    <td>${orderDetail.pID}</td>
                                    <td>${orderDetail.price}$</td>
                                    <td>${orderDetail.quantity}</td>
                                    <td>${lineTotal}$</td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>

                <div class="total-price">
                    Total: ${orderTotal}$
                </div>
            </c:if>

            <div class="btn-back">
                <a href="MainController?action=OrderManager">⬅ Back to Order Manager</a>
            </div>

        </div>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js" crossorigin="anonymous"></script>
    </body>
</html>
