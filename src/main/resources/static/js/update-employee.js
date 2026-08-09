const token = localStorage.getItem("token");

if (!token) {
    window.location.replace("login.html");
}

const employeeId = localStorage.getItem("employeeId");

if (!employeeId) {
    alert("Employee ID not found");
    window.location.replace("employee.html");
}

const updateEmployeeForm = document.getElementById("updateEmployeeForm");


// Load employee data
async function loadEmployee() {

    try {

        const response = await fetch("/api/employees/" + employeeId, {

            method: "GET",

            headers: {
                "Authorization": "Bearer " + token
            }

        });

        if (response.status === 401 || response.status === 403) {

            localStorage.removeItem("token");
            window.location.replace("login.html");
            return;

        }

        if (!response.ok) {
            throw new Error("Unable to load employee");
        }

        const employee = await response.json();

        document.getElementById("firstName").value =
            employee.firstName || "";

        document.getElementById("lastName").value =
            employee.lastName || "";

        document.getElementById("email").value =
            employee.email || "";

        document.getElementById("phone").value =
            employee.phone || "";

        document.getElementById("department").value =
            employee.department || "";

        document.getElementById("designation").value =
            employee.designation || "";

        document.getElementById("salary").value =
            employee.salary || "";

    } catch (error) {

        console.error(error);
        alert("Unable to load employee");

    }

}


// Update employee
updateEmployeeForm.addEventListener("submit", async function (event) {

    event.preventDefault();

    const employee = {

        id: employeeId,

        firstName: document.getElementById("firstName").value.trim(),

        lastName: document.getElementById("lastName").value.trim(),

        email: document.getElementById("email").value.trim(),

        phone: document.getElementById("phone").value.trim(),

        department: document.getElementById("department").value.trim(),

        designation: document.getElementById("designation").value.trim(),

        salary: document.getElementById("salary").value

    };


    const photoInput = document.getElementById("photo");

    const formData = new FormData();


    formData.append(
        "employee",
        new Blob([JSON.stringify(employee)], {
            type: "application/json"
        })
    );


    if (photoInput.files.length > 0) {

        formData.append("photo", photoInput.files[0]);

    }


    try {

        const response = await fetch(
            "/api/employees/" + employeeId,
            {

                method: "PUT",

                headers: {
                    "Authorization": "Bearer " + token
                },

                body: formData

            }
        );


        if (response.status === 401 || response.status === 403) {

            localStorage.removeItem("token");

            window.location.replace("login.html");

            return;

        }


        if (response.ok) {

            alert("Employee Updated Successfully");

            localStorage.removeItem("employeeId");

            window.location.href = "employee.html";

        } else {

            const error = await response.text();

            alert("Update Failed\n" + error);

        }

    } catch (error) {

        console.error(error);

        alert("Server Error");

    }

});


// Logout
function logout() {

    if (confirm("Are you sure you want to logout?")) {

        localStorage.removeItem("token");

        localStorage.removeItem("employeeId");

        window.location.replace("login.html");

    }

}


// Load employee when page opens
loadEmployee();