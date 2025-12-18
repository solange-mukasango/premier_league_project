package ui;

import model.Fan;
import service.FanService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class MainUI extends JFrame {

    private JTextField txtFan, txtTeam, txtP1, txtP2, txtP3;
    private JTable table;
    private FanService service = new FanService();

    public MainUI() {
        setTitle("Premier League Goals Prediction");
        setSize(650, 500);
        setLayout(null);

        // Labels and TextFields
        addLabelAndField("Fan Name:", 20, out -> txtFan = out);
        addLabelAndField("Team Name:", 55, out -> txtTeam = out);
        addLabelAndField("Player One Goals:", 90, out -> txtP1 = out);
        addLabelAndField("Player Two Goals:", 125, out -> txtP2 = out);
        addLabelAndField("Player Three Goals:", 160, out -> txtP3 = out);

        // Buttons
        JButton btnAdd = new JButton("Add");
        btnAdd.setBackground(Color.GREEN);
        btnAdd.setBounds(30, 200, 90, 30);
        add(btnAdd);

        JButton btnAvg = new JButton("Show Avg");
        btnAvg.setBackground(Color.CYAN);
        btnAvg.setBounds(140, 200, 100, 30);
        add(btnAvg);

        JButton btnHighest = new JButton("Top Fan");
        btnHighest.setBackground(Color.ORANGE);
        btnHighest.setBounds(260, 200, 100, 30);
        add(btnHighest);

        JButton btnClear = new JButton("Clear");
        btnClear.setBackground(Color.YELLOW);
        btnClear.setBounds(380, 200, 90, 30);
        add(btnClear);

        JButton btnExit = new JButton("Exit");
        btnExit.setBackground(Color.RED);
        btnExit.setBounds(500, 200, 90, 30);
        add(btnExit);

        // Table
        table = new JTable();
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(30, 250, 580, 180);
        sp.setBorder(BorderFactory.createTitledBorder("Fans' Goals Predictions"));
        add(sp);

        // Button actions
        btnAdd.addActionListener(e -> addFan());
        btnAvg.addActionListener(e -> showAverage());
        btnHighest.addActionListener(e -> showTopFan());
        btnClear.addActionListener(e -> clearFields());
        btnExit.addActionListener(e -> System.exit(0));

        loadTable();

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    // Helper to add label and text field
    private void addLabelAndField(String text, int y, java.util.function.Consumer<JTextField> setter) {
        JLabel label = new JLabel(text);
        label.setBounds(30, y, 150, 25);
        add(label);

        JTextField field = new JTextField();
        field.setBounds(150, y, 200, 25);
        add(field);

        setter.accept(field);
    }

    private void addFan() {
        try {
            String fanName = txtFan.getText().trim();
            String teamName = txtTeam.getText().trim();

            if (fanName.isEmpty() || teamName.isEmpty())
                throw new Exception("Fan name and Team name cannot be empty.");

            int p1 = Integer.parseInt(txtP1.getText());
            int p2 = Integer.parseInt(txtP2.getText());
            int p3 = Integer.parseInt(txtP3.getText());

            if (p1 < 0 || p2 < 0 || p3 < 0)
                throw new Exception("Goals should be positive numbers.");

            Fan fan = new Fan(fanName, teamName, p1, p2, p3);
            service.saveFan(fan); // <-- Stored in MariaDB
            loadTable();
            clearFields();
            JOptionPane.showMessageDialog(this, "Fan data saved successfully!");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers for goals.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void loadTable() {
        String[] cols = {"Fan Name", "Team", "Average Goals"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);

        ArrayList<Fan> list = service.getAllFans();
        for (Fan f : list) {
            model.addRow(new Object[]{
                    f.getFanName(),
                    f.getTeamName(),
                    String.format("%.2f", f.getAverageGoals())
            });
        }

        table.setModel(model);
    }

    private void showAverage() {
        ArrayList<Fan> list = service.getAllFans();
        if (list.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No fans added yet.");
            return;
        }
        double total = 0;
        for (Fan f : list) total += f.getAverageGoals();
        double avg = total / list.size();
        JOptionPane.showMessageDialog(this, "Average goals of all fans: " + String.format("%.2f", avg));
    }

    private void showTopFan() {
        ArrayList<Fan> list = service.getAllFans();
        if (list.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No fans added yet.");
            return;
        }
        Fan top = list.get(0);
        for (Fan f : list) {
            if (f.getAverageGoals() > top.getAverageGoals())
                top = f;
        }
        JOptionPane.showMessageDialog(this, "Fan with highest average goals:\n" +
                top.getFanName() + " (" + String.format("%.2f", top.getAverageGoals()) + ")");
    }

    private void clearFields() {
        txtFan.setText("");
        txtTeam.setText("");
        txtP1.setText("");
        txtP2.setText("");
        txtP3.setText("");
    }

    public static void main(String[] args) {
        new MainUI();
    }
}
