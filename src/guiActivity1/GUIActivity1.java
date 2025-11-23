package guiActivity1;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class GUIActivity1 extends JFrame{
    private JTextField txtName;
    private JLabel lblName;
    private JButton btnSubmit;
    private JPanel Jpanel;
    private JButton btnClear;
    private JLabel lblStatus;
    private JButton btnActivity2;
    private boolean isClicked = false;
    private String name;


    public GUIActivity1() {
        btnSubmit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                isClicked = false;
                lblStatus.setText("");
                name = txtName.getText();
                if (!name.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Hi! " + name, "Welcome", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(null, "You must input a name!" + name, "Required field", JOptionPane.WARNING_MESSAGE);
                }
            }
        });
        btnClear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                name = txtName.getText();
                txtName.setText("");
                isClicked = true;
                if (isClicked && !name.isEmpty()) {
                    lblStatus.setForeground(Color.green);
                    lblStatus.setText("You cleared the field!");
                } else if (isClicked && name.isEmpty()) {
                    lblStatus.setForeground(Color.red);
                    lblStatus.setText("Cannot clear! Field is empty");
                }
            }
        });

        btnActivity2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                name = txtName.getText();
                if (name.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Must fill required fields!", "Warning", JOptionPane.WARNING_MESSAGE);
                } else {
                    GUIActivity2 form2 = new GUIActivity2();
                    form2.setTitle(txtName.getText() + " Information");
                    form2.setContentPane(form2.getJpanel2());
                    form2.setSize(500, 600);
                    form2.setLocationRelativeTo(null);
                    form2.setResizable(false);
                    form2.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
                    form2.setVisible(true);
                    dispose();
                }

            }
        });

    }
    public JPanel getJpanel(){
        return Jpanel;
    }

    public static void main(String[] args) {
        GUIActivity1 form = new GUIActivity1();


        form.setTitle("My Information");
        form.setContentPane(form.Jpanel);
        form.setSize(500,200);
        form.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        form.setVisible(true);
        form.setResizable(false);
        form.setLocationRelativeTo(null);


    }



}
