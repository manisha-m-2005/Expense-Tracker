// Backend API base URL (Spring Boot runs on port 8080)
const API_URL = "http://localhost:8080/api/expenses";

// Get HTML elements
const nameInput = document.getElementById("name");
const categoryInput = document.getElementById("category");
const amountInput = document.getElementById("amount");
const dateInput = document.getElementById("date");
const addBtn = document.getElementById("addBtn");
const messageEl = document.getElementById("message");
const expenseBody = document.getElementById("expenseBody");
const totalAmountEl = document.getElementById("totalAmount");

// ---------- Helper functions ----------

// Show a message under the form (type = "error" or "success")
function showMessage(text, type) {
    messageEl.textContent = text;
    messageEl.className = "message " + type;
}

// Format number as Indian rupees: 1080 -> ₹1,080.00
function formatRupees(value) {
    return "₹" + Number(value).toLocaleString("en-IN", {
        minimumFractionDigits: 2,
        maximumFractionDigits: 2
    });
}

// Convert 2025-01-31 -> 31-01-2025
function formatDate(isoDate) {
    const parts = isoDate.split("-");
    return parts[2] + "-" + parts[1] + "-" + parts[0];
}

// Prevent HTML injection when showing user text in the table
function escapeHtml(text) {
    const div = document.createElement("div");
    div.textContent = text;
    return div.innerHTML;
}

// Set the date field to today's date
function setTodayDate() {
    const today = new Date();
    const yyyy = today.getFullYear();
    const mm = String(today.getMonth() + 1).padStart(2, "0");
    const dd = String(today.getDate()).padStart(2, "0");
    dateInput.value = yyyy + "-" + mm + "-" + dd;
}

// ---------- Load data from backend ----------

// GET /api/expenses  -> fill the table, then update the total
async function loadExpenses() {
    try {
        const response = await fetch(API_URL);
        if (!response.ok) {
            throw new Error("Server error");
        }
        const expenses = await response.json();
        renderTable(expenses);
        await loadTotal();
    } catch (error) {
        expenseBody.innerHTML =
            '<tr><td colspan="6" class="empty-row">Cannot connect to backend. ' +
            'Make sure Spring Boot is running on http://localhost:8080</td></tr>';
        showMessage("Could not load expenses from the server.", "error");
    }
}

// GET /api/expenses/total -> show the total
async function loadTotal() {
    const response = await fetch(API_URL + "/total");
    const data = await response.json();
    totalAmountEl.textContent = formatRupees(data.total);
}

// Build table rows
function renderTable(expenses) {
    if (expenses.length === 0) {
        expenseBody.innerHTML =
            '<tr><td colspan="6" class="empty-row">No expenses yet. Add your first expense above.</td></tr>';
        return;
    }

    let rows = "";
    expenses.forEach(function (expense) {
        rows +=
            "<tr>" +
            "<td>" + expense.id + "</td>" +
            "<td>" + escapeHtml(expense.name) + "</td>" +
            '<td><span class="category-tag">' + escapeHtml(expense.category) + "</span></td>" +
            "<td>" + formatRupees(expense.amount) + "</td>" +
            "<td>" + formatDate(expense.date) + "</td>" +
            '<td><button class="btn btn-delete" onclick="deleteExpense(' + expense.id + ')">Delete</button></td>' +
            "</tr>";
    });
    expenseBody.innerHTML = rows;
}

// ---------- Add expense ----------

// Returns an error message, or "" if everything is valid
function validateForm() {
    if (nameInput.value.trim() === "") {
        return "Please enter expense name.";
    }
    if (categoryInput.value === "") {
        return "Please select a category.";
    }
    if (amountInput.value === "" || Number(amountInput.value) <= 0) {
        return "Amount must be greater than 0.";
    }
    if (dateInput.value === "") {
        return "Please select a date.";
    }
    return "";
}

// POST /api/expenses
async function addExpense() {
    const error = validateForm();
    if (error !== "") {
        showMessage(error, "error");
        return;
    }

    const newExpense = {
        name: nameInput.value.trim(),
        category: categoryInput.value,
        amount: Number(amountInput.value),
        date: dateInput.value // format yyyy-MM-dd, which Spring understands
    };

    try {
        const response = await fetch(API_URL, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(newExpense)
        });

        if (!response.ok) {
            const data = await response.json();
            showMessage(data.error || "Failed to add expense.", "error");
            return;
        }

        // Clear form, reload table and total
        nameInput.value = "";
        categoryInput.value = "";
        amountInput.value = "";
        setTodayDate();
        showMessage("Expense added successfully.", "success");
        await loadExpenses();
    } catch (err) {
        showMessage("Cannot connect to backend. Is Spring Boot running?", "error");
    }
}

// ---------- Delete expense ----------

// DELETE /api/expenses/{id}
async function deleteExpense(id) {
    if (!confirm("Are you sure you want to delete this expense?")) {
        return;
    }

    try {
        const response = await fetch(API_URL + "/" + id, { method: "DELETE" });

        if (!response.ok) {
            showMessage("Could not delete expense.", "error");
            return;
        }

        showMessage("Expense deleted.", "success");
        await loadExpenses();
    } catch (err) {
        showMessage("Cannot connect to backend. Is Spring Boot running?", "error");
    }
}

// ---------- Start ----------
addBtn.addEventListener("click", addExpense);
setTodayDate();
loadExpenses(); // runs when the page loads
