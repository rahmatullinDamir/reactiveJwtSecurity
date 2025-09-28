<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login</title>
</head>
<body>
<h1>LOGIN PAGE</h1>
<form id="loginForm">
    <input type="text" id="username" placeholder="Username" required/><br><br>
    <input type="password" id="password" placeholder="Password" required/><br><br>
    <button type="submit">Login</button>
</form>
<button id="feed_button">feed</button>
<button id="admin_button">admin panel</button>
<button id="logout">logout</button>
<a href="/registration">register!</a>
<script>
    document.getElementById('loginForm').addEventListener('submit', async (e) => {
        e.preventDefault();
        const username = document.getElementById('username').value;
        const password = document.getElementById('password').value;

        const response = await fetch('/login', {
            method: 'POST',
            headers: {'Content-Type': 'application/json'},
            body: JSON.stringify({username, password})
        });

        const data = await response.json();
        if (response.ok) {
            localStorage.setItem('token', data.token);
            alert('Login successful!');
        } else {
            alert('Login failed');
        }
    });

    document.getElementById("feed_button").addEventListener("click", async (e) => {
        const token = localStorage.getItem('token');
        console.log(localStorage.getItem('token'));
        if (!token) {
            alert("You are not log in");
            return;
        }

        const response = await fetch('/feed', {
            method: 'GET',
            headers: {
                'Authorization': 'Bearer ' + token
            }
        });
        if (response.ok) {
            console.log(response);
            document.body.innerHTML = await response.text();

        } else {
            alert("Access denied!!");
        }
    });

    document.getElementById("admin_button").addEventListener("click", async (e) => {
        const token = localStorage.getItem("token");
        if (!token) {
            alert("you are not log in");
            return;
        }

        const response = await fetch("/feed/admin", {
            method: 'GET',
            headers: {
                'Authorization': 'Bearer ' + token
            }
        });
        if (response.ok) {
            console.log(response);
            document.body.innerHTML = await response.text();
        }
        else {
            alert("ACCESS TO ADMIN PANEL DENIED!");
        }
    });

    document.getElementById("logout").addEventListener("click", async (e) => {
        localStorage.removeItem("token");
        alert("succesfull log out!");
    })
</script>
</body>
</html>