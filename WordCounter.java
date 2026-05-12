import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class WordCounter extends JFrame implements ActionListener {

    JTextArea textArea;
    JLabel wordLabel, charLabel;
    JButton countButton, clearButton;

    WordCounter() {
        // Frame settings
        setTitle("Word Counter");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Text Area
        textArea = new JTextArea();
        textArea.setFont(new Font("Arial", Font.PLAIN, 16));
        JScrollPane scrollPane = new JScrollPane(textArea);

        // Buttons
        countButton = new JButton("Count Words");
        clearButton = new JButton("Clear");

        countButton.addActionListener(this);
        clearButton.addActionListener(this);

        // Labels
        wordLabel = new JLabel("Words: 0");
        charLabel = new JLabel("Characters: 0");

        // Bottom Panel
        JPanel panel = new JPanel();
        panel.add(countButton);
        panel.add(clearButton);
        panel.add(wordLabel);
        panel.add(charLabel);

        // Add components
        add(scrollPane, BorderLayout.CENTER);
        add(panel, BorderLayout.SOUTH);

        setVisible(true);
    }

    // Button Actions
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == countButton) {

            String text = textArea.getText().trim();

            // Count characters
            int characters = text.length();

            // Count words
            int words = 0;

            if (!text.isEmpty()) {
                String[] wordArray = text.split("\\s+");
                words = wordArray.length;
            }

            wordLabel.setText("Words: " + words);
            charLabel.setText("Characters: " + characters);
        }

        if (e.getSource() == clearButton) {
            textArea.setText("");
            wordLabel.setText("Words: 0");
            charLabel.setText("Characters: 0");
        }
    }

    // Main Method
    public static void main(String[] args) {
        new WordCounter();
    }
}