<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>View Cart</title>
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/css/bootstrap.min.css" 
              rel="stylesheet" 
              crossorigin="anonymous">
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

            .total-price {
                font-size: 20px;
                font-weight: bold;
                text-align: right;
                margin-top: 20px;
                color: #198754;
            }

            .error-message {
                color: #dc3545;
                font-weight: 500;
                margin-top: 10px;
            }
            
            .success-message {
                color: #198754;
                font-weight: 500;
                margin-top: 10px;
            }

            .checkout-btn {
                display: flex;
                justify-content: end;
                margin-top: 20px;
            }

            .table td input[type="text"] {
                width: 70px;
            }

            .empty-cart {
                text-align: center;
                font-size: 18px;
                color: #6c757d;
                margin-top: 40px;
            }

            a.btn-link {
                text-decoration: none;
                color: #0d6efd;
                font-weight: 500;
            }

            a.btn-link:hover {
                text-decoration: underline;
            }
        </style>
    </head>
    <body>

        <div class="container mt-4">

            <h1>Together Enjoy Instant Food</h1>

            <c:set var="cart" value="${sessionScope.CART}" />
            <c:set var="cartMap" value="${cart.cart}" />

            <c:if test="${not empty requestScope.ERROR_MESSAGE}">
                <p class="error-message">${requestScope.ERROR_MESSAGE}</p>
            </c:if>

            <c:if test="${not empty requestScope.SUCCESS_MESSAGE}">
                <p class="success-message">${requestScope.SUCCESS_MESSAGE}</p>
            </c:if>

            <c:if test="${not empty cartMap}">
                <div class="table-responsive">
                    <table class="table table-bordered table-striped align-middle text-center mt-4">
                        <thead class="table-light">
                            <tr>
                                <th>No</th>
                                <th>ID</th>
                                <th>Name</th>
                                <th>Price</th>
                                <th>Quantity</th>
                                <th>Total</th>
                                <th>Edit</th>
                                <th>Remove</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:set var="grandTotal" value="0" />
                            <c:forEach var="product" items="${cartMap}" varStatus="loop">
                                <c:set var="lineTotal" value="${product.value.price * product.value.quantity}" />
                                <c:set var="grandTotal" value="${grandTotal + lineTotal}" />
                            <form action="MainController" method="POST">
                                <tr>
                                    <td>${loop.count}</td>
                                    <td>
                                        <input type="text" name="id" value="${product.value.id}" readonly class="form-control-plaintext text-center"/>
                                    </td>
                                    <td>${product.value.name}</td>
                                    <td>${product.value.price}$</td>
                                    <td>
                                        <input type="number" name="quantity" value="${product.value.quantity}" required min="0" max="${ requestScope.CART_STOCK_QUANTITY.get(product.key) }" class="form-control text-center"/>
                                        <small>Stock: ${ requestScope.CART_STOCK_QUANTITY.get(product.key) }</small>
                                    </td>
                                    <td>${lineTotal}$</td>
                                    <td>
                                        <input type="submit" name="action" value="Edit" class="btn btn-warning btn-sm"/>
                                    </td>
                                    <td>
                                        <input type="submit" name="action" value="Remove" class="btn btn-danger btn-sm"/>
                                    </td>
                                </tr>
                            </form>
                        </c:forEach>
                        </tbody>
                    </table>
                </div>

                <h2 class="total-price">Total: ${grandTotal}$</h2>

                <form action="MainController" method="POST" class="checkout-btn">
                    <input type="submit" name="action" value="CheckOut" class="btn btn-success"/>
                </form>
            </c:if>

            <c:if test="${empty cartMap}">
                <div class="empty-cart">🛒 Your cart is currently empty.</div>
            </c:if>

            <div class="text-center mt-4">
                <a href="MainController?action=Shopping_Page" class="btn btn-link">🛒 Add more noodles</a>
            </div>

        </div>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js" 
        crossorigin="anonymous"></script>
    </body>
</html>
