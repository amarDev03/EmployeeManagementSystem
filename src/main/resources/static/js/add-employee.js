const token = localStorage.getItem("token");

if (!token) {
	
    window.location.replace("login.html");
}

const employeeForm = document.getElementById("employeeForm");

employeeForm.addEventListener("submit", async function (event) {

    event.preventDefault();

    const employee = {
		
        firstName: document.getElementById("firstName").value.trim(),
        lastName: document.getElementById("lastName").value.trim(),
        email: document.getElementById("email").value.trim(),
        phone: document.getElementById("phone").value.trim(),
        department: document.getElementById("department").value.trim(),
        designation: document.getElementById("designation").value.trim(),
        salary: document.getElementById("salary").value
    };

    const photo = document.getElementById("photo").files[0];

    if (!photo) {
		
        alert("Please select employee photo");
		
        return;
    }

    const formData = new FormData();

    formData.append("employee", new Blob([JSON.stringify(employee)], {
		
            type: "application/json"
        })
    );

    formData.append("photo", photo);

    try {

        const response = await fetch("/api/employees", {

            method: "POST",

            headers: {
				
                "Authorization": "Bearer " + token
            },

            body: formData

        });

        if (response.status === 401 || response.status === 403) {

            localStorage.removeItem("token");

            window.location.replace("login.html");

            return;
        }

        if (response.ok) {

            alert("Employee Added Successfully");

            window.location.href = "employee.html";

        } 
		
		else {

            const error = await response.text();

            alert("Failed\n" + error);

        }

    } 
	
	catch (error) {

        console.error(error);

        alert("Server Error");

    }

});


function logout() {

    if (confirm("Are you sure you want to logout?")) {

        localStorage.removeItem("token");

        window.location.replace("login.html");

    }

}