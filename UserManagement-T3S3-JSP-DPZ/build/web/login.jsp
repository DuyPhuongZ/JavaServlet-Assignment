<%@page contentType="text/html" pageEncoding="UTF-8"%> 
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>LOGIN PAGE</title>
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/css/bootstrap.min.css" 
              rel="stylesheet" crossorigin="anonymous">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.0/font/bootstrap-icons.css" rel="stylesheet">

        <style>
            body {
                background: linear-gradient(to right, #e3f2fd, #f8f9fa);
                font-family: 'Segoe UI', sans-serif;
                min-height: 100vh;
                display: flex;
                justify-content: center;
                align-items: center;
            }

            .login-container {
                background-color: white;
                padding: 40px 30px;
                border-radius: 12px;
                box-shadow: 0 6px 24px rgba(0, 0, 0, 0.08);
                width: 100%;
                max-width: 420px;
            }

            .form-title {
                text-align: center;
                font-weight: bold;
                margin-bottom: 25px;
                font-size: 24px;
                color: #343a40;
            }

            .error-message {
                color: #dc3545;
                font-size: 14px;
                margin-top: 10px;
                text-align: center;
            }

            .checkout-message {
                color: #0d6efd;
                font-size: 14px;
                font-weight: 500;
                margin-top: 10px;
                text-align: center;
            }

            .g-recaptcha {
                margin: 20px 0;
                display: flex;
                justify-content: center;
            }

            .btn-danger {
                background-color: #dc3545;
                border-color: #dc3545;
            }

            .btn-danger:hover {
                background-color: #bb2d3b;
            }

            .btn-link {
                font-size: 14px;
            }

            hr {
                margin: 25px 0;
            }
        </style>
    </head>
    <body>

        <div class="login-container">
            <h2 class="form-title">Login Information</h2>

            <form action="MainController" method="POST">
                <div class="mb-3">
                    <label for="userID" class="form-label">User ID</label>
                    <input type="text" class="form-control" name="userID" id="userID" required />
                </div>

                <div class="mb-3">
                    <label for="password" class="form-label">Password</label>
                    <input type="password" class="form-control" name="password" id="password" required />
                </div>

                <div class="g-recaptcha" data-sitekey="data-sitekey"></div>

                <c:if test="${CHECKING_OUT eq 'true'}">
                    <p class="checkout-message">Log In To Continue Check Out</p>
                    <input type="hidden" name="CHECKING_OUT" value="true"/>
                </c:if>

                <c:if test="${not empty ERROR_MESSAGE}">
                    <p class="error-message">${ERROR_MESSAGE}</p>
                </c:if>

                <div class="d-grid gap-2 mt-3">
                    <button type="submit" name="action" value="Login" class="btn btn-primary">
                        <i class="bi bi-box-arrow-in-right me-1"></i> Login
                    </button>
                    <button type="reset" class="btn btn-secondary">Reset</button>
                </div>
            </form>

            <hr/>

            <form action="MainController" method="GET" class="mb-3">
                <input type="hidden" name="action" value="LoginGoogle" />
                <button type="submit" class="btn btn-danger w-100">
                    <i class="bi bi-google me-1"></i> Login with Google
                </button>
                <c:if test="${CHECKING_OUT eq 'true'}">
                    <input type="hidden" name="CHECKING_OUT" value="true"/>
                </c:if>
            </form>

            <div class="text-center mt-3">
                <a href="MainController?action=Shopping_Page" class="btn btn-warning">
                    <i class="bi bi-shop-window me-1"></i> Store
                </a>
            </div>


        </div>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js" crossorigin="anonymous"></script>
        <script src="https://www.google.com/recaptcha/api.js" async defer></script>
    </body>
</html>
