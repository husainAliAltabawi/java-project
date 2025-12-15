package realestate;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.sql.*;

public class Reports extends JFrame {
    JButton exportCustomersBtn, exportOwnersBtn;
    JTextArea outputArea;

    public Reports() {
        setTitle("التقارير وتصدير البيانات");
        setSize(700, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        Color bgColor = new Color(245, 245, 245);
        Color btnColor = new Color(220, 20, 60);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(bgColor);

        JLabel title = new JLabel(" تصدير البيانات إلى ملف", JLabel.CENTER);
        title.setFont(new Font("Tahoma", Font.BOLD, 22));
        title.setForeground(btnColor);
        mainPanel.add(title, BorderLayout.NORTH);

        JPanel btnPanel = new JPanel(new FlowLayout());
        btnPanel.setBackground(bgColor);
        exportCustomersBtn = createButton(" تصدير الزبائن", btnColor);
        exportOwnersBtn = createButton(" تصدير الملاك", new Color(220, 20, 60));
        btnPanel.add(exportCustomersBtn);
        btnPanel.add(exportOwnersBtn);
        mainPanel.add(btnPanel, BorderLayout.CENTER);

        outputArea = new JTextArea(10, 50);
        outputArea.setEditable(false);
        mainPanel.add(new JScrollPane(outputArea), BorderLayout.SOUTH);

        add(mainPanel);

        exportCustomersBtn.addActionListener(e -> exportData("customers", "customers_export.txt"));
        exportOwnersBtn.addActionListener(e -> exportData("owners", "owners_export.txt"));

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

    private void exportData(String tableName, String fileName) {
        try (Connection conn = DatabaseConnection.getConnection();
             FileWriter writer = new FileWriter(fileName)) {

            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM " + tableName);
            int cols = rs.getMetaData().getColumnCount();

            while (rs.next()) {
                for (int i = 1; i <= cols; i++) {
                    writer.write(rs.getString(i) + "\t");
                }
                writer.write("\n");
            }

            writer.close();
            outputArea.append("✅ تم تصدير بيانات " + tableName + " إلى الملف: " + fileName + "\n");

        } catch (Exception e) {
            outputArea.append("⚠️ خطأ: " + e.getMessage() + "\n");
        }
    }

    public static void main(String[] args) {
        new Reports();
    }
}