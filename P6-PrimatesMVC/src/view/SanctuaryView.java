//Created and Implemented by SiwenWu

package view;

import controller.SanctuaryController;
import model.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.function.Consumer;


/**
 * This class represents the graphical user interface for managing monkeys within a sanctuary.
 * It provides various panels to create, modify, transfer, and list monkeys.
 */
public class SanctuaryView extends JFrame {
    private SanctuaryController controller;
    private JTextArea textArea;

    /**
     * Constructs a new SanctuaryView, setting up the user interface components and layout.
     */
    public SanctuaryView() {
        super("Monkey Sanctuary Management");
        initializeUI();
    }

    /**
     * Sets the controller for this view, which handles user actions and interacts with the model.
     * @param controller the controller that manages user interactions and data manipulation
     */
    public void setController(SanctuaryController controller) {
        this.controller = controller;
    }

    /**
     * Initializes the user interface components and layout of this frame.
     */
    private void initializeUI() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel outerPanel = new JPanel(new GridBagLayout());
        outerPanel.setBorder(new EmptyBorder(20, 50, 20, 50));

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.CENTER;

        Dimension buttonSize = new Dimension(400, 50);
        JButton createMonkeyButton = createButton("Create Monkey", buttonSize);
        JButton modifyMonkeyButton = createButton("Modify Monkey Status", buttonSize);
        JButton transferMonkeyButton = createButton("Transfer Monkey", buttonSize);
        JButton viewListButton = createButton("View List", buttonSize);

        createMonkeyButton.addActionListener(e -> showCreateMonkeyPanel());
        modifyMonkeyButton.addActionListener(e -> showModifyMonkeyPanel());
        transferMonkeyButton.addActionListener(e -> showTransferMonkeyPanel());
        viewListButton.addActionListener(e -> showViewListPanel());

        mainPanel.add(createMonkeyButton);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        mainPanel.add(modifyMonkeyButton);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        mainPanel.add(transferMonkeyButton);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        mainPanel.add(viewListButton);

        outerPanel.add(mainPanel, gbc);
        add(outerPanel, BorderLayout.CENTER);
        textArea = new JTextArea();
        textArea.setEditable(false);
        add(new JScrollPane(textArea), BorderLayout.SOUTH);
        setVisible(true);
    }

    /**
     * Creates a new button with specified text and size.
     * @param text the text to display on the button
     * @param size the dimension specifying the size of the button
     * @return a newly created JButton
     */
    private JButton createButton(String text, Dimension size) {
        JButton button = new JButton(text);
        button.setMinimumSize(size);
        button.setPreferredSize(size);
        button.setMaximumSize(size);
        return button;
    }

    /**
     * Displays a message dialog with the specified message.
     * @param message the message to display
     */
    public void displayMessage(String message) {
        SwingUtilities.invokeLater(() -> {
            JOptionPane.showMessageDialog(this, message, "Info", JOptionPane.INFORMATION_MESSAGE);
        });
    }

    /**
     * Displays an error dialog with the specified error message.
     * @param error the error message to display
     */
    public void displayError(String error) {
        SwingUtilities.invokeLater(() -> {
            JOptionPane.showMessageDialog(this, error, "Error", JOptionPane.ERROR_MESSAGE);
        });
    }

    /**
     * Displays a panel for creating a new monkey. This panel includes form fields for
     * entering monkey details and submitting them to the sanctuary system.
     */
    private void showCreateMonkeyPanel() {
        JDialog dialog = new JDialog((Frame) null, "Create Monkey", true);
        dialog.setSize(500, 450);
        dialog.setLayout(new GridBagLayout());
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 20, 5, 20);

        Dimension preferredSize = new Dimension(350, 30);

        JLabel tipLabel = new JLabel("<html><body style='width: 350px; text-align: center;'>Please avoid naming monkeys with the duplicate name within the same category to prevent errors during subsequent searches.</body></html>");
        tipLabel.setForeground(new Color(255, 100, 100));
        gbc.anchor = GridBagConstraints.CENTER;
        dialog.add(tipLabel, gbc);

        JTextField nameField = new JTextField(10);
        nameField.setPreferredSize(preferredSize);
        JComboBox<Species> speciesBox = new JComboBox<>(Species.values());
        speciesBox.setPreferredSize(preferredSize);
        JComboBox<Sex> sexBox = new JComboBox<>(Sex.values());
        sexBox.setPreferredSize(preferredSize);
        JTextField sizeField = new JTextField(10);
        sizeField.setPreferredSize(preferredSize);
        JTextField weightField = new JTextField(10);
        weightField.setPreferredSize(preferredSize);
        JTextField ageField = new JTextField(10);
        ageField.setPreferredSize(preferredSize);
        JComboBox<FavoriteFood> foodBox = new JComboBox<>(FavoriteFood.values());
        foodBox.setPreferredSize(preferredSize);
        JCheckBox isHealthyCheck = new JCheckBox("Is Healthy");
        isHealthyCheck.setPreferredSize(preferredSize);

        JButton submitButton = new JButton("Submit");
        submitButton.setPreferredSize(preferredSize);
        submitButton.addActionListener(e -> {
            try {
                String name = nameField.getText();
                Species species = (Species) speciesBox.getSelectedItem();
                Sex sex = (Sex) sexBox.getSelectedItem();
                double size = Double.parseDouble(sizeField.getText());
                double weight = Double.parseDouble(weightField.getText());
                int age = Integer.parseInt(ageField.getText());
                FavoriteFood food = (FavoriteFood) foodBox.getSelectedItem();
                boolean isHealthy = isHealthyCheck.isSelected();

                controller.createAndAdmitMonkey(name, species, sex, size, weight, age, food, isHealthy);

            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(dialog, ex.getMessage(), "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Add all components to the frame
        addComponent1(dialog, "Name:", nameField, gbc);
        addComponent1(dialog, "Species:", speciesBox, gbc);
        addComponent1(dialog, "Sex:", sexBox, gbc);
        addComponent1(dialog, "Size (kg):", sizeField, gbc);
        addComponent1(dialog, "Weight (kg):", weightField, gbc);
        addComponent1(dialog, "Age:", ageField, gbc);
        addComponent1(dialog, "Favorite Food:", foodBox, gbc);
        addComponent2(dialog, isHealthyCheck, gbc);
        addComponent2(dialog, submitButton, gbc);

        dialog.setLocationRelativeTo(null);
        dialog.setVisible(true);
    }


    /**
     * Adds a labeled component to a dialog at a specified grid position.
     * @param dialog The dialog window to which the components are added.
     * @param labelText The text for the label describing the associated component.
     * @param component The GUI component to be added to the dialog.
     * @param gbc The grid bag constraints that specify how the component is added to the layout.
     */
    private void addComponent1(JDialog dialog, String labelText, JComponent component, GridBagConstraints gbc) {
        JLabel label = new JLabel(labelText);
        gbc.gridx = 0;
        gbc.gridy = GridBagConstraints.RELATIVE;
        gbc.gridwidth = 1;
        dialog.add(label, gbc);

        gbc.gridx = 1;
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        dialog.add(component, gbc);
    }


    /**
     * Adds a component directly to a dialog without a label.
     * @param dialog The dialog window to which the component is added.
     * @param component The GUI component to be added to the dialog.
     * @param gbc The grid bag constraints that specify how the component is added to the layout.
     */
    private void addComponent2(JDialog dialog, JComponent component, GridBagConstraints gbc) {
        gbc.gridx = 0;
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        dialog.add(component, gbc);
    }


    /**
     * Helper method to add a component to a JFrame with specified GridBagConstraints.
     * @param frame the JFrame to which the component is added
     * @param component the component to add
     * @param gbc the grid bag constraints that specify the layout of the component
     */
    private void addComponent(JFrame frame, Component component, GridBagConstraints gbc) {
        frame.add(component, gbc);
    }

    /**
     * Displays a panel for finding a monkey. This panel includes search fields and a button to initiate the search.
     * @param dialogTitle the title of the dialog
     * @param onSuccess a consumer function to process the found monkey
     */
    private void showFindMonkeyPanel(String dialogTitle, Consumer<Primate> onSuccess) {
        JDialog findDialog = new JDialog(this, dialogTitle, true);
        findDialog.setSize(500, 250);
        findDialog.setLayout(new BorderLayout(10, 10));
        findDialog.setLocationRelativeTo(null);


        JLabel tipLabel = new JLabel("<html><body style='width: 350px; text-align: center;'>You could confirm detailed information from the list to avoid errors due to duplicate names.</body></html>");
        tipLabel.setBorder(new EmptyBorder(10, 10, 10, 10));
        tipLabel.setHorizontalAlignment(JLabel.CENTER);
        findDialog.add(tipLabel, BorderLayout.NORTH);

        JPanel inputPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 20, 5, 20);

        int preferredHeight = 25;

        JLabel nameLabel = new JLabel("Enter Monkey Name:");
        JTextField searchField = new JTextField(20);
        searchField.setPreferredSize(new Dimension(200, preferredHeight));
        gbc.gridy = 0;
        inputPanel.add(nameLabel, gbc);
        inputPanel.add(searchField, gbc);

        JLabel speciesLabel = new JLabel("Select Species:");
        JComboBox<Species> speciesBox = new JComboBox<>(Species.values());
        speciesBox.setPreferredSize(new Dimension(200, preferredHeight));
        gbc.gridy = 1;
        inputPanel.add(speciesLabel, gbc);
        inputPanel.add(speciesBox, gbc);


        JButton findButton = new JButton("Find");
        findButton.setPreferredSize(new Dimension(200, preferredHeight));
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        inputPanel.add(findButton, gbc);

        findDialog.add(inputPanel, BorderLayout.CENTER);

        findButton.addActionListener(e -> {
            String monkeyName = searchField.getText();
            Species species = (Species) speciesBox.getSelectedItem();
            Primate foundMonkey = controller.findMonkey(monkeyName, species);
            if (foundMonkey != null) {
                findDialog.dispose();
                onSuccess.accept(foundMonkey);
            } else {
                JOptionPane.showMessageDialog(findDialog, "Monkey not found!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        findDialog.setVisible(true);
    }

    /**
     * Opens a panel for modifying the status of an existing monkey. This involves first finding the monkey
     * through a search panel and then allowing changes to its details.
     */
    private void showModifyMonkeyPanel() {
        showFindMonkeyPanel("Modify Monkey Status", this::showModifyMonkeyDialog);
    }

    /**
     * Displays a dialog for updating the details of a specific monkey once it has been found.
     * This dialog provides fields to update various attributes such as name, species, etc.
     * @param monkey The primate object whose details are to be modified.
     */
    private void showModifyMonkeyDialog(Primate monkey) {
        JDialog dialog = new JDialog(this, "Modify Monkey Details", true);
        dialog.setSize(500, 400);
        dialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel();
        populateModifyPanel(panel, monkey);
        dialog.add(panel);

        dialog.setVisible(true);
    }


    /**
     * Populates the modification panel with input fields for updating monkey attributes.
     * Only updates the attributes if changes are detected upon submission.
     * @param panel The panel to which the components are added.
     * @param monkey The primate object whose data is used to initialize the fields.
     */
    private void populateModifyPanel(JPanel panel, Primate monkey) {
        panel.removeAll();
        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        // Create fields and set initial values
        JTextField nameField = new JTextField(monkey.getName(), 10);
        JComboBox<Species> speciesBox = new JComboBox<>(Species.values());
        speciesBox.setSelectedItem(monkey.getSpecies());
        JComboBox<Sex> sexBox = new JComboBox<>(Sex.values());
        sexBox.setSelectedItem(monkey.getSex());
        JTextField sizeField = new JTextField(String.valueOf(monkey.getSize()), 10);
        JTextField weightField = new JTextField(String.valueOf(monkey.getWeight()), 10);
        JTextField ageField = new JTextField(String.valueOf(monkey.getAge()), 10);
        JComboBox<FavoriteFood> foodBox = new JComboBox<>(FavoriteFood.values());
        foodBox.setSelectedItem(monkey.getFavoriteFood());
        JCheckBox isHealthyCheck = new JCheckBox("Is Healthy", monkey.getIsHealthy());

        // Add components to the panel
        addComponent(panel, "Name:", nameField, gbc, 0);
        addComponent(panel, "Species:", speciesBox, gbc, 1);
        addComponent(panel, "Sex:", sexBox, gbc, 2);
        addComponent(panel, "Size (kg):", sizeField, gbc, 3);
        addComponent(panel, "Weight (kg):", weightField, gbc, 4);
        addComponent(panel, "Age:", ageField, gbc, 5);
        addComponent(panel, "Favorite Food:", foodBox, gbc, 6);
        addComponent(panel, "Is Healthy:", isHealthyCheck, gbc, 7);

        // Add submit button with action listener to update attributes
        JButton submitButton = new JButton("Submit All Changes");
        submitButton.addActionListener(e -> {
            // Trigger update in the controller with all the collected values
            controller.updateMonkey(monkey, nameField.getText(), (Species) speciesBox.getSelectedItem(),
                    (Sex) sexBox.getSelectedItem(), Double.parseDouble(sizeField.getText()),
                    Double.parseDouble(weightField.getText()), Integer.parseInt(ageField.getText()),
                    (FavoriteFood) foodBox.getSelectedItem(), isHealthyCheck.isSelected());
        });
        gbc.gridx = 0;
        gbc.gridy = 8;
        gbc.gridwidth = 3;
        panel.add(submitButton, gbc);

        // Refresh the panel to reflect the newly added components
        panel.revalidate();
        panel.repaint();
    }


    /**
     * Adds a label and its corresponding input field to a panel at a specified row, using GridBagConstraints.
     *
     * @param panel The panel to which the label and field are added; it should use a GridBagLayout.
     * @param labelText The text for the label, describing the input field.
     * @param field The input component (e.g., JTextField, JComboBox) where users interact.
     * @param gbc The layout constraints applied to the components in the GridBagLayout.
     * @param row The vertical position in the grid where the label and field are placed.
     */
    private void addComponent(JPanel panel, String labelText, JComponent field, GridBagConstraints gbc, int row) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.anchor = GridBagConstraints.EAST;
        gbc.insets = new Insets(5, 50, 5, 25);
        panel.add(new JLabel(labelText), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(field, gbc);

        gbc.weightx = 0;
    }


    /**
     * Displays a panel to select a monkey for transfer either to isolation or to an enclosure.
     * It uses a search panel to find the monkey before presenting transfer options.
     */
    private void showTransferMonkeyPanel() {
        showFindMonkeyPanel("Transfer Monkey", this::showTransferOptionsDialog);
    }

    /**
     * Displays a dialog allowing the transfer of a specified monkey either to isolation or an enclosure.
     * This dialog presents the user with options to select the desired transfer destination.
     * @param monkey The primate object to be transferred.
     */
    private void showTransferOptionsDialog(Primate monkey) {
        JDialog transferDialog = new JDialog(this, "Transfer Options", true);
        transferDialog.setSize(400, 200);
        transferDialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel(new GridLayout(3, 1));
        panel.add(new JLabel("Transfer " + monkey.getName() + ":"));

        JButton toIsolationButton = new JButton("Move to Isolation");
        toIsolationButton.addActionListener(e -> {
            controller.transferMonkeyToIsolation(monkey.getName(),monkey.getSpecies());
        });

        JButton toEnclosureButton = new JButton("Move to Enclosure");
        toEnclosureButton.addActionListener(e -> {
            controller.transferMonkeyToEnclosure(monkey.getName(),monkey.getSpecies());
        });

        panel.add(toIsolationButton);
        panel.add(toEnclosureButton);

        transferDialog.add(panel);
        transferDialog.setVisible(true);
    }


    /**
     * Displays a panel that lists all monkeys, allowing the user to view monkeys in various categories,
     * such as all monkeys, those in isolation, or those in specific enclosures.
     */
    private void showViewListPanel() {
        JFrame listFrame = new JFrame("View Monkeys");
        listFrame.setSize(500, 300);
        listFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        listFrame.setLocationRelativeTo(null);
        listFrame.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 20, 10, 20);

        JButton listAllButton = new JButton("All Monkeys in Sanctuary (In alphabetical list order)");
        listAllButton.addActionListener(e -> controller.listAllMonkeys());
        listFrame.add(listAllButton, gbc);

        JButton listIsolationButton = new JButton("All Monkeys in Isolation Units");
        listIsolationButton.addActionListener(e -> controller.viewMonkeysInIsolation());
        listFrame.add(listIsolationButton, gbc);

        JButton listEnclosureButton = new JButton("All Monkeys in Enclosure Units");
        listEnclosureButton.addActionListener(e -> controller.viewMonkeysInEnclosure());
        listFrame.add(listEnclosureButton, gbc);

        JPanel speciesPanel = new JPanel(new BorderLayout());
        JComboBox<Species> speciesComboBox = new JComboBox<>(Species.values());
        JButton listSpecificEnclosureButton = new JButton("All Monkeys in Specific Enclosure");
        listSpecificEnclosureButton.addActionListener(e -> {
            Species selectedSpecies = (Species) speciesComboBox.getSelectedItem();
            controller.viewMonkeysInEnclosures(selectedSpecies);
        });

        speciesPanel.add(speciesComboBox, BorderLayout.CENTER);
        speciesPanel.add(listSpecificEnclosureButton, BorderLayout.EAST);
        listFrame.add(speciesPanel, gbc);

        listFrame.setVisible(true);
    }


    /**
     * Displays detailed information about monkeys in a dialog. The information can vary depending on the category
     * such as isolation, enclosure, or specific species enclosures.
     * @param title The title of the dialog window.
     * @param details The details of monkeys to be displayed.
     */
    private void displayMonkeyDetails(String title, ArrayList<String> details) {
        JDialog dialog = new JDialog(this, title, true);
        dialog.setSize(500, 400);
        dialog.setLocationRelativeTo(null);

        JTextArea textArea = new JTextArea();
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

        SwingUtilities.invokeLater(() -> {
            textArea.setText("");
            for (String detail : details) {
                textArea.append(detail + "\n");
            }
        });

        dialog.add(scrollPane);
        dialog.setVisible(true);
    }


    /**
     * Displays monkeys currently housed in isolation units, detailing each monkey's specific information.
     * @param isolationDetails List of details about monkeys in isolation units.
     */
    public void displayMonkeysInIsolations(ArrayList<String> isolationDetails) {
        displayMonkeyDetails("Monkeys in Isolation", isolationDetails);
    }


    /**
     * Displays monkeys currently housed in enclosure units, detailing each monkey's specific information.
     * @param enclosureDetails List of details about monkeys in enclosure units.
     */
    public void displayMonkeysInEnclosures(ArrayList<String> enclosureDetails) {
        displayMonkeyDetails("Monkeys in Enclosure", enclosureDetails);
    }

    /**
     * Displays monkeys from a specific species housed in specific enclosures, detailing each monkey's specific information.
     * @param specificEnclosureDetails List of details about monkeys in specific species enclosures.
     */
    public void displayMonkeysInEveryEnclosures(ArrayList<String> specificEnclosureDetails) {
        displayMonkeyDetails("Specific Species in Enclosures", specificEnclosureDetails);
    }

    /**
     * Displays all monkeys in the sanctuary in alphabetical order, detailing each monkey's specific information.
     * @param allMonkeys List of all monkeys in the sanctuary.
     */
    public void displayMonkeys(ArrayList<String> allMonkeys) {
        displayMonkeyDetails("All Monkeys", allMonkeys);
    }

    /**
     * The main method serves as the entry point for the Monkey Sanctuary Management application.
     * It initializes the model, view, and controller components, and sets up the necessary connections between them.
     * Finally, it makes the view visible, thereby starting the user interface of the application.
     * @param args The command line arguments (not used in this application).
     */
    public static void main(String[] args) {
        Sanctuary model = new Sanctuary();
        SanctuaryView view = new SanctuaryView();
        SanctuaryController controller = new SanctuaryController(model, view);
        view.setController(controller);
        view.setVisible(true);
    }

}


