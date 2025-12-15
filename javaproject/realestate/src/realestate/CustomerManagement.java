/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package realestate;

/**
 *
 * @author desil_daive
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class CustomerManagement extends JFrame {
    JTextField nameField, idField, addressField, phoneField, emailField, searchField;
    JButton addBtn, updateBtn, deleteBtn, searchBtn;
    Color mainColor = new Color(220, 20, 60);

    public CustomerManagement() {
        setTitle("نظام إدارة الزبائن");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(245, 245, 245));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // ============================
        // 🔹 العنوان
        // ============================
        JLabel title = new JLabel("واجهة إدارة الزبائن", JLabel.CENTER);
        title.setFont(new Font("Tahoma", Font.BOLD, 22));
        title.setForeground(mainColor);
        gbc.gridx = 0; 
        gbc.gridy = 0; 
        gbc.gridwidth = 3;
        mainPanel.add(title, gbc);

        // ============================
        // 🔍 حقل البحث + زر البحث أعلى الحقول
        // ============================
        gbc.gridwidth = 1;
        gbc.gridy = 1;

        gbc.gridx = 0;
        mainPanel.add(new JLabel(": بحث بالاسم", JLabel.RIGHT), gbc);

        gbc.gridx = 2;
        searchField = new JTextField();
        mainPanel.add(searchField, gbc);

        gbc.gridx = 3;
        searchBtn = createButton("بحث", new Color(134, 139, 139));
        mainPanel.add(searchBtn, gbc);

        // ============================
        // باقي الحقول أسفل البحث
        // ============================
        
        addField(mainPanel, gbc, 2, ": اسم الزبون", nameField = new JTextField());
        addField(mainPanel, gbc, 3, ": رقم الهوية / الجواز", idField = new JTextField());
        addField(mainPanel, gbc, 4, ": العنوان", addressField = new JTextField());
        addField(mainPanel, gbc, 5, ": رقم الهاتف", phoneField = new JTextField());
        addField(mainPanel, gbc, 6, ": البريد الإلكتروني", emailField = new JTextField());

        // ============================
        // زر الإضافة والتعديل والحذف
        // ============================
        JPanel buttonPanel = new JPanel(new GridLayout(1, 3, 10, 10));
        buttonPanel.setBackground(mainPanel.getBackground());

        addBtn = createButton("إضافة", new Color(220, 20, 60));
        updateBtn = createButton("تعديل", new Color(220, 20, 60));
        deleteBtn = createButton("حذف", new Color(220, 20, 60));

        buttonPanel.add(addBtn);
        buttonPanel.add(updateBtn);
        buttonPanel.add(deleteBtn);

        gbc.gridx = 0; 
        gbc.gridy = 7; 
        gbc.gridwidth = 3;
        mainPanel.add(buttonPanel, gbc);

        add(mainPanel);

        // ============================
        // الأحداث
        // ============================
        addBtn.addActionListener(e -> addCustomer());
        updateBtn.addActionListener(e -> updateCustomer());
        deleteBtn.addActionListener(e -> deleteCustomer());
        searchBtn.addActionListener(e -> searchCustomer());

        setVisible(true);
    }

    private void addField(JPanel panel, GridBagConstraints gbc, int y, String labelText, JTextField field) {
        gbc.gridwidth = 1;

        gbc.gridx = 0; 
        gbc.gridy = y; 
        panel.add(new JLabel(labelText, JLabel.RIGHT), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 2;
        panel.add(field, gbc);
    }

    private JButton createButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Tahoma", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private void addCustomer() {
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "INSERT INTO customers (name, national_id, address, phone, email) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, nameField.getText());
            ps.setString(2, idField.getText());
            ps.setString(3, addressField.getText());
            ps.setString(4, phoneField.getText());
            ps.setString(5, emailField.getText());
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "✅ تمت إضافة الزبون بنجاح!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "⚠️ خطأ في الإضافة: " + e.getMessage());
        }
    }

    private void updateCustomer() {
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "UPDATE customers SET national_id=?, address=?, phone=?, email=? WHERE name=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, idField.getText());
            ps.setString(2, addressField.getText());
            ps.setString(3, phoneField.getText());
            ps.setString(4, emailField.getText());
            ps.setString(5, nameField.getText());
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "✏️ تم التعديل بنجاح!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "⚠️ خطأ في التعديل: " + e.getMessage());
        }
    }

    private void deleteCustomer() {
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "DELETE FROM customers WHERE name=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, nameField.getText());
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "🗑️ تم حذف الزبون!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "⚠️ خطأ في الحذف: " + e.getMessage());
        }
    }

    private void searchCustomer() {
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "SELECT * FROM customers WHERE name=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, searchField.getText());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                nameField.setText(rs.getString("name"));
                idField.setText(rs.getString("national_id"));
                addressField.setText(rs.getString("address"));
                phoneField.setText(rs.getString("phone"));
                emailField.setText(rs.getString("email"));
            } else {
                JOptionPane.showMessageDialog(this, "🚫 الزبون غير موجود!");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "⚠️ خطأ في البحث: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new CustomerManagement();
    }
}
