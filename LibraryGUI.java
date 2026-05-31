import javax.swing.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class LibraryGUI {

    public static void main(String[] args) {

        JFrame f = new JFrame("Library Book Issue System");

        // Labels
        JLabel nameLabel = new JLabel("Student Name:");
        JLabel rollLabel = new JLabel("Roll Number:");
        JLabel titleLabel = new JLabel("Book Title:");
        JLabel categoryLabel = new JLabel("Book Category:");
        JLabel issueLabel = new JLabel("Issue Date:");
        JLabel returnLabel = new JLabel("Return Date:");
        JLabel remarksLabel = new JLabel("Remarks:");

        // TextFields
        JTextField nameField = new JTextField();
        JTextField rollField = new JTextField();
        JTextField titleField = new JTextField();
        JTextField issueField = new JTextField();
        JTextField returnField = new JTextField();

        // TextArea
        JTextArea remarksArea = new JTextArea();

        // ComboBox
        String categories[] = {"Select", "Programming", "AI", "Databases", "Networking"};
        JComboBox<String> categoryBox = new JComboBox<>(categories);

        // Radio Buttons
        JRadioButton newBook = new JRadioButton("New Edition");
        JRadioButton oldBook = new JRadioButton("Old Edition");

        ButtonGroup bg = new ButtonGroup();
        bg.add(newBook);
        bg.add(oldBook);

        // Buttons
        JButton issueBtn = new JButton("Issue Book");
        JButton resetBtn = new JButton("Reset");
        JButton exitBtn = new JButton("Exit");

        // Set Bounds
        nameLabel.setBounds(30, 30, 120, 25);
        nameField.setBounds(160, 30, 180, 25);

        rollLabel.setBounds(30, 70, 120, 25);
        rollField.setBounds(160, 70, 180, 25);

        titleLabel.setBounds(30, 110, 120, 25);
        titleField.setBounds(160, 110, 180, 25);

        categoryLabel.setBounds(30, 150, 120, 25);
        categoryBox.setBounds(160, 150, 180, 25);

        issueLabel.setBounds(30, 190, 120, 25);
        issueField.setBounds(160, 190, 180, 25);

        returnLabel.setBounds(30, 230, 120, 25);
        returnField.setBounds(160, 230, 180, 25);

        remarksLabel.setBounds(30, 270, 120, 25);
        remarksArea.setBounds(160, 270, 180, 60);

        newBook.setBounds(160, 340, 120, 25);
        oldBook.setBounds(280, 340, 120, 25);

        issueBtn.setBounds(30, 390, 120, 30);
        resetBtn.setBounds(170, 390, 120, 30);
        exitBtn.setBounds(310, 390, 120, 30);

        // Add Components
        f.add(nameLabel);
        f.add(nameField);

        f.add(rollLabel);
        f.add(rollField);

        f.add(titleLabel);
        f.add(titleField);

        f.add(categoryLabel);
        f.add(categoryBox);

        f.add(issueLabel);
        f.add(issueField);

        f.add(returnLabel);
        f.add(returnField);

        f.add(remarksLabel);
        f.add(remarksArea);

        f.add(newBook);
        f.add(oldBook);

        f.add(issueBtn);
        f.add(resetBtn);
        f.add(exitBtn);

        // Issue Button Event
        issueBtn.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                try {

                    String name = nameField.getText();
                    String roll = rollField.getText();
                    String title = titleField.getText();
                    String issueDate = issueField.getText();
                    String returnDate = returnField.getText();

                    // Empty Field Exception
                    if(name.isEmpty() || roll.isEmpty() || title.isEmpty()
                            || issueDate.isEmpty() || returnDate.isEmpty()) {

                        throw new EmptyFieldException("All fields are required");
                    }

                    // Invalid Roll Number Exception
                    if(!roll.matches("[0-9]+")) {

                        throw new InvalidRollNumberException("Roll Number must contain digits only");
                    }

                    // Null Selection Exception
                    if(categoryBox.getSelectedIndex() == 0) {

                        throw new NullPointerException("Please select book category");
                    }

                    if(!newBook.isSelected() && !oldBook.isSelected()) {

                        throw new NullPointerException("Please select book type");
                    }

                    // Date Validation
                    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

                    Date issue = sdf.parse(issueDate);
                    Date ret = sdf.parse(returnDate);

                    if(ret.before(issue)) {

                        throw new Exception("Return date cannot be before issue date");
                    }

                    // NumberFormatException
                    Integer.parseInt(roll);

                    JOptionPane.showMessageDialog(f,
                            "Book Issued Successfully");

                }

                catch (EmptyFieldException ex) {

                    JOptionPane.showMessageDialog(f, ex.getMessage());

                }

                catch (InvalidRollNumberException ex) {

                    JOptionPane.showMessageDialog(f, ex.getMessage());

                }

                catch (NumberFormatException ex) {

                    JOptionPane.showMessageDialog(f,
                            "Invalid Number Format");

                }

                catch (Exception ex) {

                    JOptionPane.showMessageDialog(f, ex.getMessage());

                }

                finally {

                    JOptionPane.showMessageDialog(f,
                            "Operation Completed");
                }
            }
        });

        // Reset Button
        resetBtn.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                nameField.setText("");
                rollField.setText("");
                titleField.setText("");
                issueField.setText("");
                returnField.setText("");
                remarksArea.setText("");

                categoryBox.setSelectedIndex(0);

                bg.clearSelection();
            }
        });

        // Exit Button
        exitBtn.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                System.exit(0);
            }
        });

        // Frame Settings
        f.setSize(500, 500);
        f.setLayout(null);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}