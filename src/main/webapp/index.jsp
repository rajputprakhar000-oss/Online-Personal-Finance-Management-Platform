<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1">
<title>Personal Finance Manager</title><link rel="stylesheet" href="css/style.css">
</head>
<body>
<header><h1>Personal Finance Manager</h1><p>Track income, expenses and monthly budgets.</p></header>
<main>
<section class="card">
<h2>Add Transaction</h2>
<% if (request.getAttribute("error") != null) { %>
<p class="error"><%= request.getAttribute("error") %></p><% } %>
<% if ("success".equals(request.getParameter("status"))) { %>
<p class="success">Transaction saved successfully.</p><% } %>
<form action="add-transaction" method="post">
<label>User ID <input type="number" name="userId" min="1" required></label>
<label>Type <select name="type"><option value="INCOME">Income</option><option value="EXPENSE">Expense</option></select></label>
<label>Category <input name="category" maxlength="60" placeholder="Food, Salary, Travel" required></label>
<label>Amount (INR) <input type="number" name="amount" min="0.01" step="0.01" required></label>
<label>Date <input type="date" name="date" required></label>
<label>Description <input name="description" maxlength="255"></label>
<button type="submit">Save Transaction</button>
</form>
</section>
<section class="card note"><h2>Project Modules</h2>
<ul><li>Income and expense tracking</li><li>Monthly budget planning</li><li>Transaction history</li><li>Financial summary and reports (planned extension)</li></ul>
</section>
</main><footer>Academic project prototype · Java Servlet · JSP · JDBC · MySQL</footer>
</body></html>
