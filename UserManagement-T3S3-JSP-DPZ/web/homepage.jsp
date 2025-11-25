<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Homepage</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/css/bootstrap.min.css" 
              rel="stylesheet" crossorigin="anonymous">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.0/font/bootstrap-icons.css" rel="stylesheet">

        <style>
            body {
                background: linear-gradient(to right, #f8f9fa, #e3f2fd);
                font-family: 'Segoe UI', sans-serif;
                min-height: 100vh;
                display: flex;
                justify-content: center;
                align-items: center;
            }

            .homepage-container {
                text-align: center;
                padding: 40px;
                background-color: white;
                border-radius: 16px;
                box-shadow: 0 6px 24px rgba(0, 0, 0, 0.1);
                width: 100%;
                max-width: 500px;
            }

            .logo-placeholder {
                font-size: 50px;
                color: #0d6efd;
                margin-bottom: 20px;
            }

            .welcome-title {
                font-size: 26px;
                font-weight: bold;
                color: #343a40;
            }

            .store-name {
                color: #0d6efd;
                font-size: 32px;
                display: inline-block;
                margin-top: 5px;
            }

            .subtitle {
                font-size: 14px;
                color: #6c757d;
                margin: 20px 0;
            }

            .login-form .btn-login {
                background-color: #0d6efd;
                color: white;
                padding: 10px 20px;
                font-size: 16px;
                border: none;
                border-radius: 8px;
                transition: 0.3s;
            }

            .login-form .btn-login:hover {
                background-color: #0b5ed7;
            }
        </style>
    </head>
    <body>

        <div class="homepage-container">
            <div class="logo-container">
                <%-- <img src="images/logo.png" alt="Logo" class="logo"/> --%>
                <div class="logo-placeholder">
                    <i class="bi bi-shop-window"></i>
                </div>
            </div>

            <h1 class="welcome-title">
                Welcome to<br>
                <span class="store-name">Big Noodle Store</span>
            </h1>

            <p class="subtitle">
                <i class="bi bi-star-fill text-warning"></i>
                Your trusted partner for quality products
                <i class="bi bi-star-fill text-warning"></i>
            </p>

            <form action="MainController" class="login-form">
                <button type="submit" class="btn btn-login">
                    <i class="bi bi-box-arrow-in-right me-1"></i>
                    Login to Continue
                </button>
                <input type="hidden" name="action" value="ViewLoginPage"/>
            </form>
        </div>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js" crossorigin="anonymous"></script>
    </body>
</html>
