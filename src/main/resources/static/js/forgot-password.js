const sendOtpForm = document.getElementById("sendOtpForm");
const verifyOtpForm = document.getElementById("verifyOtpForm");
const resetPasswordForm = document.getElementById("resetPasswordForm");

const emailInput = document.getElementById("email");
const otpInput = document.getElementById("otp");
const newPasswordInput = document.getElementById("newPassword");
const confirmPasswordInput = document.getElementById("confirmPassword");

const verifySection = document.getElementById("verifySection");
const resetSection = document.getElementById("resetSection");

let userEmail = "";


// =====================================
// SEND OTP
// =====================================

sendOtpForm.addEventListener("submit", async function (event) {

    event.preventDefault();

    const email = emailInput.value.trim();

    if (email === "") {

        alert("Please enter your registered email");

        return;
    }

    try {

        const response = await fetch(
            "/api/password/send-otp?email=" +
            encodeURIComponent(email),
            {
                method: "POST"
            }
        );

        const result = await response.text();

        if (response.ok) {

            userEmail = email;

            alert("OTP sent successfully");

            verifySection.style.display = "block";

            emailInput.disabled = true;

        } else {

            alert("Failed to send OTP\n" + result);
        }

    } catch (error) {

        console.error(error);

        alert("Server Error");
    }
});


// =====================================
// VERIFY OTP
// =====================================

verifyOtpForm.addEventListener("submit", async function (event) {

    event.preventDefault();

    const otp = otpInput.value.trim();

    if (otp === "") {

        alert("Please enter OTP");

        return;
    }

    try {

        const response = await fetch(
            "/api/password/verify-otp?email=" +
            encodeURIComponent(userEmail) +
            "&otp=" +
            encodeURIComponent(otp),
            {
                method: "POST"
            }
        );

        const result = await response.text();

        if (response.ok) {

            alert("OTP verified successfully");

            verifySection.style.display = "none";

            resetSection.style.display = "block";

            otpInput.disabled = true;

        } else {

            alert("Invalid OTP\n" + result);
        }

    } catch (error) {

        console.error(error);

        alert("Server Error");
    }
});


// =====================================
// RESET PASSWORD
// =====================================

resetPasswordForm.addEventListener("submit", async function (event) {

    event.preventDefault();

    const newPassword = newPasswordInput.value.trim();

    const confirmPassword =
        confirmPasswordInput.value.trim();

    if (newPassword === "" || confirmPassword === "") {

        alert("Please enter both password fields");

        return;
    }

    if (newPassword !== confirmPassword) {

        alert("Passwords do not match");

        return;
    }

    try {

        const response = await fetch(
            "/api/password/reset-password?email=" +
            encodeURIComponent(userEmail) +
            "&newPassword=" +
            encodeURIComponent(newPassword),
            {
                method: "POST"
            }
        );

        const result = await response.text();

        if (response.ok) {

            alert("Password reset successfully");

            window.location.href = "login.html";

        } else {

            alert("Password reset failed\n" + result);
        }

    } catch (error) {

        console.error(error);

        alert("Server Error");
    }
});


// =====================================
// PASSWORD SHOW / HIDE
// =====================================

const passwordToggles =
    document.querySelectorAll(".password-toggle");

passwordToggles.forEach(function (toggle) {

    toggle.addEventListener("click", function () {

        const targetId =
            this.getAttribute("data-target");

        const passwordInput =
            document.getElementById(targetId);

        const icon =
            this.querySelector("i");

        if (passwordInput.type === "password") {

            passwordInput.type = "text";

            icon.classList.remove("fa-eye");

            icon.classList.add("fa-eye-slash");

            this.setAttribute(
                "aria-label",
                "Hide password"
            );

        } else {

            passwordInput.type = "password";

            icon.classList.remove("fa-eye-slash");

            icon.classList.add("fa-eye");

            this.setAttribute(
                "aria-label",
                "Show password"
            );
        }
    });
});


// =====================================
// INPUT ICON SHOW / HIDE
// =====================================

function toggleInputIcon(input) {

    const icon =
        input.parentElement.querySelector(".input-icon");

    if (!icon) {
        return;
    }

    if (input.value.trim() !== "") {

        icon.style.opacity = "0";

    } else {

        icon.style.opacity = "1";
    }
}


// =====================================
// EMAIL ICON
// =====================================

emailInput.addEventListener("input", function () {

    toggleInputIcon(emailInput);
});


// =====================================
// OTP ICON
// =====================================

otpInput.addEventListener("input", function () {

    toggleInputIcon(otpInput);
});


// =====================================
// NEW PASSWORD ICON
// =====================================

newPasswordInput.addEventListener("input", function () {

    toggleInputIcon(newPasswordInput);
});


// =====================================
// CONFIRM PASSWORD ICON
// =====================================

confirmPasswordInput.addEventListener("input", function () {

    toggleInputIcon(confirmPasswordInput);
});