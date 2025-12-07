<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin Panel - User Management System</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        }

        body {
            background: #f5f7fa;
            color: #333;
        }

        .navbar {
            background: white;
            box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
            padding: 15px 30px;
            display: flex;
            justify-content: space-between;
            align-items: center;
        }

        .logo {
            font-size: 24px;
            font-weight: bold;
            color: #667eea;
            display: flex;
            align-items: center;
            gap: 10px;
        }

        .user-info {
            display: flex;
            align-items: center;
            gap: 15px;
        }

        .user-avatar {
            width: 40px;
            height: 40px;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            border-radius: 50%;
            display: flex;
            align-items: center;
            justify-content: center;
            font-weight: bold;
        }

        .nav-links {
            display: flex;
            gap: 20px;
        }

        .nav-link {
            padding: 8px 16px;
            text-decoration: none;
            color: #555;
            border-radius: 6px;
            transition: all 0.3s ease;
        }

        .nav-link:hover {
            background: #f0f2f5;
            color: #667eea;
        }

        .nav-link.active {
            background: #667eea;
            color: white;
        }

        .logout-btn {
            background: #ff4757;
            color: white;
            border: none;
            padding: 8px 16px;
            border-radius: 6px;
            cursor: pointer;
            font-weight: 500;
        }

        .logout-btn:hover {
            background: #ff3742;
        }

        .admin-badge {
            background: #ff6b6b;
            color: white;
            padding: 4px 12px;
            border-radius: 20px;
            font-size: 12px;
            font-weight: bold;
        }

        .container {
            max-width: 1400px;
            margin: 30px auto;
            padding: 0 20px;
        }

        .alert {
            padding: 15px 20px;
            border-radius: 8px;
            margin-bottom: 25px;
            font-size: 14px;
        }

        .alert-success {
            background-color: #d4edda;
            color: #155724;
            border: 1px solid #c3e6cb;
        }

        .alert-error {
            background-color: #f8d7da;
            color: #721c24;
            border: 1px solid #f5c6cb;
        }

        .admin-header {
            background: white;
            border-radius: 15px;
            padding: 25px;
            box-shadow: 0 5px 20px rgba(0, 0, 0, 0.08);
            margin-bottom: 30px;
            display: flex;
            justify-content: space-between;
            align-items: center;
        }

        .admin-header h1 {
            font-size: 28px;
            color: #333;
        }

        .admin-stats {
            display: flex;
            gap: 20px;
        }

        .stat-card {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            padding: 20px;
            border-radius: 10px;
            min-width: 150px;
            text-align: center;
        }

        .stat-number {
            font-size: 32px;
            font-weight: bold;
            margin-bottom: 5px;
        }

        .stat-label {
            font-size: 14px;
            opacity: 0.9;
        }

        .tabs {
            display: flex;
            gap: 10px;
            margin-bottom: 25px;
            border-bottom: 2px solid #e9ecef;
            padding-bottom: 10px;
        }

        .tab {
            padding: 10px 20px;
            background: none;
            border: none;
            color: #666;
            font-size: 16px;
            cursor: pointer;
            border-radius: 6px 6px 0 0;
            transition: all 0.3s ease;
        }

        .tab:hover {
            background: #f0f2f5;
            color: #667eea;
        }

        .tab.active {
            background: #667eea;
            color: white;
        }

        .tab-content {
            display: none;
        }

        .tab-content.active {
            display: block;
        }

        .card {
            background: white;
            border-radius: 15px;
            padding: 25px;
            box-shadow: 0 5px 20px rgba(0, 0, 0, 0.08);
            margin-bottom: 30px;
        }

        .card h2 {
            font-size: 22px;
            margin-bottom: 20px;
            color: #495057;
            padding-bottom: 10px;
            border-bottom: 2px solid #f0f2f5;
        }

        table {
            width: 100%;
            border-collapse: collapse;
        }

        th {
            background: #f8f9fa;
            padding: 15px;
            text-align: left;
            font-weight: 600;
            color: #495057;
            border-bottom: 2px solid #e9ecef;
        }

        td {
            padding: 15px;
            border-bottom: 1px solid #e9ecef;
            color: #666;
        }

        tr:hover {
            background: #f8f9fa;
        }

        .badge {
            padding: 4px 12px;
            border-radius: 20px;
            font-size: 12px;
            font-weight: 600;
        }

        .badge-admin {
            background: #d4edda;
            color: #155724;
        }

        .badge-user {
            background: #fff3cd;
            color: #856404;
        }

        .badge-active {
            background: #d4edda;
            color: #155724;
        }

        .badge-inactive {
            background: #f8d7da;
            color: #721c24;
        }

        .action-buttons {
            display: flex;
            gap: 10px;
        }

        .btn {
            padding: 8px 16px;
            border: none;
            border-radius: 6px;
            font-size: 14px;
            font-weight: 500;
            cursor: pointer;
            transition: all 0.3s ease;
        }

        .btn-small {
            padding: 6px 12px;
            font-size: 12px;
        }

        .btn-primary {
            background: #667eea;
            color: white;
        }

        .btn-primary:hover {
            background: #5a6fd8;
        }

        .btn-danger {
            background: #ff4757;
            color: white;
        }

        .btn-danger:hover {
            background: #ff3742;
        }

        .btn-success {
            background: #28a745;
            color: white;
        }

        .btn-success:hover {
            background: #218838;
        }

        .form-group {
            margin-bottom: 20px;
        }

        .form-group label {
            display: block;
            margin-bottom: 8px;
            color: #555;
            font-weight: 500;
            font-size: 14px;
        }

        .form-control {
            width: 100%;
            padding: 12px 16px;
            border: 2px solid #e1e5e9;
            border-radius: 8px;
            font-size: 15px;
            transition: border-color 0.3s ease;
        }

        .form-control:focus {
            outline: none;
            border-color: #667eea;
            box-shadow: 0 0 0 3px rgba(102, 126, 234, 0.1);
        }

        .form-row {
            display: grid;
            grid-template-columns: repeat(2, 1fr);
            gap: 20px;
        }

        .log-entry {
            padding: 15px;
            border-left: 4px solid #667eea;
            background: #f8f9fa;
            margin-bottom: 10px;
            border-radius: 0 8px 8px 0;
        }

        .log-header {
            display: flex;
            justify-content: space-between;
            margin-bottom: 5px;
        }

        .log-action {
            font-weight: 600;
            color: #495057;
        }

        .log-time {
            font-size: 12px;
            color: #6c757d;
        }

        .log-description {
            font-size: 14px;
            color: #666;
        }

        .log-user {
            font-size: 12px;
            color: #667eea;
            margin-top: 5px;
        }

        .footer {
            text-align: center;
            margin-top: 40px;
            padding: 20px;
            color: #6c757d;
            font-size: 14px;
            border-top: 1px solid #e9ecef;
        }

        @media (max-width: 992px) {
            .form-row {
                grid-template-columns: 1fr;
            }

            .admin-stats {
                flex-wrap: wrap;
            }

            table {
                display: block;
                overflow-x: auto;
            }
        }
    </style>
</head>
<body>
    <nav class="navbar">
        <div class="logo">
            <span>⚙️</span>
            <span>Admin Panel</span>
            <span class="admin-badge">ADMIN</span>
        </div>

        <div class="user-info">
            <div class="user-avatar">
                ${admin.username.charAt(0).toUpperCase()}
            </div>
            <div>
                <strong>${admin.username}</strong>
                <div style="font-size: 12px; color: #666;">Administrator</div>
            </div>
        </div>

        <div class="nav-links">
            <a href="profile" class="nav-link">My Profile</a>
            <a href="admin" class="nav-link active">Admin Panel</a>
            <form action="logout" method="get" style="display: inline;">
                <button type="submit" class="logout-btn">Logout</button>
            </form>
        </div>
    </nav>

    <div class="container">
        <c:if test="${not empty success}">
            <div class="alert alert-success">
                ✅ ${success}
            </div>
        </c:if>

        <c:if test="${not empty error}">
            <div class="alert alert-error">
                ❌ ${error}
            </div>
        </c:if>

        <div class="admin-header">
            <h1>Administrator Dashboard</h1>
            <div class="admin-stats">
                <div class="stat-card">
                    <div class="stat-number">${users.size()}</div>
                    <div class="stat-label">Total Users</div>
                </div>
                <div class="stat-card">
                    <div class="stat-number">
                        <c:set var="adminCount" value="0" />
                        <c:forEach var="u" items="${users}">
                            <c:if test="${u.admin}">
                                <c:set var="adminCount" value="${adminCount + 1}" />
                            </c:if>
                        </c:forEach>
                        ${adminCount}
                    </div>
                    <div class="stat-label">Administrators</div>
                </div>
            </div>
        </div>

        <div class="tabs">
            <button class="tab active" onclick="switchTab('users')">👥 Users</button>
            <button class="tab" onclick="switchTab('create')">➕ Create User</button>
            <button class="tab" onclick="switchTab('audit')">📊 Audit Logs</button>
        </div>

        <!-- Users Tab -->
        <div id="users-tab" class="tab-content active">
            <div class="card">
                <h2>User Management</h2>
                <table>
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Username</th>
                            <th>Name</th>
                            <th>Email</th>
                            <th>Role</th>
                            <th>Status</th>
                            <th>Created</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="user" items="${users}">
                            <tr>
                                <td>#${user.id}</td>
                                <td>
                                    <strong>${user.username}</strong>
                                    <c:if test="${user.id == admin.id}">
                                        <span style="color: #667eea; font-size: 12px;">(You)</span>
                                    </c:if>
                                </td>
                                <td>${user.fullName}</td>
                                <td>${user.email}</td>
                                <td>
                                    <span class="badge ${user.admin ? 'badge-admin' : 'badge-user'}">
                                        ${user.role}
                                    </span>
                                </td>
                                <td>
                                    <span class="badge ${user.isActive ? 'badge-active' : 'badge-inactive'}">
                                        ${user.isActive ? 'Active' : 'Inactive'}
                                    </span>
                                </td>
                                <td>${user.createdAt.toLocalDate()}</td>
                                <td>
                                    <div class="action-buttons">
                                        <c:if test="${user.id != admin.id}">
                                            <form action="admin" method="post" style="display: inline;">
                                                <input type="hidden" name="action" value="deactivateUser">
                                                <input type="hidden" name="userId" value="${user.id}">
                                                <button type="submit" class="btn btn-danger btn-small"
                                                        onclick="return confirm('Deactivate ${user.username}?')">
                                                    Deactivate
                                                </button>
                                            </form>
                                            <form action="admin" method="post" style="display: inline;">
                                                <input type="hidden" name="action" value="resetPassword">
                                                <input type="hidden" name="userId" value="${user.id}">
                                                <button type="submit" class="btn btn-primary btn-small"
                                                        onclick="return confirm('Reset password for ${user.username}?')">
                                                    Reset Password
                                                </button>
                                            </form>
                                        </c:if>
                                    </div>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
        </div>

        <!-- Create User Tab -->
        <div id="create-tab" class="tab-content">
            <div class="card">
                <h2>Create New User</h2>
                <form action="admin" method="post">
                    <input type="hidden" name="action" value="createUser">

                    <div class="form-row">
                        <div class="form-group">
                            <label for="username">Username *</label>
                            <input type="text" id="username" name="username" class="form-control" required>
                        </div>

                        <div class="form-group">
                            <label for="email">Email Address *</label>
                            <input type="email" id="email" name="email" class="form-control" required>
                        </div>
                    </div>

                    <div class="form-row">
                        <div class="form-group">
                            <label for="firstName">First Name</label>
                            <input type="text" id="firstName" name="firstName" class="form-control">
                        </div>

                        <div class="form-group">
                            <label for="lastName">Last Name</label>
                            <input type="text" id="lastName" name="lastName" class="form-control">
                        </div>
                    </div>

                    <div class="form-group">
                        <label for="role">Role *</label>
                        <select id="role" name="role" class="form-control" required>
                            <option value="USER">Regular User</option>
                            <option value="ADMIN">Administrator</option>
                        </select>
                        <small style="color: #666; font-size: 12px;">
                            A temporary password will be generated automatically
                        </small>
                    </div>

                    <button type="submit" class="btn btn-success">Create User</button>
                </form>
            </div>
        </div>

        <!-- Audit Logs Tab -->
        <div id="audit-tab" class="tab-content">
            <div class="card">
                <h2>Recent Audit Logs</h2>
                <c:forEach var="log" items="${recentLogs}">
                    <div class="log-entry">
                        <div class="log-header">
                            <span class="log-action">${log.action}</span>
                            <span class="log-time">${log.timestamp}</span>
                        </div>
                        <div class="log-description">${log.description}</div>
                        <div class="log-user">
                            IP: ${log.ipAddress} |
                            User ID: ${log.userId != null ? log.userId : 'System'}
                        </div>
                    </div>
                </c:forEach>

                <c:if test="${empty recentLogs}">
                    <div style="text-align: center; padding: 40px; color: #666;">
                        No audit logs found
                    </div>
                </c:if>
            </div>
        </div>

        <div class="footer">
            <p>Administrator Dashboard | User Management System v1.0</p>
            <p>All actions are logged and monitored for security purposes</p>
        </div>
    </div>

    <script>
        function switchTab(tabName) {
            // Hide all tabs
            document.querySelectorAll('.tab-content').forEach(tab => {
                tab.classList.remove('active');
            });

            // Remove active class from all tab buttons
            document.querySelectorAll('.tab').forEach(tab => {
                tab.classList.remove('active');
            });

            // Show selected tab
            document.getElementById(tabName + '-tab').classList.add('active');

            // Activate clicked tab button
            event.target.classList.add('active');
        }

        // Auto-refresh audit logs every 30 seconds
        setInterval(function() {
            if (document.getElementById('audit-tab').classList.contains('active')) {
                location.reload();
            }
        }, 30000);

        // Confirm dangerous actions
        document.addEventListener('DOMContentLoaded', function() {
            const dangerousButtons = document.querySelectorAll('.btn-danger');
            dangerousButtons.forEach(button => {
                button.addEventListener('click', function(e) {
                    if (!confirm('Are you sure you want to perform this action?')) {
                        e.preventDefault();
                    }
                });
            });
        });
    </script>
</body>
</html>