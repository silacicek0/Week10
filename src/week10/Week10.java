 
package week10;
import javax.swing.*;
import java.awt.*; 

public class Week10 {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Workshop registration");
        frame.setLayout(null);

         
        JLabel lblName = new JLabel("Participant name");
        lblName.setBounds(20, 20, 200, 25);
        JTextField txtName = new JTextField();
        txtName.setBounds(20, 47, 220, 28);

        JLabel lblWorkshop = new JLabel("Workshop");
        lblWorkshop.setBounds(20, 90, 200, 25);
        String[] workshops = {"Robotics", "Design", "Coding"};
        JComboBox<String> cmbWorkshop = new JComboBox<>(workshops);
        cmbWorkshop.setSelectedIndex(-1);
        cmbWorkshop.setBounds(20, 117, 220, 28);

        
        JLabel lblSession = new JLabel("Session");
        lblSession.setBounds(270, 20, 200, 25);
        JRadioButton rbMorning = new JRadioButton("Morning");
        rbMorning.setBounds(270, 47, 90, 28);
        JRadioButton rbAfternoon = new JRadioButton("Afternoon");
        rbAfternoon.setBounds(365, 47, 100, 28);
        ButtonGroup group = new ButtonGroup();
        group.add(rbMorning);
        group.add(rbAfternoon);

        JLabel lblOptional = new JLabel("Optional materials");
        lblOptional.setBounds(270, 90, 200, 25);
        JCheckBox chkKit = new JCheckBox("Materials kit (+30 TL)");
        chkKit.setBounds(270, 117, 200, 28);

        JLabel lblFee = new JLabel("Total fee");
        lblFee.setBounds(270, 165, 70, 25);
        JLabel lblTotal = new JLabel("0 TL");
        lblTotal.setBounds(350, 165, 100, 25);

        JButton btnConfirm = new JButton("Confirm");
        btnConfirm.setBounds(270, 205, 95, 30);
        JButton btnClear = new JButton("Clear");
        btnClear.setBounds(375, 205, 95, 30);

         
        JLabel lblSummary = new JLabel("Registration summary");
        lblSummary.setBounds(500, 20, 200, 25);
        JTextArea txtSummary = new JTextArea();
        txtSummary.setEditable(false);
        txtSummary.setBounds(500, 47, 220, 110);

         
        JLabel lblWarning = new JLabel("");
        lblWarning.setForeground(Color.RED);
        lblWarning.setBounds(20, 260, 500, 25);

        frame.add(lblName);
        frame.add(txtName);
        frame.add(lblWorkshop);
        frame.add(cmbWorkshop);
        frame.add(lblSession);
        frame.add(rbMorning);
        frame.add(rbAfternoon);
        frame.add(lblOptional);
        frame.add(chkKit);
        frame.add(lblFee);
        frame.add(lblTotal);
        frame.add(btnConfirm);
        frame.add(btnClear);
        frame.add(lblSummary);
        frame.add(txtSummary);
        frame.add(lblWarning);

         
        cmbWorkshop.addActionListener(e -> {
            String w = (String) cmbWorkshop.getSelectedItem();
            int total = 0;
            if (w != null) {
                if (w.equals("Robotics")) {
                    total = 150;
                } else if (w.equals("Design")) {
                    total = 100;
                } else if (w.equals("Coding")) {
                    total = 120;
                }
                if (chkKit.isSelected()) {
                    total = total + 30;
                }
            }
            lblTotal.setText(total + " TL");
        });

         
        chkKit.addActionListener(e -> {
            String w = (String) cmbWorkshop.getSelectedItem();
            int total = 0;
            if (w != null) {
                if (w.equals("Robotics")) {
                    total = 150;
                } else if (w.equals("Design")) {
                    total = 100;
                } else if (w.equals("Coding")) {
                    total = 120;
                }
                if (chkKit.isSelected()) {
                    total = total + 30;
                }
            }
            lblTotal.setText(total + " TL");
        });

         
        btnConfirm.addActionListener(e -> {
            String name = txtName.getText().trim();
            String w = (String) cmbWorkshop.getSelectedItem();

            if (name.isEmpty()) {
                lblWarning.setText("Enter a participant name.");
            } else if (w == null) {
                lblWarning.setText("Select a workshop.");
            } else if (!rbMorning.isSelected() && !rbAfternoon.isSelected()) {
                lblWarning.setText("Select a session.");
            } else {
                String session = "Afternoon";
                if (rbMorning.isSelected()) {
                    session = "Morning";
                }
                String kit = "No";
                if (chkKit.isSelected()) {
                    kit = "Yes";
                }
                txtSummary.setText("Name: " + name + "\n"
                        + "Workshop: " + w + "\n"
                        + "Session: " + session + "\n"
                        + "Materials kit: " + kit + "\n"
                        + "Total fee: " + lblTotal.getText());
                lblWarning.setText("");
            }
        });

         
        btnClear.addActionListener(e -> {
            txtName.setText("");
            cmbWorkshop.setSelectedIndex(-1);
            group.clearSelection();
            chkKit.setSelected(false);
            lblTotal.setText("0 TL");
            lblWarning.setText("");
            txtSummary.setText("");
        });

        frame.setSize(760, 340);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}