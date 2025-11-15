import javax.swing.*;

public class NumberCounter {

    private JPanel panel1;
    private JButton decreaseButton;
    private JButton increaseButton;
    private JLabel NumCtrLabel;
    private int ctr = 0;


    public NumberCounter(){
        NumCtrLabel.setText(String.valueOf(ctr));

        increaseButton.addActionListener(e -> {
           ctr++;
           NumCtrLabel.setText(String.valueOf(ctr));
        });

        decreaseButton.addActionListener(e -> {
            ctr--;
            NumCtrLabel.setText(String.valueOf(ctr));
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Number Counter");
        frame.setContentPane(new NumberCounter().panel1);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }

}
