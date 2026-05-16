import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
 
public class Calculator extends JFrame implements ActionListener {
 
    private JTextField display;
    private String currentInput = "";
    private double firstNumber = 0;
    private String operator = "";
    private boolean newInput = true;
 
    public Calculator() {
        setTitle("Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 400);
        setLayout(new BorderLayout());
 
        display = new JTextField();
        display.setEditable(false);
        display.setFont(new Font("Monospaced", Font.BOLD, 28));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setText("0");
        add(display, BorderLayout.NORTH);
 
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(4, 4, 5, 5));
 
        String[] labels = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", "C", "=", "+"
        };

        for (String label : labels) {
            JButton button = new JButton(label);
            button.setFont(new Font("Monospaced", Font.BOLD, 20));
            button.addActionListener(this);
            buttonPanel.add(button);
        }
 
        add(buttonPanel, BorderLayout.CENTER);
        setVisible(true);
    }
 
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();
 
        if (cmd.matches("[0-9]")) {
            if (newInput) {
                currentInput = cmd;
                newInput = false;
            } else {
                currentInput += cmd;
            }
            display.setText(currentInput);
        } else if (cmd.equals("C")) {
            currentInput = "";
            firstNumber = 0;
            operator = "";
            newInput = true;
            display.setText("0");
        } else if (cmd.equals("=")) {
            if (!operator.isEmpty() && !currentInput.isEmpty()) {
                double secondNumber = Double.parseDouble(currentInput);
                double result = 0;
                switch (operator) {
                    case "+": result = firstNumber + secondNumber; break;
                    case "-": result = firstNumber - secondNumber; break;
                    case "*": result = firstNumber * secondNumber; break;
                    case "/":
                        if (secondNumber != 0) result = firstNumber / secondNumber;
                        else { display.setText("Error"); return; }
                        break;
                }
                if (result == (long) result) {
                    display.setText(String.valueOf((long) result));
                } else {
                    display.setText(String.valueOf(result));
                }
                currentInput = String.valueOf(result);
                operator = "";
                newInput = true;
            }
        } else {
            if (!currentInput.isEmpty()) {
                firstNumber = Double.parseDouble(currentInput);
            }
            operator = cmd;
            newInput = true;
        }
    }
 
    public static void main(String[] args) {
        new Calculator();
    }
}
 