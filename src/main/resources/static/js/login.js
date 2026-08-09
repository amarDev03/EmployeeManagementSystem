const loginForm = document.getElementById("loginForm");

loginForm.addEventListener("submit", async function (event) {

    event.preventDefault();

    const username = document.getElementById("username").value.trim();
    const password = document.getElementById("password").value.trim();

    if (username === "" || password === "") {
        alert("Please enter username and password");
        return;
    }

    try {

        const response = await fetch("/api/auth/login", {

            method: "POST",

            headers: {
                "Content-Type": "application/json"
            },

            body: JSON.stringify({
                username: username,
                password: password
            })
        });

        if (response.ok) {

            const data = await response.json();

            // JWT Token Save
            localStorage.setItem("token", data.accessToken);

            alert("Login Successful");

            // Dashboard Page
            window.location.href = "dashboard.html";

        } else {

            const error = await response.text();
            alert("Login Failed\n" + error);
        }

    } catch (error) {

        console.error(error);
        alert("Server Error");
    }

});