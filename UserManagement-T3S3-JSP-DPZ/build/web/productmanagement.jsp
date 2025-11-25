<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Admin: Product Management</title>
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

            h2 {
                font-size: 20px;
                margin-bottom: 15px;
                color: #495057;
            }

            .form-section {
                background-color: #ffffff;
                padding: 20px;
                border: 1px solid #dee2e6;
                border-radius: 8px;
                margin-bottom: 30px;
            }

            .success-message {
                color: #198754;
                font-weight: 500;
            }

            .error-message {
                color: #dc3545;
                font-weight: 500;
            }

            .table th {
                background-color: #dee2e6;
                text-align: center;
            }

            .pagination {
                display: flex;
                justify-content: center;
                gap: 6px;
                margin-top: 25px;
            }

            .pagination .page-link {
                padding: 6px 12px;
                border: 1px solid #dee2e6;
                color: #0d6efd;
                border-radius: 4px;
                text-decoration: none;
            }

            .pagination .current-page {
                padding: 6px 12px;
                background-color: #0d6efd;
                color: #fff;
                border-radius: 4px;
                font-weight: bold;
            }
        </style>
    </head>
    <body>

        <c:if test="${empty sessionScope.LOGIN_USER or sessionScope.LOGIN_USER.roleID ne 'AD'}">
            <c:redirect url="login.jsp" />
        </c:if>

        <div class="container">
            <h1 class="text-center">Product Management</h1>

            <!-- Back button -->
            <form action="MainController" class="mb-4">
                <input type="hidden" name="action" value="ViewAdminPage"/>
                <input type="submit" value="Back" class="btn btn-outline-secondary btn-sm"/>
            </form>

            <!-- Add product -->
            <div class="form-section">
                <h2>Add Product</h2>
                <form action="MainController" method="POST" class="row g-3">
                    <div class="col-md-4">
                        <input type="text" id="name" name="name" placeholder="Product Name" required class="form-control"/>
                    </div>
                    <div class="col-md-3">
                        <input type="text" id="price" name="price" placeholder="Price" required class="form-control"/>
                    </div>
                    <div class="col-md-3">
                        <input type="text" id="quantity" name="quantity" placeholder="Quantity" required class="form-control"/>
                    </div>
                    <div class="col-md-2 d-grid">
                        <input type="submit" value="Add" class="btn btn-primary"/>
                    </div>
                    <input type="hidden" name="action" value="AddProduct"/>
                </form>
            </div>
            <div>
                <p class="success-message mt-2">${requestScope.SUCCESS_MESSAGE}</p>
                <p class="error-message mt-2">${requestScope.ERROR_MESSAGE}</p>
            </div>
            <!-- Search -->
            <form action="MainController" method="POST" class="row g-3 align-items-center mb-4">
                <div class="col-auto fw-bold">
                    <label for="searchType" class="form-label">Search by:</label>
                </div>
                <div class="col-auto">
                    <c:set var="searchType" value="${ param.searchType }"/>
                    <select name="searchType" class="form-select form-select-sm">
                        <option value="byID" <c:if test="${searchType eq 'byID'}">selected</c:if>>ID</option>
                        <option value="byName" <c:if test="${searchType eq 'byName'}">selected</c:if>>Name</option>
                        </select>
                    </div>
                    <div class="col-auto">
                    <c:set var="search" value="${ param.search }"/>
                    <input type="text" name="search" value="${search}" placeholder="Search product" class="form-control form-control-sm"/>
                </div>
                <div class="col-auto">
                    <input type="submit" value="Search" class="btn btn-primary btn-sm"/> 
                    <input type="hidden" name="action" value="SearchProductStock"/> <br/>
                </div>
                <small>Notice: If Search Product's ID, you have to type exactly Product's ID to find product</small>
            </form>

            <!-- Product Table -->
            <c:if test="${not empty requestScope.LIST_PRODUCT}">
                <div class="table-responsive">
                    <table class="table table-bordered table-striped align-middle text-center">
                        <thead>
                            <tr>
                                <th>NO</th>
                                <th>Product ID</th>
                                <th>Name</th>
                                <th>Price</th>
                                <th>Quantity</th>
                                <th>Edit</th>
                                <th>Delete</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="product" items="${requestScope.LIST_PRODUCT}" varStatus="loop">
                                <tr>
                            <form action="MainController" method="POST">
                                <td>${loop.count}</td>
                                <td><input type="text" name="id" value="${product.id}" readonly class="form-control form-control-sm"/></td>
                                <td><input type="text" name="name" value="${product.name}" required class="form-control form-control-sm"/></td>
                                <td><input type="text" name="price" value="${product.price}" required class="form-control form-control-sm"/></td>
                                <td><input type="text" name="quantity" value="${product.quantity}" required class="form-control form-control-sm"/></td>
                                <td>
                                    <input type="submit" value="Edit" class="btn btn-primary btn-sm"/>
                                    <input type="hidden" name="action" value="EditProduct"/>
                                </td>
                            </form>
                            <td>
                                <form action="MainController" method="POST">
                                    <input type="submit" value="Delete" class="btn btn-danger btn-sm"/>
                                    <input type="hidden" name="action" value="DeleteProduct"/>
                                    <input type="hidden" name="id" value="${product.id}"/>
                                </form>
                            </td>
                            </tr>
                        </c:forEach>
                        </tbody>
                    </table>
                </div>

                <!-- Pagination -->
                <c:set var="actionName" value="${requestScope.CURRENT_ACTION}" />
                <c:if test="${TOTAL_PAGES > 1}">
                    <div class="pagination">
                        <c:if test="${CURRENT_PAGE > 1}">
                            <a class="page-link" href="MainController?action=${actionName}&page=${CURRENT_PAGE - 1}&search=${param.search}&searchType=${param.searchType}">&laquo; Previous</a>
                        </c:if>

                        <c:forEach begin="1" end="${TOTAL_PAGES}" var="i">
                            <c:choose>
                                <c:when test="${i == CURRENT_PAGE}">
                                    <span class="current-page">${i}</span>
                                </c:when>
                                <c:otherwise>
                                    <a class="page-link" href="MainController?action=${actionName}&page=${i}&search=${param.search}&searchType=${param.searchType}">${i}</a>
                                </c:otherwise>
                            </c:choose>
                        </c:forEach>

                        <c:if test="${CURRENT_PAGE < TOTAL_PAGES}">
                            <a class="page-link" href="MainController?action=${actionName}&page=${CURRENT_PAGE + 1}&search=${param.search}&searchType=${param.searchType}">Next &raquo;</a>
                        </c:if>
                    </div>
                </c:if>
            </c:if>
        </div>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js"></script>
    </body>
</html>
