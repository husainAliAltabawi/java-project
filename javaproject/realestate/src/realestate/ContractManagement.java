package realestate;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class ContractManagement extends JFrame {
    JTextField customerField, ownerField, propertyField, durationField, rentField, dateField, searchField;
    JButton addBtn, searchBtn;
    Color mainColor = new Color(153, 0, 76);

    public ContractManagement() {
        setTitle("إدارة العقود");
        setSize(700, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        Color bgColor = new Color(245, 245, 245);
        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(bgColor);
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("واجهة إدارة العقود", JLabel.CENTER);
        title.setFont(new Font("Tahoma", Font.BOLD, 22));
        title.setForeground(mainColor);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        mainPanel.add(title);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        searchPanel.setBackground(bgColor);
        searchPanel.add(new JLabel("  :بحث باسم الزبون"));
        searchField = new JTextField(20);
        searchBtn = createButton("بحث", new Color(220, 20, 60));
        searchPanel.add(searchField);
        searchPanel.add(searchBtn);
        mainPanel.add(searchPanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 10)));

        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 15));
        formPanel.setBackground(bgColor);
        formPanel.add(new JLabel(" :اسم الزبون")); customerField = new JTextField(); formPanel.add(customerField);
        formPanel.add(new JLabel(" :اسم المالك")); ownerField = new JTextField(); formPanel.add(ownerField);
        formPanel.add(new JLabel(" :عنوان العقار")); propertyField = new JTextField(); formPanel.add(propertyField);
        formPanel.add(new JLabel(" :مدة العقد  (بالأشهر )")); durationField = new JTextField(); formPanel.add(durationField);
        formPanel.add(new JLabel(" :الإيجار الشهري")); rentField = new JTextField(); formPanel.add(rentField);
        formPanel.add(new JLabel(" :تاريخ البدء (YYYY-MM-DD)")); dateField = new JTextField(); formPanel.add(dateField);
        mainPanel.add(formPanel);

        mainPanel.add(Box.createRigidArea(new Dimension(0, 25)));
        addBtn = createButton("حفظ العقد", new Color(220, 20, 60));
        addBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(addBtn);

        add(mainPanel);

        addBtn.addActionListener(e -> addContract());
        searchBtn.addActionListener(e -> searchContract());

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

    private void addContract() {
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "INSERT INTO contracts (customer_name, owner_name, property_address, duration, monthly_rent, start_date) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, customerField.getText());
            ps.setString(2, ownerField.getText());
            ps.setString(3, propertyField.getText());
            ps.setInt(4, Integer.parseInt(durationField.getText()));
            ps.setDouble(5, Double.parseDouble(rentField.getText()));
            ps.setString(6, dateField.getText());
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "تم حفظ العقد بنجاح!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, " خطأ في الحفظ: " + e.getMessage());
        }
    }

    private void searchContract() {
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "SELECT * FROM contracts WHERE customer_name=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, searchField.getText());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                customerField.setText(rs.getString("customer_name"));
                ownerField.setText(rs.getString("owner_name"));
                propertyField.setText(rs.getString("property_address"));
                durationField.setText(rs.getString("duration"));
                rentField.setText(rs.getString("monthly_rent"));
                dateField.setText(rs.getString("start_date"));
            } else {
                JOptionPane.showMessageDialog(this, " لا يوجد عقد بهذا الاسم!");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, " خطأ في البحث: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new ContractManagement();
    }
}