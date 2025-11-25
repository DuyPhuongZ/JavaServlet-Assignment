<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page import="sample.product.ProductDTO"%>
<%@page import="java.util.ArrayList"%>
<%@page contentType="text/html; charset=UTF-8"%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Shopping Page</title>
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
                font-weight: bold;
                color: #0d6efd;
            }

            .message {
                color: green;
                font-weight: 500;
                margin-top: 15px;
            }

            .error {
                color: #dc3545;
                font-weight: 500;
                margin-top: 15px;
            }

            .form-inline {
                display: flex;
                gap: 10px;
                flex-wrap: wrap;
                align-items: center;
                margin-bottom: 20px;
            }

            table {
                background: white;
            }

            th {
                background-color: #dee2e6;
                text-align: center;
            }

            td {
                vertical-align: middle;
            }
        </style>
    </head>
    <body>

        <div class="container mt-4">

            <h1 class="text-center">Welcome to Đại Mỳ Thuý Store</h1>

            <!-- Back to user -->
            <form action="MainController" class="mb-3">
                <input type="submit" value="Back" class="btn btn-outline-secondary btn-sm"/>
                <input type="hidden" name="action" value="ViewUserPage"/>
            </form>

            <!-- Add to cart -->
            <h4>Choose your noodle</h4>
            <form action="MainController" method="POST" class="form-inline mb-4">
                <select name="product" class="form-select" style="min-width: 250px;">
                    <c:forEach items="${LIST_PRODUCT}" var="product">
                        <option value="${product.id}-${ product.name }-${ product.price }">
                            ${ product.name } - ${ product.price }$
                        </option>
                    </c:forEach>
                </select> 

                <input type="number" name="quantity" value="0" min="1" class="form-control" style="width: 100px;"/>
                <input type="submit" value="Add To Cart" class="btn btn-primary"/>
                <input type="hidden" name="action" value="AddToCart"/>
            </form>

            <!-- View Cart -->
            <form action="MainController" class="mb-4">
                <input type="submit" value="Cart" class="btn btn-warning"/>
                <input type="hidden" name="action" value="View"/> 
            </form>

            <!-- Messages -->
            <c:if test="${not empty SUCCESS_MESSAGE}">
                <div class="message">${ SUCCESS_MESSAGE }</div>
            </c:if>

            <c:if test="${not empty ERROR_MESSAGE}">
                <div class="error">${ERROR_MESSAGE}</div>
            </c:if>

            <!-- Product List -->
            <h4>Our Products</h4>
            <c:if test="${not empty LIST_PRODUCT}">
                <div class="table-responsive">
                    <table class="table table-bordered table-striped text-center align-middle">
                        <thead>
                            <tr>
                                <th>NO</th>
                                <th>Product ID</th>
                                <th>Name</th>
                                <th>Price</th>
                                <th>Quantity</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach items="${LIST_PRODUCT}" var="product" varStatus="loop">
                                <tr>
                                    <td>${loop.count}</td>
                                    <td>${product.id}</td>
                                    <td>${product.name}</td>
                                    <td>${product.price}$</td>
                                    <td>${product.quantity}</td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
            </c:if>
        </div>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js" 
        crossorigin="anonymous"></script>
    </body>
</html>
