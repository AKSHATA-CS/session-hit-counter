<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Activity Tracker</title>
    <link rel="stylesheet" type="text/css" href="style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
</head>
<body>
    <div class="dashboard">
        <header>
            <h1>Hello, ${userName}!</h1>
            <p>Your Database ID is: <strong>${userId}</strong></p>
        </header>

        <div class="counter-section">
            <span class="label">Your Session Clicks</span>
            <div class="count-number">${sessionCount}</div>
            <hr>
            <span class="label">Total World Hits (All Users)</span>
            <div class="count-number" style="font-size: 2rem; color: #1cc88a;">${totalHits}</div>
        </div>

        <div class="action-grid">
            <a href="counter" class="action-card blue">
                <i class="fas fa-mouse-pointer"></i>
                <span>Click to Increment</span>
            </a>
            <a href="login.jsp" class="action-card orange">
                <i class="fas fa-sign-out-alt"></i>
                <span>New User</span>
            </a>
        </div>
    </div>
</body>
</html>