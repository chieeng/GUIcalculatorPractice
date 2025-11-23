package guiActivity1;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GUIActivity2 extends JFrame{
    private JLabel lblLastName;
    private JLabel lblFirstName;
    private JLabel lblMiddleName;
    private JLabel lblAge;
    private JLabel lblGender;
    private JLabel lblAddress;
    private JTextField txtLastName;
    private JTextField txtFirstName;
    private JTextField txtMiddleName;
    private JComboBox cbGender;
    private JTextArea txtAddress;
    private JButton SUBMITButton;
    private JButton CLEARButton;
    private JPanel Jpanel2;
    private JButton GUIActivity1Button;
    private JLabel lblLastStatus;
    private JLabel lblFirstStatus;
    private JLabel lblMiddleStatus;
    private JTextField txtAge;
    private JLabel lblAgeStatus;
    private JLabel lblGenderStatus;
    private boolean isClicked = false;



    public GUIActivity2() {

        SUBMITButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                lblFirstStatus.setText("");
                lblMiddleStatus.setText("");
                lblLastStatus.setText("");
                lblAgeStatus.setText("");
                lblGenderStatus.setText("");

                try {
                    String lastName = txtLastName.getText();
                    String firstName = txtFirstName.getText();
                    String middleName = txtMiddleName.getText();
                    int age = Integer.parseInt(txtAge.getText());
                    String address = txtAddress.getText();
                    String gender = (String)cbGender.getSelectedItem();

                    if (age <= 0) {
                        JOptionPane.showMessageDialog(null, "Age must be greater than 0", "Input Error", JOptionPane.WARNING_MESSAGE);
                    } else {

                        if (lastName.isEmpty() || firstName.isEmpty() || middleName.isEmpty() || address.isEmpty() || gender == "Select Gender..") {
                            JOptionPane.showMessageDialog(null, "You have a missing field/s!", "Error", JOptionPane.WARNING_MESSAGE);
                        } else {
                            JOptionPane.showMessageDialog(null, "First name:        " + firstName + "\n" +
                                    "Middle name:    " + middleName + "\nLast name:        " + lastName + "\nAge:                    " + age+"\n" +
                                    "Gender:              "+gender+"\nAddress:           "+address, "Your information", JOptionPane.INFORMATION_MESSAGE);
                        }
                    }
                } catch (Exception f) {
                    JOptionPane.showMessageDialog(null, "Error on age input!", "Error", JOptionPane.WARNING_MESSAGE);
                }

            }

        });


        lblLastStatus.addComponentListener(new ComponentAdapter() {
        });
        lblLastStatus.addContainerListener(new ContainerAdapter() {
        });
        txtFirstName.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                String lastName = txtLastName.getText();
                isClicked = true;
                if (isClicked) {
                    if (lastName.isEmpty()){
                        lblLastStatus.setForeground(Color.red);
                        lblLastStatus.setText("This field is required.");
                        isClicked = false;
                    } else {
                        lblLastStatus.setText("");
                    }
                }
            }
        });
        txtMiddleName.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                String firstName = txtFirstName.getText();
                isClicked = true;
                if (isClicked) {
                    if (firstName.isEmpty()){
                        lblFirstStatus.setForeground(Color.red);
                        lblFirstStatus.setText("This field is required.");
                        isClicked = false;
                    } else {
                        lblFirstStatus.setText("");
                    }
                }
            }
        });
        txtAge.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                String middleName = txtMiddleName.getText();
                isClicked = true;
                if (isClicked) {
                    if (middleName.isEmpty()){
                        lblMiddleStatus.setForeground(Color.red);
                        lblMiddleStatus.setText("This field is required.");
                        isClicked = false;
                    } else {
                        lblMiddleStatus.setText("");
                    }
                }
            }
        });
        cbGender.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                try {
                    int age = Integer.parseInt(txtAge.getText());
                    if (age < 0) {
                        lblAgeStatus.setForeground(Color.red);
                        lblAgeStatus.setText("Age must be positive");
                    } else if (age == 0) {
                        lblAgeStatus.setForeground(Color.red);
                        lblAgeStatus.setText("Age must not be 0");
                    } else {
                        lblAgeStatus.setText("");
                    }
                } catch (Exception f) {
                        lblAgeStatus.setForeground(Color.red);
                        lblAgeStatus.setText("This field is required to be number");
                }
            }
        });
        txtAddress.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                String gender = (String)cbGender.getSelectedItem();
                if (gender == "Select Gender..") {
                    lblGenderStatus.setForeground(Color.red);
                    lblGenderStatus.setText("You must choose a gender");
                } else {
                    lblGenderStatus.setText("");
                }
            }
        });
        GUIActivity1Button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                GUIActivity1 form = new GUIActivity1();

                form.setTitle("My Information");
                form.setContentPane(form.getJpanel());
                form.setSize(500,200);
                form.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                form.setVisible(true);
                form.setResizable(false);
                form.setLocationRelativeTo(null);
                dispose();
            }
        });
        CLEARButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtLastName.setText("");
                txtFirstName.setText("");
                txtMiddleName.setText("");
                txtAge.setText("");
                cbGender.setSelectedIndex(0);
                txtAddress.setText("");
            }
        });
    }

    public JPanel getJpanel2() {
        return Jpanel2;
    }

    public static void main(String[] args) {
        GUIActivity2 form2 = new GUIActivity2();

        form2.setContentPane(form2.getJpanel2());
        form2.setSize(500, 600);
        form2.setLocationRelativeTo(null);
        form2.setResizable(false);
        form2.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        form2.setVisible(true);

    }
}
