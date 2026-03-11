<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Interactive Session Counter</title>
    <link rel="stylesheet" type="text/css" href="style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
</head>
<body>

    <div class="dashboard">
        <header>
            <h1>Activity Tracker</h1>
            <p>Monitoring your current session engagement</p>
        </header>

        <div class="counter-section">
            <span class="label">Total Session Actions</span>
            <div class="count-number">${sessionCount != null ? sessionCount : 0}</div>
        </div>
        <div class="counter-section">
    <span class="label">Your Session Clicks</span>
    <div class="count-number">${sessionCount}</div>
    
    <hr>
    
    <span class="label">Total World Hits (DB)</span>
    <div class="count-number" style="font-size: 2rem; color: #1cc88a;">${totalHits}</div>
</div>

        <div class="action-grid">
            <a href="counter" class="action-card blue">
                <i class="fas fa-plus-circle"></i>
                <span>Quick Add</span>
            </a>
            
            <a href="counter" class="action-card green">
                <i class="fas fa-sync-alt"></i>
                <span>Refresh Data</span>
            </a>
            
            <a href="counter" class="action-card orange">
                <i class="fas fa-bolt"></i>
                <span>Boost Count</span>
            </a>
            
            <a href="counter" class="action-card purple">
                <i class="fas fa-mouse-pointer"></i>
                <span>Click Me</span>
            </a>
        </div>
    </div>

</body>
</html>