package com.finance.controller;

import com.finance.dao.TransactionDAO;
import com.finance.model.Transaction;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;

@WebServlet("/add-transaction")
public class AddTransactionServlet extends HttpServlet {
    private final TransactionDAO dao = new TransactionDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int userId = Integer.parseInt(request.getParameter("userId"));
            String type = request.getParameter("type");
            String category = request.getParameter("category");
            BigDecimal amount = new BigDecimal(request.getParameter("amount"));
            LocalDate date = LocalDate.parse(request.getParameter("date"));
            String description = request.getParameter("description");

            if (!type.equals("INCOME") && !type.equals("EXPENSE")) {
                throw new IllegalArgumentException("Invalid transaction type");
            }
            if (amount.signum() <= 0) {
                throw new IllegalArgumentException("Amount must be positive");
            }

            Transaction transaction = new Transaction(
                userId, type, category, amount, date, description);
            dao.addTransaction(transaction);
            response.sendRedirect("index.jsp?status=success");
        } catch (Exception ex) {
            request.setAttribute("error", "Unable to save transaction. Check the entered values.");
            request.getRequestDispatcher("index.jsp").forward(request, response);
        }
    }
}
