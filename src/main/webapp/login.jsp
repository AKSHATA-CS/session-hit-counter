<!DOCTYPE html>
<html>
<head>
    <title>Login - Activity Tracker</title>
    <link rel="stylesheet" type="text/css" href="style.css">
</head>
<body>
    <div class="dashboard">
        <h2>Welcome</h2>
        <form action="counter" method="post">
            <input type="text" name="username" placeholder="Enter your name" required 
                   style="padding:10px; border-radius:5px; border:1px solid #ccc; width:80%;">
            <br><br>
            <button type="submit" class="action-card blue" style="border:none; cursor:pointer; width:100%;">
                Start Session
            </button>
        </form>
    </div>
</body>
</html>