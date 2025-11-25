<%@page import="sample.user.UserDTO"%>
<%@page import="sample.user.UserERROR"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Admin: Create User</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/css/bootstrap.min.css"
              rel="stylesheet" crossorigin="anonymous">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.0/font/bootstrap-icons.css" rel="stylesheet">

        <style>
            body {
                background-color: #f8f9fa;
                font-family: 'Segoe UI', sans-serif;
            }

            .create-user-container {
                max-width: 600px;
                margin: 60px auto;
                background-color: white;
                padding: 30px 40px;
                border-radius: 12px;
                box-shadow: 0 4px 16px rgba(0, 0, 0, 0.05);
            }

            .create-header h1 {
                font-size: 26px;
                font-weight: bold;
                color: #343a40;
            }

            .subtitle {
                font-size: 14px;
                color: #6c757d;
                margin-bottom: 25px;
            }

            .form-group {
                margin-bottom: 18px;
            }

            .form-label i {
                margin-right: 6px;
                color: #0d6efd;
            }

            .form-control, .form-select {
                padding: 10px;
            }

            .btn-custom {
                background-color: #0d6efd;
                color: white;
            }

            .btn-custom:hover {
                background-color: #0b5ed7;
            }

            .error {
                font-size: 13px;
                color: #dc3545;
                margin-top: 4px;
                display: block;
            }

            .role-info {
                background-color: #f1f3f5;
                padding: 12px 15px;
                border-radius: 8px;
                font-size: 14px;
                margin-bottom: 20px;
            }

            .role-info h6 {
                margin-bottom: 8px;
                font-weight: 600;
            }

            .form-actions {
                margin-top: 25px;
            }

            .form-actions button {
                min-width: 130px;
                margin-right: 10px;
            }

            .back-actions {
                margin-top: 20px;
                text-align: center;
            }
        </style>
    </head>
    <body>

        <c:if test="${empty LOGIN_USER or 'AD' ne LOGIN_USER.roleID }">
            <c:redirect url="login.jsp"/>
        </c:if>

        <div class="create-user-container">
            <div class="create-header text-center mb-4">
                <h1><i class="bi bi-person-plus"></i> Create New User</h1>
                <p class="subtitle">Add a new user to the system</p>
            </div>

            <form action="MainController" method="POST">
                <div class="form-group">
                    <label class="form-label"><i class="bi bi-person-badge"></i> User ID</label>
                    <input type="text" name="userID" value="" required class="form-control" placeholder="Enter unique user ID"/>
                    <span class="error">${ USER_ERROR.userIDError }</span>
                </div>

                <div class="form-group">
                    <label class="form-label"><i class="bi bi-person"></i> Full Name</label>
                    <input type="text" name="fullName" value="" required class="form-control" placeholder="Enter full name"/>
                    <span class="error">${ USER_ERROR.fullNameError }</span>
                </div>

                <div class="form-group">
                    <label class="form-label"><i class="bi bi-shield-check"></i> Role</label>
                    <select name="roleID" class="form-select">
                        <option value="AD">Admin (Administrator)</option>
                        <option value="US" selected>User (Regular User)</option>
                    </select>
                    <span class="error">${ USER_ERROR.roleIDError }</span>
                </div>

                <div class="role-info">
                    <h6><i class="bi bi-info-circle"></i> Role Information:</h6>
                    <ul class="mb-0">
                        <li><strong>Manager (AD):</strong> Full administrative access</li>
                        <li><strong>User (US):</strong> Standard user privileges</li>
                    </ul>
                </div>

                <div class="form-group">
                    <label class="form-label"><i class="bi bi-lock"></i> Password</label>
                    <input type="password" name="password" value="" required class="form-control" placeholder="Enter secure password"/>
                    <span class="error">${ USER_ERROR.passwordError }</span>
                </div>

                <div class="form-group">
                    <label class="form-label"><i class="bi bi-lock-fill"></i> Confirm Password</label>
                    <input type="password" name="confirm" value="" required class="form-control" placeholder="Confirm password"/>
                </div>

                <div class="form-actions text-center">
                    <button type="submit" name="action" value="Create" class="btn btn-custom">
                        <i class="bi bi-plus-circle"></i> Create User
                    </button>
                    <button type="reset" name="Reset" class="btn btn-secondary">
                        <i class="bi bi-arrow-clockwise"></i> Reset Form
                    </button>
                </div>

                <input type="hidden" name="search" value=""/>
            </form>

            <div class="back-actions mt-4">
                <form action="MainController" method="POST">
                    <button type="submit" class="btn btn-outline-secondary">
                        <i class="bi bi-arrow-left"></i> Back to Dashboard
                    </button>
                    <input type="hidden" name="action" value="ViewAdminPage"/>
                </form>
            </div>
        </div>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js"
        crossorigin="anonymous"></script>
    </body>
</html>
