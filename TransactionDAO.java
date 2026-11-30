package com.finance.dao;

import com.finance.model.Transaction;
import com.finance.util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class TransactionDAO {
    // Saves one income or expense record using a parameterized query.
    public boolean addTransaction(Transaction transaction) throws SQLException {
        String sql = "INSERT INTO transactions "
            + "(user_id, transaction_type, category, amount, transaction_date, description) "
            + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, transaction.getUserId());
            ps.setString(2, transaction.getType());
            ps.setString(3, transaction.getCategory());
            ps.setBigDecimal(4, transaction.getAmount());
            ps.setDate(5, java.sql.Date.valueOf(transaction.getDate()));
            ps.setString(6, transaction.getDescription());
            return ps.executeUpdate() == 1;
        }
    }
}
