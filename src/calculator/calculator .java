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