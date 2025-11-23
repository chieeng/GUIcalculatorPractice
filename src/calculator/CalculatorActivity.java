package calculator;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;

public class CalculatorActivity extends JFrame {
    private JLabel lblAnswer;
    private JButton btnClear;
    private JButton btnDivide;
    private JButton btnMultiply;
    private JButton btnSubtract;
    private JButton btn7;
    private JButton btn8;
    private JButton btn9;
    private JButton btn4;
    private JButton btn5;
    private JButton btn6;
    private JButton btn1;
    private JButton btn2;
    private JButton btn3;
    private JButton btnEqual;
    private JButton btn0;
    private JButton btnDot;
    private JButton btnAdd;
    private JPanel jpMain;
    private JLabel lblStore;
    String text = "";
    String[] StringArr = new String[10];
    ArrayList<String> arr = new ArrayList<>();


    public CalculatorActivity() {


        btnClear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                text = "";
                lblAnswer.setText("0");
                lblStore.setText("");
            }
        });
        btn1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                text += "1";
                lblAnswer.setText(text);
            }
        });
        btn2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                text += "2";
                lblAnswer.setText(text);
            }
        });
        btn3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                text += "3";
                lblAnswer.setText(text);
            }
        });
        btn4.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                text += "4";
                lblAnswer.setText(text);
            }
        });
        btn5.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                text += "5";
                lblAnswer.setText(text);
            }
        });
        btn6.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                text += "6";
                lblAnswer.setText(text);
            }
        });
        btn7.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                text += "7";
                lblAnswer.setText(text);
            }
        });
        btn8.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                text += "8";
                lblAnswer.setText(text);
            }
        });
        btn9.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                text += "9";
                lblAnswer.setText(text);
            }
        });
        btn0.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                text += "0";
                lblAnswer.setText(text);
            }
        });

        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                text += " + ";
                lblAnswer.setText(text);
            }
        });

        btnSubtract.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                text += " - ";
                lblAnswer.setText(text);
            }
        });

        btnMultiply.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                text += " * ";
                lblAnswer.setText(text);
            }
        });

        btnDivide.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                text += " / ";
                lblAnswer.setText(text);
            }
        });

        btnEqual.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                StringArr = text.split(" ");
                double total = Double.valueOf(StringArr[0]);
                for(int i = 1; i < StringArr.length; i+=2) {
                    String operator = StringArr[i];
                    double nextValue = Double.valueOf(StringArr[i+1]);
                    if(operator.equals("+")) {
                        total += nextValue;
                    } else if (StringArr[i].equals("-")) {
                        total -= nextValue;
                    } else if (StringArr[i].equals("*")) {
                        total *= nextValue;
                    } else if (StringArr[i].equals("/")) {
                        total /= nextValue;
                    }
                }
                lblStore.setText(text);
                lblAnswer.setText(" = "+total);
                text = "";
            }
        });
    }

    public static void main(String[] args) {
        CalculatorActivity calc = new CalculatorActivity();

        calc.setContentPane(calc.jpMain);
        calc.setVisible(true);
        calc.setSize(300, 350);
        calc.setTitle("My Calculator");
        calc.setDefaultCloseOperation(EXIT_ON_CLOSE);
        calc.setLocationRelativeTo(null);

    }
}
