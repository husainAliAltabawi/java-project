package realestate;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class PropertyManagement extends JFrame {
    JTextField ownerField, typeField, addressField, priceField, statusField, searchField;
    JButton addBtn, updateBtn, searchBtn;
    Color mainColor = new Color(220, 20, 60);

    public PropertyManagement() {
        setTitle("إدارة العقارات");
        setSize(700, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        Color bgColor = new Color(245, 245, 245);

        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(bgColor);
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        JLabel title = new JLabel(" واجهة إدارة العقارات", JLabel.CENTER);
        title.setFont(new Font("Tahoma", Font.BOLD, 22));
        title.setForeground(mainColor);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        mainPanel.add(title);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        searchPanel.setBackground(bgColor);
        searchPanel.add(new JLabel("بحث بالعنوان:"));
        searchField = new JTextField(20);
        searchBtn = createButton("بحث", new Color(220, 20, 60));
        searchPanel.add(searchField);
        searchPanel.add(searchBtn);
        mainPanel.add(searchPanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 10)));

        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 15));
        formPanel.setBackground(bgColor);
        formPanel.add(new JLabel(":اسم المالك")); ownerField = new JTextField(); formPanel.add(ownerField);
        formPanel.add(new JLabel(":نوع العقار")); typeField = new JTextField(); formPanel.add(typeField);
        formPanel.add(new JLabel(":العنوان")); addressField = new JTextField(); formPanel.add(addressField);
        formPanel.add(new JLabel(":السعر")); priceField = new JTextField(); formPanel.add(priceField);
        formPanel.add(new JLabel(":الحالة (متاح / مؤجر)")); statusField = new JTextField(); formPanel.add(statusField);
        mainPanel.add(formPanel);

        mainPanel.add(Box.createRigidArea(new Dimension(0, 25)));

        JPanel btnPanel = new JPanel(new GridLayout(2, 1, 10, 10));
        btnPanel.setBackground(bgColor);
        addBtn = createButton(" إضافة عقار", new Color(220, 20, 60));
        updateBtn = createButton(" تعديل العقار", new Color(220, 20, 60));
        btnPanel.add(addBtn); btnPanel.add(updateBtn);
        mainPanel.add(btnPanel);

        add(mainPanel);

        addBtn.addActionListener(e -> addProperty());
        updateBtn.addActionListener(e -> updateProperty());
        searchBtn.addActionListener(e -> searchProperty());

        setVisible(true);
    }

    private JButton createButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Tahoma", Font.BOLD, 16));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private void addProperty() {
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "INSERT INTO properties (owner_name, type, address, price, status) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, ownerField.getText());
            ps.setString(2, typeField.getText());
            ps.setString(3, addressField.getText());
            ps.setString(4, priceField.getText());
            ps.setString(5, statusField.getText());
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, " تم إضافة العقار بنجاح!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, " خطأ في الإضافة: " + e.getMessage());
        }
    }

    private void updateProperty() {
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "UPDATE properties SET owner_name=?, type=?, price=?, status=? WHERE address=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, ownerField.getText());
            ps.setString(2, typeField.getText());
            ps.setString(3, priceField.getText());
            ps.setString(4, statusField.getText());
            ps.setString(5, addressField.getText());
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, " تم تعديل بيانات العقار!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "خطأ في التعديل: " + e.getMessage());
        }
    }

    private void searchProperty() {
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "SELECT * FROM properties WHERE address=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, searchField.getText());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                ownerField.setText(rs.getString("owner_name"));
                typeField.setText(rs.getString("type"));
                addressField.setText(rs.getString("address"));
                priceField.setText(rs.getString("price"));
                statusField.setText(rs.getString("status"));
            } else {
                JOptionPane.showMessageDialog(this, " العقار غير موجود!");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, " خطأ في البحث: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new PropertyManagement();
    }
}