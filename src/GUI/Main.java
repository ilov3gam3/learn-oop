package GUI;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class Main {
    static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Ứng dụng Swing đầu tiên");
            //new GridLayout(3, 2, 8, 8)
            JPanel panel = new JPanel();
            JButton button = new JButton("Bấm vào đây");
            JLabel nameLabel = new JLabel("Tên:");
            JTextField nameField = new JTextField(25);
            JComboBox<Integer> jComboBox = new JComboBox<>(new Integer[]{1, 2});
            String[] columns = {"Mã", "Tên sách", "Giá"};

            DefaultTableModel model = new DefaultTableModel(columns, 0);
            model.addRow(new Object[]{"S01", "Lập trình Java", 120000});
            model.addRow(new Object[]{"S02", "Cấu trúc dữ liệu", 150000});
            model.addRow(new Object[]{"S01", "Lập trình Java", 120000});
            model.addRow(new Object[]{"S02", "Cấu trúc dữ liệu", 150000});
            model.addRow(new Object[]{"S01", "Lập trình Java", 120000});
            model.addRow(new Object[]{"S02", "Cấu trúc dữ liệu", 150000});
            model.addRow(new Object[]{"S01", "Lập trình Java", 120000});
            model.addRow(new Object[]{"S02", "Cấu trúc dữ liệu", 150000});
            model.addRow(new Object[]{"S01", "Lập trình Java", 120000});
            model.addRow(new Object[]{"S02", "Cấu trúc dữ liệu", 150000});
            model.addRow(new Object[]{"S01", "Lập trình Java", 120000});
            model.addRow(new Object[]{"S02", "Cấu trúc dữ liệu", 150000});
            model.addRow(new Object[]{"S01", "Lập trình Java", 120000});
            model.addRow(new Object[]{"S02", "Cấu trúc dữ liệu", 150000});
            model.addRow(new Object[]{"S01", "Lập trình Java", 120000});
            model.addRow(new Object[]{"S02", "Cấu trúc dữ liệu", 150000});
            model.addRow(new Object[]{"S01", "Lập trình Java", 120000});
            model.addRow(new Object[]{"S02", "Cấu trúc dữ liệu", 150000});
            model.addRow(new Object[]{"S01", "Lập trình Java", 120000});
            model.addRow(new Object[]{"S02", "Cấu trúc dữ liệu", 150000});
            model.addRow(new Object[]{"S01", "Lập trình Java", 120000});
            model.addRow(new Object[]{"S02", "Cấu trúc dữ liệu", 150000});
            model.addRow(new Object[]{"S01", "Lập trình Java", 120000});
            model.addRow(new Object[]{"S02", "Cấu trúc dữ liệu", 150000});
            model.addRow(new Object[]{"S01", "Lập trình Java", 120000});
            model.addRow(new Object[]{"S02", "Cấu trúc dữ liệu", 150000});
            model.addRow(new Object[]{"S01", "Lập trình Java", 120000});
            model.addRow(new Object[]{"S02", "Cấu trúc dữ liệu", 150000});
            model.addRow(new Object[]{"S01", "Lập trình Java", 120000});
            model.addRow(new Object[]{"S02", "Cấu trúc dữ liệu", 150000});
            model.addRow(new Object[]{"S01", "Lập trình Java", 120000});
            model.addRow(new Object[]{"S02", "Cấu trúc dữ liệu", 150000});
            model.addRow(new Object[]{"S01", "Lập trình Java", 120000});
            model.addRow(new Object[]{"S02", "Cấu trúc dữ liệu", 150000});
            model.addRow(new Object[]{"S01", "Lập trình Java", 120000});
            model.addRow(new Object[]{"S02", "Cấu trúc dữ liệu", 150000});
            model.addRow(new Object[]{"S01", "Lập trình Java", 120000});
            model.addRow(new Object[]{"S02", "Cấu trúc dữ liệu", 150000});
            model.addRow(new Object[]{"S01", "Lập trình Java", 120000});
            model.addRow(new Object[]{"S02", "Cấu trúc dữ liệu", 150000});
            model.addRow(new Object[]{"S01", "Lập trình Java", 120000});
            model.addRow(new Object[]{"S02", "Cấu trúc dữ liệu", 150000});
            model.addRow(new Object[]{"S01", "Lập trình Java", 120000});
            model.addRow(new Object[]{"S02", "Cấu trúc dữ liệu", 150000});
            model.addRow(new Object[]{"S01", "Lập trình Java", 120000});
            model.addRow(new Object[]{"S02", "Cấu trúc dữ liệu", 150000});
            model.addRow(new Object[]{"S01", "Lập trình Java", 120000});
            model.addRow(new Object[]{"S02", "Cấu trúc dữ liệu", 150000});

            JTable table = new JTable(model);



            ButtonActionListener buttonActionListener = new ButtonActionListener(nameField);
            button.addActionListener(buttonActionListener);

            panel.add(nameLabel);
            panel.add(nameField);
            panel.add(button);
            panel.add(jComboBox);
            JScrollPane scrollPane = new JScrollPane(table);
            panel.add(scrollPane);

            frame.add(panel);

            frame.setSize(500, 300);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);


        });
    }
}
