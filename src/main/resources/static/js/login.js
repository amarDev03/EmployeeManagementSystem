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

            window.location.href = "dashboard.html";

        } 
		
		else {

            const error = await response.text();
            alert("Login Failed\n" + error);
        }

    } 
	
	catch (error) {

        console.error(error);
        alert("Server Error");
    }

});

const togglePassword = document.getElementById("togglePassword");
const password =  document.getElementById("password");
togglePassword.addEventListener("click", function () {
			
            const type = password.getAttribute("type") === "password" ? "text" : "password";
            password.setAttribute("type", type);
            const icon = this.querySelector("i");

            if (type === "text") {
                icon.classList.remove("fa-eye");
                icon.classList.add("fa-eye-slash");
                this.setAttribute( "aria-label", "Hide password");

            } 
			
			else {
                icon.classList.remove("fa-eye-slash");
                icon.classList.add("fa-eye");
                this.setAttribute("aria-label", "Show password");
            }
        });
		
		const usernameInput = document.getElementById("username");
		const passwordInput = document.getElementById("password");

		const usernameIcon = usernameInput
		    .parentElement
		    .querySelector(".input-icon");

		const passwordIcon = passwordInput
		    .parentElement
		    .querySelector(".input-icon");


		function toggleInputIcon(input, icon) {

		    if (input.value.trim() !== "") {
				
		        icon.style.opacity = "0";
				
		    } 
			
			else {
				
		        icon.style.opacity = "1";
		    }
		}

		usernameInput.addEventListener("input", function () {
			
		    toggleInputIcon(usernameInput, usernameIcon);
		});


		passwordInput.addEventListener("input", function () {
			
		    toggleInputIcon(passwordInput, passwordIcon);
		});
		
		const forgotPasswordLink = document.getElementById("forgotPasswordLink");

		if (forgotPasswordLink) {
			
		    forgotPasswordLink.addEventListener("click", function () {
				
		        window.location.href = "forgot-password.html";
		    });
		}