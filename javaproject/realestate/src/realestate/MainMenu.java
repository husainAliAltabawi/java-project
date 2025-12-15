package realestate;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalTime;

public class MainMenu extends JFrame {

    JLabel timeLabel;

    public MainMenu() {
        setTitle("نظام إدارة مكاتب العقارات");
        setSize(750, 550);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        Color bgColor = new Color(245, 245, 245);
        Color titleColor = new Color(0, 51, 102);
        Color btnColor = new Color(200, 0, 0);

        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(bgColor);
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        // العنوان الرئيسي
        JLabel title = new JLabel("🏠 نظام إدارة مكاتب العقارات", JLabel.CENTER);
        title.setFont(new Font("Tahoma", Font.BOLD, 26));
        title.setForeground(titleColor);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 30)));
        mainPanel.add(title);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 30)));

        // لوحة الأزرار
        JPanel buttonPanel = new JPanel(new GridLayout(5, 1, 20, 15));
        buttonPanel.setBackground(bgColor);
        buttonPanel.setMaximumSize(new Dimension(400, 300));

        JButton customersBtn = createButton("👥 إدارة الزبائن");
        JButton ownersBtn = createButton("🧍‍♂️ إدارة الملاك");
        JButton propertiesBtn = createButton("🏢 إدارة العقارات");
        JButton contractsBtn = createButton("📜 إدارة العقود");
        JButton reportsBtn = createButton("📂 التقارير / التصدير");

        buttonPanel.add(customersBtn);
        buttonPanel.add(ownersBtn);
        buttonPanel.add(propertiesBtn);
        buttonPanel.add(contractsBtn);
        buttonPanel.add(reportsBtn);

        mainPanel.add(buttonPanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 30)));

        // الساعة (Thread)
        timeLabel = new JLabel("الوقت: --:--:--", JLabel.CENTER);
        timeLabel.setFont(new Font("Tahoma", Font.BOLD, 16));
        timeLabel.setForeground(Color.DARK_GRAY);
        mainPanel.add(timeLabel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        add(mainPanel);
        setVisible(true);

        // تشغيل خيط الساعة
        startClockThread();

        // الأحداث
        customersBtn.addActionListener(e -> openWindow(new CustomerManagement()));
        ownersBtn.addActionListener(e -> openWindow(new OwnerManagement()));
        propertiesBtn.addActionListener(e -> openWindow(new PropertyManagement() ));
        contractsBtn.addActionListener(e -> openWindow(new ContractManagement()));
        reportsBtn.addActionListener(e ->openWindow(new Reports()) );
    }

    private JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Tahoma", Font.BOLD, 18));
        btn.setBackground(new Color(200, 0, 0));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(300, 50));
        return btn;
    }

    private void startClockThread() {
        new Thread(() -> {
            while (true) {
                timeLabel.setText("الوقت: " + LocalTime.now().withNano(0).toString());
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    break;
                }
            }
        }).start();
    }

    private void openWindow(JFrame frame) {
        frame.setVisible(true);
    }

   

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainMenu());
    }
}