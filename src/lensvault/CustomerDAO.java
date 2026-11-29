
package lensvault;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.table.DefaultTableModel;

public class CustomerDAO {

    // View All Customers
    public DefaultTableModel getAllCustomers() {

        String[] columns = {
            "Customer ID", "Customer Name", "Phone", "Email"
        };

        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        String sql = "SELECT * FROM CUSTOMER ORDER BY CUSTOMER_ID";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                Object[] row = {
                    rs.getInt("CUSTOMER_ID"),
                    rs.getString("CUSTOMER_NAME"),
                    rs.getString("PHONE"),
                    rs.getString("EMAIL")
                };

                model.addRow(row);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return model;
    }

    // Add Customer
    public boolean addCustomer(String name, String phone, String email) {

        String sql = "INSERT INTO CUSTOMER " +
                "(CUSTOMER_ID, CUSTOMER_NAME, PHONE, EMAIL) " +
                "VALUES (CUSTOMER_SEQ.NEXTVAL, ?, ?, ?)";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, name);
            ps.setString(2, phone);
            ps.setString(3, email);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Search Customers
    public DefaultTableModel searchCustomers(String keyword) {

        String[] columns = {
            "Customer ID", "Customer Name", "Phone", "Email"
        };

        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        String sql = "SELECT * FROM CUSTOMER WHERE " +
                "UPPER(CUSTOMER_NAME) LIKE UPPER(?) OR " +
                "PHONE LIKE ? OR " +
                "UPPER(EMAIL) LIKE UPPER(?) OR " +
                "TO_CHAR(CUSTOMER_ID) LIKE ? " +
                "ORDER BY CUSTOMER_ID";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            String search = "%" + keyword + "%";

            ps.setString(1, search);
            ps.setString(2, search);
            ps.setString(3, search);
            ps.setString(4, search);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Object[] row = {
                        rs.getInt("CUSTOMER_ID"),
                        rs.getString("CUSTOMER_NAME"),
                        rs.getString("PHONE"),
                        rs.getString("EMAIL")
                    };

                    model.addRow(row);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return model;
    }

    // Update Customer
    public boolean updateCustomer(
            int id, String name, String phone, String email) {

        String sql = "UPDATE CUSTOMER SET " +
                "CUSTOMER_NAME = ?, PHONE = ?, EMAIL = ? " +
                "WHERE CUSTOMER_ID = ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, name);
            ps.setString(2, phone);
            ps.setString(3, email);
            ps.setInt(4, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Delete Customer
    public boolean deleteCustomer(int id) {

        String sql = "DELETE FROM CUSTOMER WHERE CUSTOMER_ID = ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Count Total Customers
    public int getTotalCustomers() {

        String sql = "SELECT COUNT(*) FROM CUSTOMER";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }
}
