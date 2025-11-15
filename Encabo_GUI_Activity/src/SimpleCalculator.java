import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SimpleCalculator {
    private JButton computeResultButton;
    private JComboBox<String> operatorComboBx;
    private JTextField a1stNumberTextField;
    private JTextField a2ndNumberTextField;
    private JLabel firstNumLabel;
    private JLabel secNumLabel;
    private JLabel ResultLabel;
    private JPanel ResultOutput;
    private JPanel Calculator;
    private JLabel Output;

    public SimpleCalculator() {

        computeResultButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int num1 = Integer.parseInt(a1stNumberTextField.getText());
                    int num2 = Integer.parseInt(a2ndNumberTextField.getText());
                    String operator = (String) operatorComboBx.getSelectedItem();
                    int result = 0;

                    switch (operator) {
                        case "+": result = num1 + num2; break;
                        case "-": result = num1 - num2; break;
                        case "*": result = num1 * num2; break;
                        case "/": {
                            if (num2 == 0) {
                                JOptionPane.showMessageDialog(null, "Cannot divide by zero!");
                                return;
                            }
                            result = num1 / num2;
                        } break;
                    }
                    Output.setText(result +"");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Please enter valid numbers!");
                }
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("SimpleCalculator");
        SimpleCalculator calculator = new SimpleCalculator();
        frame.setContentPane(new SimpleCalculator().Calculator); // Must be the main panel
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 300);
        frame.setVisible(true);
    }

}
