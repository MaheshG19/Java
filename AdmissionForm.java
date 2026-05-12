import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AdmissionForm extends JFrame implements ActionListener {

    JLabel title, name, gender, course, address, contact;
    JTextField tname, tcontact;
    JTextArea taddress;
    JRadioButton male, female;
    JComboBox<String> courseBox;
    JButton submit, reset;

    AdmissionForm() {
        setTitle("Admission Enquiry Form");
        setSize(500, 500);
        setLayout(null);

        // Title
        title = new JLabel("Admission Enquiry Form");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setBounds(120, 20, 300, 30);
        add(title);

        // Name
        name = new JLabel("Name:");
        name.setBounds(50, 80, 100, 25);
        add(name);

        tname = new JTextField();
        tname.setBounds(150, 80, 200, 25);
        add(tname);

        // Gender
        gender = new JLabel("Gender:");
        gender.setBounds(50, 120, 100, 25);
        add(gender);

        male = new JRadioButton("Male");
        female = new JRadioButton("Female");

        male.setBounds(150, 120, 80, 25);
        female.setBounds(230, 120, 100, 25);

        ButtonGroup bg = new ButtonGroup();
        bg.add(male);
        bg.add(female);

        add(male);
        add(female);

        // Course
        course = new JLabel("Course:");
        course.setBounds(50, 160, 100, 25);
        add(course);

        String courses[] = {"BCA", "BBA", "B.Tech", "MBA", "MCA"};
        courseBox = new JComboBox<>(courses);
        courseBox.setBounds(150, 160, 200, 25);
        add(courseBox);

        // Address
        address = new JLabel("Address:");
        address.setBounds(50, 200, 100, 25);
        add(address);

        taddress = new JTextArea();
        taddress.setBounds(150, 200, 200, 60);
        add(taddress);

        // Contact
        contact = new JLabel("Contact:");
        contact.setBounds(50, 280, 100, 25);
        add(contact);

        tcontact = new JTextField();
        tcontact.setBounds(150, 280, 200, 25);
        add(tcontact);

        // Buttons
        submit = new JButton("Submit");
        reset = new JButton("Reset");

        submit.setBounds(120, 340, 100, 30);
        reset.setBounds(240, 340, 100, 30);

        add(submit);
        add(reset);

        submit.addActionListener(this);
        reset.addActionListener(this);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == submit) {
            String name = tname.getText();
            String gender = male.isSelected() ? "Male" : "Female";
            String course = (String) courseBox.getSelectedItem();
            String address = taddress.getText();
            String contact = tcontact.getText();

            JOptionPane.showMessageDialog(this,
                    "Submitted Successfully!\n\nName: " + name +
                            "\nGender: " + gender +
                            "\nCourse: " + course +
                            "\nAddress: " + address +
                            "\nContact: " + contact);
        }

        if (e.getSource() == reset) {
            tname.setText("");
            tcontact.setText("");
            taddress.setText("");
            male.setSelected(false);
            female.setSelected(false);
            courseBox.setSelectedIndex(0);
        }
    }

    public static void main(String[] args) {
        new AdmissionForm();
    }
}