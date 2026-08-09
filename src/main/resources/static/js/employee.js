const token = localStorage.getItem("token");

if (!token) {
    window.location.replace("login.html");
}

let currentPage = 0;
const pageSize = 5;
let totalPages = 0;

async function loadEmployees(page = 0) {

    try {

        const response = await fetch(
            `/api/employees/pagination?pageNo=${page}&pageSize=${pageSize}`,
            {
                method: "GET",
                headers: {
                    "Authorization": "Bearer " + token
                }
            }
        );

        if (response.status === 401 || response.status === 403) {

            localStorage.removeItem("token");
            window.location.replace("login.html");
            return;

        }

        if (!response.ok) {
            throw new Error("Unable to load employees");
        }

        const data = await response.json();

        currentPage = data.number;
        totalPages = data.totalPages;

        displayEmployees(data.content);
        updatePagination();

    } catch (error) {

        console.error(error);
        alert("Unable to load employees");

    }

}

function displayEmployees(employees) {

    const tbody = document.getElementById("employeeTableBody");

    tbody.innerHTML = "";

    employees.forEach(employee => {

        tbody.innerHTML += `
            <tr>

                <td>${employee.id}</td>

                <td>
                    <img src="/api/employees/photo/${employee.photo}"
                         width="60"
                         height="60"
                         class="rounded">
                </td>

                <td>${employee.firstName}</td>
                <td>${employee.lastName}</td>
                <td>${employee.email}</td>
                <td>${employee.department}</td>
                <td>${employee.designation}</td>
                <td>${employee.salary}</td>
                <td>${employee.phone}</td>

                <td>

                    <button
                        class="btn btn-warning btn-sm"
                        onclick="editEmployee(${employee.id})">

                        Edit

                    </button>

                    <button
                        class="btn btn-danger btn-sm"
                        onclick="deleteEmployee(${employee.id})">

                        Delete

                    </button>

                </td>

            </tr>
        `;

    });

}

function updatePagination() {

    document.getElementById("pageInfo").innerText =
        `Page ${currentPage + 1} of ${totalPages}`;

    document.getElementById("previousBtn").disabled =
        currentPage === 0;

    document.getElementById("nextBtn").disabled =
        currentPage >= totalPages - 1;

}

document.getElementById("previousBtn").addEventListener("click", () => {

    if (currentPage > 0) {

        loadEmployees(currentPage - 1);

    }

});

document.getElementById("nextBtn").addEventListener("click", () => {

    if (currentPage < totalPages - 1) {

        loadEmployees(currentPage + 1);

    }

});

async function searchEmployee() {

    const firstName = document.getElementById("searchInput").value.trim();

    if (firstName === "") {

        loadEmployees(currentPage);
        return;

    }

    try {

        const response = await fetch(
            "/api/employees/search?firstName=" + encodeURIComponent(firstName),
            {
                method: "GET",
                headers: {
                    "Authorization": "Bearer " + token
                }
            }
        );

        if (!response.ok) {

            throw new Error("Search Failed");

        }

        const employees = await response.json();

        displayEmployees(employees);

        document.getElementById("pageInfo").innerText = "Search Result";

    } catch (error) {

        console.error(error);
        alert("Search Failed");

    }

}

function editEmployee(id) {

    localStorage.setItem("employeeId", id);

    window.location.href = "update-employee.html";

}

async function deleteEmployee(id) {

    if (!confirm("Are you sure you want to delete this employee?")) {

        return;

    }

    try {

        const response = await fetch("/api/employees/" + id, {

            method: "DELETE",

            headers: {
                "Authorization": "Bearer " + token
            }

        });

        if (response.ok) {

            alert("Employee Deleted Successfully");

            loadEmployees(currentPage);

        } else {

            alert(await response.text());

        }

    } catch (error) {

        console.error(error);
        alert("Server Error");

    }

}

function logout() {

    if (confirm("Are you sure you want to logout?")) {

        localStorage.removeItem("token");

        window.location.replace("login.html");

    }

}

loadEmployees();