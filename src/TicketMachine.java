import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TicketMachine {
    private JButton gyudonButton;
    private JButton oroshiPonzuGyudonButton;
    private JButton kimuchiGyudonButton;
    private JButton negitamaGyudonButton;
    private JButton cheesesGyudonButton;
    private JButton wasabiYamakakeGyudonButton;
    private JButton checkOutButton;
    private JTextArea orderedItemsList;
    private JPanel root;
    private JLabel totalArea;
    private JButton cancelButton;
    private JTextArea priceArea;

    int sum = 0;

    void order(String foodname, int price){
        int confirmation = JOptionPane.showConfirmDialog(
                null,
                "Would you like to order " + foodname + "?",
                "Order Confirmation",
                JOptionPane.YES_NO_OPTION
        );

        if (confirmation == 0) {
            String currentText = orderedItemsList.getText();
            orderedItemsList.setText(currentText + foodname + "\n");
            String currentPrice = priceArea.getText();
            priceArea.setText(currentPrice + price + " yen\n");
            sum += price;
            totalArea.setText(sum + " yen");
            JOptionPane.showMessageDialog(null, "Thank you for ordering " + foodname + "! It will be served as soon as possible.");
        }
    }

    public TicketMachine() {
        gyudonButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                order("Gyudon", 430);
            }
        });


        kimuchiGyudonButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                order("Kimuchi Gyudon", 620);
            }
        });
        cheesesGyudonButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                order("Cheeses Gyudon", 610);
            }
        });
        oroshiPonzuGyudonButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                order("Oroshi Ponzu Gyudon", 580);
            }
        });
        negitamaGyudonButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                order("Negitama Gyudon", 630);
            }
        });
        wasabiYamakakeGyudonButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                order("Wasabi Yamakake Gyudon", 600);
            }
        });
        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int confirmation = JOptionPane.showConfirmDialog(
                        null,
                        "Would you like to cancel your order?",
                        "Cancel Confirmation",
                        JOptionPane.YES_NO_OPTION
                );
                if (confirmation == 0) {
                    orderedItemsList.setText(null);
                    priceArea.setText(null);
                    sum = 0;
                    totalArea.setText(0 + " yen");
                    JOptionPane.showMessageDialog(null, "Your order was cancelled.");
                }
            }
        });
        checkOutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int confirmation = JOptionPane.showConfirmDialog(
                        null,
                        "Would you like to checkout?",
                        "Checkout Confirmation",
                        JOptionPane.YES_NO_OPTION
                );
                if (confirmation == 0) {
                    orderedItemsList.setText(null);
                    priceArea.setText(null);
                    totalArea.setText(0 + " yen");
                    JOptionPane.showMessageDialog(null, "Thank you. The total price is " + sum + " yen.");
                    sum = 0;
                }
            }
        });

    }
    public static void main(String[] args) {
        JFrame frame = new JFrame("TicketMachine");
        frame.setContentPane(new TicketMachine().root);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }

}
