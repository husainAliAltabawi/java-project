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

public class OwnerManagement extends JFrame {
    JTextField nameField, idField, phoneField, addressField, bankField, searchField;
    JButton addBtn, updateBtn, deleteBtn, searchBtn;
    Color mainColor = new Color(220, 20, 60);

    public OwnerManagement() {
        setTitle("نظام إدارة مُلاك العقارات");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(245, 245, 245));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // 🔵 عنوان الواجهة
        JLabel title = new JLabel(" واجهة إدارة الملاك", JLabel.CENTER);
        title.setFont(new Font("Tahoma", Font.BOLD, 22));
        title.setForeground(mainColor);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 3;
        mainPanel.add(title, gbc);

        // 🔍 صف البحث (حقل + زر)
        gbc.gridwidth = 2;

        gbc.gridx = 0; gbc.gridy = 1;
        mainPanel.add(new JLabel(": بحث بالاسم", JLabel.RIGHT), gbc);

        JPanel searchPanel = new JPanel(new BorderLayout(5, 5));
        searchPanel.setBackground(mainPanel.getBackground());

        searchField = new JTextField();
        searchPanel.add(searchField, BorderLayout.CENTER);

        searchBtn = createButton(" بحث", new Color(134, 139, 139));
        searchPanel.add(searchBtn, BorderLayout.EAST);

        gbc.gridx = 1; gbc.gridy = 1;
        mainPanel.add(searchPanel, gbc);

        // 🟦 الحقول الأربعة
        addField(mainPanel, gbc, 2, ": اسم المالك", nameField = new JTextField());
        addField(mainPanel, gbc, 3, ": رقم الهوية", idField = new JTextField());
        addField(mainPanel, gbc, 4, ": رقم الهاتف", phoneField = new JTextField());
        addField(mainPanel, gbc, 5, ": العنوان", addressField = new JTextField());
        addField(mainPanel, gbc, 6, ": الحساب البنكي", bankField = new JTextField());

        // 🔘 الأزرار
        JPanel buttonPanel = new JPanel(new GridLayout(1, 3, 10, 10));
        buttonPanel.setBackground(mainPanel.getBackground());

        addBtn = createButton(" إضافة", new Color(220, 20, 60));
        updateBtn = createButton(" تعديل", new Color(220, 20, 60));
        deleteBtn = createButton(" حذف", new Color(220, 20, 60));

        buttonPanel.add(addBtn);
        buttonPanel.add(updateBtn);
        buttonPanel.add(deleteBtn);

        gbc.gridx = 0; gbc.gridy = 7; gbc.gridwidth = 3;
        mainPanel.add(buttonPanel, gbc);

        add(mainPanel);

        // Events
        addBtn.addActionListener(e -> addOwner());
        updateBtn.addActionListener(e -> updateOwner());
        deleteBtn.addActionListener(e -> deleteOwner());
        searchBtn.addActionListener(e -> searchOwner());

        setVisible(true);
    }

    // 🧱 إضافة عنصر (Label + TextField)
    private void addField(JPanel panel, GridBagConstraints gbc, int y, String labelText, JTextField field) {
        gbc.gridwidth = 1;

        gbc.gridx = 0; 
        gbc.gridy = y; 
        panel.add(new JLabel(labelText, JLabel.RIGHT), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 2;
        panel.add(field, gbc);
    }

    // 🎨 تصميم الأزرار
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

    // ---------------------- دوال قاعدة البيانات ----------------------

    private void addOwner() {
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "INSERT INTO owners (name, national_id, phone, address, bank_account) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, nameField.getText());
            ps.setString(2, idField.getText());
            ps.setString(3, phoneField.getText());
            ps.setString(4, addressField.getText());
            ps.setString(5, bankField.getText());
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "✅ تمت إضافة المالك!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "⚠️ خطأ في الإضافة: " + e.getMessage());
        }
    }

    private void updateOwner() {
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "UPDATE owners SET name=?, phone=?, address=?, bank_account=? WHERE national_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, nameField.getText());
            ps.setString(2, phoneField.getText());
            ps.setString(3, addressField.getText());
            ps.setString(4, bankField.getText());
            ps.setString(5, idField.getText());
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "✏️ تم التعديل!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "⚠️ خطأ في التعديل: " + e.getMessage());
        }
    }

    private void deleteOwner() {
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "DELETE FROM owners WHERE national_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, idField.getText());
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "🗑️ تم الحذف!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "⚠️ خطأ في الحذف: " + e.getMessage());
        }
    }

    private void searchOwner() {
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "SELECT * FROM owners WHERE name=? OR national_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, searchField.getText());
            ps.setString(2, searchField.getText());
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                nameField.setText(rs.getString("name"));
                idField.setText(rs.getString("national_id"));
                phoneField.setText(rs.getString("phone"));
                addressField.setText(rs.getString("address"));
                bankField.setText(rs.getString("bank_account"));
            } else {
                JOptionPane.showMessageDialog(this, "🚫 المالك غير موجود!");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "⚠️ خطأ في البحث: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new OwnerManagement();
    }
}

