
package lensvault;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;

public class EquipmentDAO {

    // Retrieve all equipment from Oracle
    public DefaultTableModel getAllEquipment() {

        String[] columns = {
            "ID",
            "Equipment Name",
            "Category",
            "Price Per Day",
            "Status"
        };

        DefaultTableModel model =
                new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        String sql = "SELECT * FROM EQUIPMENT ORDER BY EQUIPMENT_ID";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                Object[] row = {
                    rs.getInt("EQUIPMENT_ID"),
                    rs.getString("EQUIPMENT_NAME"),
                    rs.getString("CATEGORY"),
                    rs.getDouble("PRICE_PER_DAY"),
                    rs.getString("EQUIPMENT_STATUS")
                };

                model.addRow(row);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return model;
    }
    

public boolean addEquipment(String name, String category,
                            double price, String status) {

    String sql = "INSERT INTO EQUIPMENT " +
                 "(EQUIPMENT_ID, EQUIPMENT_NAME, CATEGORY, " +
                 "PRICE_PER_DAY, EQUIPMENT_STATUS) " +
                 "VALUES (EQUIPMENT_SEQ.NEXTVAL, ?, ?, ?, ?)";

    try (
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)
    ) {
        ps.setString(1, name);
        ps.setString(2, category);
        ps.setDouble(3, price);
        ps.setString(4, status);

        int result = ps.executeUpdate();

        return result > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}


public boolean updateEquipment(int id, String name,
                               String category, double price,
                               String status) {

    String sql = "UPDATE EQUIPMENT SET " +
                 "EQUIPMENT_NAME = ?, " +
                 "CATEGORY = ?, " +
                 "PRICE_PER_DAY = ?, " +
                 "EQUIPMENT_STATUS = ? " +
                 "WHERE EQUIPMENT_ID = ?";

    try (
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)
    ) {

        ps.setString(1, name);
        ps.setString(2, category);
        ps.setDouble(3, price);
        ps.setString(4, status);
        ps.setInt(5, id);

        int result = ps.executeUpdate();

        return result > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}


public boolean deleteEquipment(int id) {

    String sql = "DELETE FROM EQUIPMENT WHERE EQUIPMENT_ID = ?";

    try (
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)
    ) {

        ps.setInt(1, id);

        int result = ps.executeUpdate();

        return result > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}


public DefaultTableModel searchEquipment(String keyword) {

    String[] columns = {
        "ID", "Equipment Name", "Category",
        "Price Per Day", "Status"
    };

    DefaultTableModel model = new DefaultTableModel(columns, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    String sql = "SELECT * FROM EQUIPMENT " +
                 "WHERE LOWER(EQUIPMENT_NAME) LIKE LOWER(?) " +
                 "OR LOWER(CATEGORY) LIKE LOWER(?) " +
                 "ORDER BY EQUIPMENT_ID";

    try (
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)
    ) {

        ps.setString(1, "%" + keyword + "%");
        ps.setString(2, "%" + keyword + "%");

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            Object[] row = {
                rs.getInt("EQUIPMENT_ID"),
                rs.getString("EQUIPMENT_NAME"),
                rs.getString("CATEGORY"),
                rs.getDouble("PRICE_PER_DAY"),
                rs.getString("EQUIPMENT_STATUS")
            };

            model.addRow(row);
        }

        rs.close();

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return model;
}

public int getTotalEquipment() {
    String sql = "SELECT COUNT(*) FROM EQUIPMENT";

    try (java.sql.Connection con = DBConnection.getConnection();
         java.sql.PreparedStatement ps = con.prepareStatement(sql);
         java.sql.ResultSet rs = ps.executeQuery()) {

        if (rs.next()) {
            return rs.getInt(1);
        }

    } catch (java.sql.SQLException e) {
        e.printStackTrace();
    }

    return 0;
}

public int getAvailableEquipment() {
    String sql = "SELECT COUNT(*) FROM EQUIPMENT WHERE EQUIPMENT_STATUS = 'AVAILABLE'";

    try (java.sql.Connection con = DBConnection.getConnection();
         java.sql.PreparedStatement ps = con.prepareStatement(sql);
         java.sql.ResultSet rs = ps.executeQuery()) {

        if (rs.next()) {
            return rs.getInt(1);
        }

    } catch (java.sql.SQLException e) {
        e.printStackTrace();
    }

    return 0;
}
}
