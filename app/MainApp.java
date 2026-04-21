package app;

import ui.PaintPanel;
import utils.FileManager;
import javax.swing.*;
import java.awt.*;
import java.io.File;

public class MainApp extends JFrame {
    private PaintPanel canvas;

    public MainApp() {
        // إعدادات النافذة الأساسية
        setTitle("Simple Paint Brush");
        setSize(1100, 800);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        canvas = new PaintPanel();

        //Toolbar
        JPanel toolbar = new JPanel();
        toolbar.setLayout(new FlowLayout(FlowLayout.LEFT));
        toolbar.setBackground(new Color(230, 230, 230)); // لون رمادي فاتح للشريط

        //Shapes
        JButton btnLine = new JButton("Line");
        JButton btnRect = new JButton("Rectangle");
        JButton btnOval = new JButton("Oval");
        JButton btnFree = new JButton("Free Hand");
        JButton btnEraser = new JButton("Eraser");

        btnLine.addActionListener(e -> canvas.currentTool = "LINE");
        btnRect.addActionListener(e -> canvas.currentTool = "RECT");
        btnOval.addActionListener(e -> canvas.currentTool = "OVAL");
        btnFree.addActionListener(e -> canvas.currentTool = "FREE");
        btnEraser.addActionListener(e -> canvas.currentTool = "ERASER");

        //Colors
        JButton btnRed = new JButton("Red");
        btnRed.setForeground(Color.RED);
        JButton btnGreen = new JButton("Green");
        btnGreen.setForeground(new Color(0, 150, 0));
        JButton btnBlue = new JButton("Blue");
        btnBlue.setForeground(Color.BLUE);
        JButton btnBlack = new JButton("Black");

        btnRed.addActionListener(e -> canvas.currentColor = Color.RED);
        btnGreen.addActionListener(e -> canvas.currentColor = new Color(0, 150, 0));
        btnBlue.addActionListener(e -> canvas.currentColor = Color.BLUE);
        btnBlack.addActionListener(e -> canvas.currentColor = Color.BLACK);

       //Checkboxes
        JCheckBox checkFilled = new JCheckBox("Filled");
        JCheckBox checkDotted = new JCheckBox("Dotted");

        checkFilled.addActionListener(e -> canvas.fillOption = checkFilled.isSelected());
        checkDotted.addActionListener(e -> canvas.dottedOption = checkDotted.isSelected());

        //Undo, Clear, Save
        JButton btnUndo = new JButton("Undo");
        btnUndo.addActionListener(e -> canvas.undo());

        JButton btnClear = new JButton("Clear All");
        btnClear.addActionListener(e -> canvas.clearAll());

        JButton btnSave = new JButton("Save Image");
        btnSave.addActionListener(e -> saveAction());

        toolbar.add(new JLabel("Tools: "));
        toolbar.add(btnLine); toolbar.add(btnRect); toolbar.add(btnOval); toolbar.add(btnFree);
        toolbar.add(btnEraser);

        toolbar.add(new JSeparator(SwingConstants.VERTICAL));

        toolbar.add(new JLabel("Colors: "));
        toolbar.add(btnRed); toolbar.add(btnGreen); toolbar.add(btnBlue); toolbar.add(btnBlack);

        toolbar.add(new JSeparator(SwingConstants.VERTICAL));

        toolbar.add(checkFilled); toolbar.add(checkDotted);

        toolbar.add(new JSeparator(SwingConstants.VERTICAL));

        toolbar.add(btnUndo); toolbar.add(btnClear); toolbar.add(btnSave);

        // إضافة الشريط واللوحة للفريم
        add(toolbar, BorderLayout.NORTH);
        add(canvas, BorderLayout.CENTER);
    }

    // وظيفة حفظ الصورة باستخدام FileChooser
    private void saveAction() {
        JFileChooser chooser = new JFileChooser();
        int result = chooser.showSaveDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            try {
                File file = chooser.getSelectedFile();
                // إضافة امتداد .png تلقائياً
                if (!file.getName().toLowerCase().endsWith(".png")) {
                    file = new File(file.getAbsolutePath() + ".png");
                }
                FileManager.save(canvas.getImage(), file);
                JOptionPane.showMessageDialog(this, "Saved successfully!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        // تشغيل البرنامج
        SwingUtilities.invokeLater(() -> {
            new MainApp().setVisible(true);
        });
    }
}