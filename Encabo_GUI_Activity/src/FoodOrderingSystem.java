import javax.swing.*;

public class FoodOrderingSystem {
    private JPanel panel1;
    private JButton orderButton;
    private JPanel BottomPanel;
    private JRadioButton r15;
    private JRadioButton r10;
    private JRadioButton r5;
    private JRadioButton rNone;
    private JLabel DiscountsLbl;
    private JCheckBox cSundae;
    private JCheckBox cTea;
    private JCheckBox cSoftDrinks;
    private JCheckBox cFries;
    private JCheckBox cBurger;
    private JCheckBox cPizza;
    private ButtonGroup Discounts;
    private ButtonGroup Foods;

    public FoodOrderingSystem() {


        Discounts = new ButtonGroup();
        Discounts.add(r5);
        Discounts.add(r10);
        Discounts.add(r15);
        Discounts.add(rNone);


        orderButton.addActionListener(e -> {

            double total = 0;

            // Prices
            if (cPizza.isSelected()) total += 100;
            if (cBurger.isSelected()) total += 80;
            if (cFries.isSelected()) total += 65;
            if (cSoftDrinks.isSelected()) total += 55;
            if (cTea.isSelected()) total += 50;
            if (cSundae.isSelected()) total += 40;


            double discount = 0;
            if (r5.isSelected()) discount = 0.05;
            else if (r10.isSelected()) discount = 0.10;
            else if (r15.isSelected()) discount = 0.15;


            double finalAmount = total - (total * discount);
            String price = String.format("%.2f", finalAmount);


            JOptionPane.showMessageDialog(
                    panel1,
                    "The total price is Php " + price,
                    "Order Summary",
                    JOptionPane.INFORMATION_MESSAGE
            );
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Food Ordering System");
        frame.setContentPane(new FoodOrderingSystem().panel1);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 400);
        frame.setVisible(true);
    }
}
