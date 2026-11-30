const API = "/api/v1/employees";
const form = document.getElementById("employeeForm");
const table = document.getElementById("employeeTable");
const messageBox = document.getElementById("message");

function showMessage(message, type = "success") {
    messageBox.textContent = message;
    messageBox.className = `alert alert-${type}`;
    window.scrollTo({ top: 0, behavior: "smooth" });
}
function hideMessage() {
    messageBox.className = "alert d-none";
}
async function request(url, options = {}) {
    const response = await fetch(url, {
        headers: { "Content-Type": "application/json", ...(options.headers || {}) },
        ...options
    });
    if (!response.ok) {
        let detail = `Request failed (${response.status})`;
        try {
            const body = await response.json();
            detail = Object.values(body).join(", ") || detail;
        } catch (_) {}
        throw new Error(detail);
    }
    if (response.status === 204) return null;
    return response.json();
}
function renderEmployees(employees) {
    document.getElementById("employeeCount").textContent = `${employees.length} employees`;
    if (!employees.length) {
        table.innerHTML = '<tr><td colspan="6" class="text-center text-muted">No employees found</td></tr>';
        return;
    }
    table.innerHTML = employees.map(e => `
        <tr>
            <td>${e.empNo}</td><td>${escapeHtml(e.empName)}</td><td>${e.doj}</td>
            <td>${escapeHtml(e.gender)}</td><td>${Number(e.bsalary).toFixed(2)}</td>
            <td class="text-nowrap">
                <button class="btn btn-sm btn-warning me-1" onclick="editEmployee(${e.empNo})">Edit</button>
                <button class="btn btn-sm btn-danger" onclick="deleteEmployee(${e.empNo})">Delete</button>
            </td>
        </tr>`).join("");
}
function escapeHtml(value) {
    return String(value).replace(/[&<>"']/g, c => ({
        "&": "&amp;", "<": "&lt;", ">": "&gt;", '"': "&quot;", "'": "&#039;"
    })[c]);
}
async function loadEmployees() {
    try { renderEmployees(await request(API)); }
    catch (error) { showMessage(error.message, "danger"); }
}
function clearForm() {
    form.reset();
    document.getElementById("empNo").value = "";
    document.getElementById("formHeading").textContent = "Add Employee";
    document.getElementById("saveButton").textContent = "Save Employee";
}
form.addEventListener("submit", async event => {
    event.preventDefault();
    hideMessage();
    const id = document.getElementById("empNo").value;
    const employee = {
        empName: document.getElementById("empName").value.trim(),
        doj: document.getElementById("doj").value,
        gender: document.getElementById("gender").value,
        bsalary: Number(document.getElementById("bsalary").value)
    };
    try {
        await request(id ? `${API}/${id}` : API, {
            method: id ? "PUT" : "POST", body: JSON.stringify(employee)
        });
        showMessage(id ? "Employee updated successfully." : "Employee added successfully.");
        clearForm();
        await loadEmployees();
    } catch (error) { showMessage(error.message, "danger"); }
});
async function editEmployee(id) {
    try {
        const e = await request(`${API}/${id}`);
        document.getElementById("empNo").value = e.empNo;
        document.getElementById("empName").value = e.empName;
        document.getElementById("doj").value = e.doj;
        document.getElementById("gender").value = e.gender;
        document.getElementById("bsalary").value = e.bsalary;
        document.getElementById("formHeading").textContent = `Edit Employee #${id}`;
        document.getElementById("saveButton").textContent = "Update Employee";
        window.scrollTo({ top: 0, behavior: "smooth" });
    } catch (error) { showMessage(error.message, "danger"); }
}
async function deleteEmployee(id) {
    if (!confirm(`Delete employee #${id}?`)) return;
    try {
        await request(`${API}/${id}`, { method: "DELETE" });
        showMessage("Employee deleted successfully.");
        await loadEmployees();
    } catch (error) { showMessage(error.message, "danger"); }
}
document.getElementById("cancelEdit").addEventListener("click", clearForm);
document.getElementById("showAll").addEventListener("click", loadEmployees);
document.getElementById("prefixSearch").addEventListener("click", async () => {
    const letter = document.getElementById("prefix").value.trim();
    if (!letter) return showMessage("Enter a starting letter.", "warning");
    try { renderEmployees(await request(`${API}/reports/prefix?${new URLSearchParams({ letter })}`)); }
    catch (error) { showMessage(error.message, "danger"); }
});
document.getElementById("experienceSearch").addEventListener("click", async () => {
    const years = document.getElementById("years").value;
    try { renderEmployees(await request(`${API}/reports/experience?${new URLSearchParams({ years })}`)); }
    catch (error) { showMessage(error.message, "danger"); }
});
document.getElementById("salarySearch").addEventListener("click", async () => {
    const minSalary = document.getElementById("minSalary").value;
    try { renderEmployees(await request(`${API}/reports/salary?${new URLSearchParams({ minSalary })}`)); }
    catch (error) { showMessage(error.message, "danger"); }
});
loadEmployees();
