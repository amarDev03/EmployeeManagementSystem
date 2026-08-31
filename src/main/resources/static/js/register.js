    const passwordInput = document.getElementById("password");
    const togglePassword = document.getElementById("togglePassword");

    togglePassword.addEventListener("click", function () {

        if (passwordInput.type === "password") {

            passwordInput.type = "text";

            this.innerHTML = '<i class="fa-solid fa-eye-slash"></i>';

        } else {

            passwordInput.type = "password";

            this.innerHTML = '<i class="fa-solid fa-eye"></i>';
        }

    });

    const confirmPasswordInput = document.getElementById("confirmPassword");
    const toggleConfirmPassword = document.getElementById("toggleConfirmPassword");

    toggleConfirmPassword.addEventListener("click", function () {

        if (confirmPasswordInput.type === "password") {

            confirmPasswordInput.type = "text";

            this.innerHTML = '<i class="fa-solid fa-eye-slash"></i>';

        } else {

            confirmPasswordInput.type = "password";

            this.innerHTML = '<i class="fa-solid fa-eye"></i>';
        }

    });

    function showMessage(message, type) {

        const messageBox = document.getElementById("message");

        messageBox.textContent = message;

        messageBox.className = "message " + type;

    }

    document
        .getElementById("registerForm")
        .addEventListener("submit", async function (event) {

            event.preventDefault();

            const name =  document.getElementById("name")
                    .value
                    .trim();

            const username = document.getElementById("username")
                    .value
                    .trim();

            const email = document.getElementById("email")
                    .value
                    .trim();

            const password = document.getElementById("password")
                    .value;

            const confirmPassword = document.getElementById("confirmPassword")
                    .value;

            const registerButton = document.getElementById("registerButton");

            if (name === "") {

                showMessage("Please enter your full name.", "error");

                return;
            }


            if (username === "") {

                showMessage("Please enter username." , "error");

                return;
            }


            if (email === "") {

                showMessage("Please enter your email." , "error");

                return;
            }


            if (password === "") {

                showMessage("Please enter password." , "error");

                return;
            }


            if (password.length < 4) {

                showMessage("Password must contain at least 4 characters." , "error");

                return;
            }


            if (password !== confirmPassword) {

                showMessage("Password and Confirm Password do not match." , "error");

                return;
            }

            registerButton.disabled = true;

            registerButton.innerHTML = '<i class="fa-solid fa-spinner fa-spin"></i> Creating Account...';

            try {

                const response = await fetch( "/api/auth/register",
                    {
                        method: "POST",

                        headers: {"Content-Type": "application/json"
                        },

                        body: JSON.stringify({

                            name: name,
                            username: username,
                            email: email,
                            password: password

                        })
                    }
                );

                const result = await response
                        .json()
                        .catch(() => null);

                if (response.ok) {

                    showMessage( "Account created successfully! Redirecting to login...", "success");

                    document
                        .getElementById("registerForm")
                        .reset();

                    setTimeout(function () {

                        window.location.href = "login.html";

                    }, 1500);

                    return;
                }

                let errorMessage = "Unable to create account.";

                if (result) {

                    if (result.message) {

                        errorMessage = result.message;

                    } else if (result.error) {

                        errorMessage = result.error;

                    }

                }


                showMessage(errorMessage, "error");

                registerButton.disabled = false;

                registerButton.innerHTML = '<i class="fa-solid fa-user-plus"></i> Create Account';

            } catch (error) {

                console.error("Registration Error:", error);

                showMessage( "Server se connection nahi ho pa raha. Please check that Spring Boot is running." , "error");


                registerButton.disabled = false;

                registerButton.innerHTML = '<i class="fa-solid fa-user-plus"></i> Create Account';

            }

        });
		
		// =====================================
		// INPUT ICON SHOW / HIDE
		// =====================================

		const inputs = document.querySelectorAll(".form-control");

		inputs.forEach(function (input) {

		    const icon = input.parentElement.querySelector(".input-icon");

		    input.addEventListener("input", function () {

		        if (input.value.trim() !== "") {
		            icon.style.opacity = "0";
		        } else {
		            icon.style.opacity = "1";
		        }

		    });

		});