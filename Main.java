import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Main extends JFrame {

    JTextField num1 = new JTextField(10);

    JTextField num2 = new JTextField(10);

    JButton addButton =
            new JButton("+");

    JButton subButton =
            new JButton("-");

    JButton mulButton =
            new JButton("*");

    JButton divButton =
            new JButton("/");

    JLabel resultLabel =
            new JLabel("Result: ");

    public Main() {

        super("Calculator");

        setSize(350, 200);

        setLayout(new FlowLayout());

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        add(new JLabel("First Number"));

        add(num1);

        add(new JLabel("Second Number"));

        add(num2);

        add(addButton);

        add(subButton);

        add(mulButton);

        add(divButton);

        add(resultLabel);

        addButton.addActionListener(
                new ActionListener() {

                    public void actionPerformed(
                            ActionEvent e
                    ) {

                        calculate("+");
                    }
                }
        );

        subButton.addActionListener(
                new ActionListener() {

                    public void actionPerformed(
                            ActionEvent e
                    ) {

                        calculate("-");
                    }
                }
        );

        mulButton.addActionListener(
                new ActionListener() {

                    public void actionPerformed(
                            ActionEvent e
                    ) {

                        calculate("*");
                    }
                }
        );

        divButton.addActionListener(
                new ActionListener() {

                    public void actionPerformed(
                            ActionEvent e
                    ) {

                        calculate("/");
                    }
                }
        );

        setVisible(true);
    }

    public void calculate(String operation) {

        try {

            double a =
                    Double.parseDouble(
                            num1.getText()
                    );

            double b =
                    Double.parseDouble(
                            num2.getText()
                    );

            double result = 0;

            switch (operation) {

                case "+":
                    result = a + b;
                    break;

                case "-":
                    result = a - b;
                    break;

                case "*":
                    result = a * b;
                    break;

                case "/":
                    result = a / b;
                    break;
            }

            resultLabel.setText(
                    "Result: " + result
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "Ошибка ввода!"
            );
        }
    }

    public static void main(String[] args) {

        new Main();
    }
}