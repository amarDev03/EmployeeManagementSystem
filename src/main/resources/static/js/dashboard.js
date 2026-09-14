const token = localStorage.getItem("token");

if (!token) {
	
    window.location.href = "login.html";
}

async function loadDashboard() {

    try {

        const response = await fetch("/api/employees/pagination", {

            method: "GET",

            headers: {
				
                "Authorization": "Bearer " + token
            }

        });

        if (response.status === 401 || response.status === 403) {

            localStorage.removeItem("token");

            window.location.href = "login.html";

            return;
        }

        if (!response.ok) {
			
            throw new Error("Failed");
        }

        const data = await response.json();

        document.getElementById("totalEmployee").innerText = data.totalElements;

    } 
	
	catch (error) {

        console.error(error);

        alert("Unable to load dashboard");

    }

}

loadDashboard();

function logout() {

    if (confirm("Are you sure you want to logout?")) {

        localStorage.removeItem("token");

        window.location.replace("login.html");

    }
}