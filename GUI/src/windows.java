import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;

public class windows extends JFrame {
    private JTextField idField;
    private JTextField nameField;
    private JButton submitButton;
    private JButton clearButton;
    private JTextArea displayArea;
    private JScrollPane scrollPane;

    public windows() {
        setTitle("Windows");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        ((JComponent)getContentPane()).setBorder(new EmptyBorder(10, 10, 10, 10));
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new BoxLayout(inputPanel, BoxLayout.Y_AXIS));
        JPanel gridPanel = new JPanel(new GridLayout(3, 2, 5, 10));

        gridPanel.add(new JLabel("ID:"));
        idField = new JTextField();
        gridPanel.add(idField);

        gridPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        gridPanel.add(nameField);

        submitButton = new JButton("Submit");
        submitButton.addActionListener(this::actionPerformed);
        gridPanel.add(submitButton);
        clearButton = new JButton("Clear");
        clearButton.addActionListener(e -> {} );
        gridPanel.add(clearButton);

        inputPanel.add(gridPanel);
        add(inputPanel, BorderLayout.WEST);

        displayArea = new JTextArea(10, 30);
        displayArea.setText("Click Submit to see the details.");
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Arial", Font.PLAIN, 12));
        scrollPane = new JScrollPane(displayArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Submitted Details"));
        add(scrollPane, BorderLayout.CENTER);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);


    }



    public void actionPerformed(ActionEvent e){
        if(e.getSource() == submitButton){
            String id = idField.getText();
            String name = nameField.getText();
            String outputText = String.format("ID: %s\nName: %s\n", id, name);
            displayArea.setText(outputText);
        }
    }
}
