import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class hello extends JFrame {
    private JPanel panelMain;
    private JTextField txtName;
    private JButton btnClick;

    public hello() {
        // Manually initialize components
        panelMain = new JPanel();  // Initialize the panel
        txtName = new JTextField(20);  // Text field with 20 columns
        btnClick = new JButton("Click Me");  // Initialize button

        // Add components to the panel
        panelMain.add(txtName);
        panelMain.add(btnClick);

        // Add action listener to the button
        btnClick.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(btnClick, txtName.getText() + " , Hello");
            }
        });

        // Set up the content pane and window properties
        this.setContentPane(panelMain);
    }

    public static void main(String[] args) {
        HelloDemo h = new HelloDemo();
        h.setTitle("Hello");
        h.setBounds(600, 200, 250, 150);  // Adjusted height to fit the content
        h.setVisible(true);
        h.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
