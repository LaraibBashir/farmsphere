import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;
import javax.swing.border.TitledBorder;

public class DSA {
    private JFrame frame;
    private JTextField animalNameField, animalAgeField, quantityField, speciesField;
    private JComboBox<String> animalTypeComboBox, healthComboBox;
    private Queue<String> animalQueue;
    private JLabel animalImageLabel;
    private JTextArea animalDetailsTextArea;
    private LinkedList<Animal> animals;
    private Stack<String> animalImages;
    private JTextField searchField;
    private File uploadedImage;

    static class Animal {
        String type, name, species;
        int age, quantity;
        String healthStatus;
        String imagePath;

        Animal(String type, String name, int age, String healthStatus, String species, int quantity, String imagePath) {
            this.type = type;
            this.name = name;
            this.age = age;
            this.healthStatus = healthStatus;
            this.species = species;
            this.quantity = quantity;
            this.imagePath = imagePath;
        }

        @Override
        public String toString() {
            return type + "," + name + "," + age + "," + healthStatus + "," + species + "," + quantity + "," + (imagePath != null ? imagePath : "No Image");
        }
    }

    public DSA() {
        animals = new LinkedList<>();
        animalQueue = new LinkedList<>();
        animalImages = new Stack<>();
        loadAnimalImages();

        frame = new JFrame("FarmSphere");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1000, 700);
        frame.setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(new Color(255, 255, 255));
        frame.add(mainPanel);

        JPanel inputPanel = new JPanel(new GridLayout(8, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(255, 128, 0), 2),
                "Add Animal",
                TitledBorder.DEFAULT_JUSTIFICATION,
                TitledBorder.DEFAULT_POSITION,
                new Font("Arial", Font.BOLD, 26)
        ));
        inputPanel.setBackground(new Color(234, 211, 113));
        Font inputFont = new Font("Arial", Font.PLAIN, 20);

        JLabel typeLabel = new JLabel("Animal Type:");
        typeLabel.setFont(inputFont);
        JLabel nameLabel = new JLabel("Animal Name:");
        nameLabel.setFont(inputFont);
        JLabel ageLabel = new JLabel("Age:");
        ageLabel.setFont(inputFont);
        JLabel healthLabel = new JLabel("Health:");
        healthLabel.setFont(inputFont);
        JLabel speciesLabel = new JLabel("Species:");
        speciesLabel.setFont(inputFont);
        JLabel quantityLabel = new JLabel("Quantity:");
        quantityLabel.setFont(inputFont);

        animalNameField = new JTextField();
        animalNameField.setFont(inputFont);
        animalAgeField = new JTextField();
        animalAgeField.setFont(inputFont);
        quantityField = new JTextField();
        quantityField.setFont(inputFont);
        speciesField = new JTextField();
        speciesField.setFont(inputFont);

        String[] animalTypes = {"Pet", "Aqua", "Farm", "Jungle"};
        animalTypeComboBox = new JComboBox<>(animalTypes);
        animalTypeComboBox.setFont(inputFont);

        String[] healthOptions = {"Sick", "Fit"};
        healthComboBox = new JComboBox<>(healthOptions);
        healthComboBox.setFont(inputFont);

        JButton addButton = new JButton("Add Animal");
        addButton.setBackground(new Color(71, 236, 71));
        JButton uploadButton = new JButton("Upload Image");
        uploadButton.setBackground(new Color(255, 182, 193));

        inputPanel.add(typeLabel);
        inputPanel.add(animalTypeComboBox);
        inputPanel.add(nameLabel);
        inputPanel.add(animalNameField);
        inputPanel.add(ageLabel);
        inputPanel.add(animalAgeField);
        inputPanel.add(healthLabel);
        inputPanel.add(healthComboBox);
        inputPanel.add(speciesLabel);
        inputPanel.add(speciesField);
        inputPanel.add(quantityLabel);
        inputPanel.add(quantityField);
        inputPanel.add(uploadButton);
        inputPanel.add(addButton);

        JPanel listPanel = new JPanel(new BorderLayout());
        listPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(255, 128, 0), 2),
                "Animal List",
                TitledBorder.DEFAULT_JUSTIFICATION,
                TitledBorder.DEFAULT_POSITION,
                new Font("Arial", Font.BOLD, 25)
        ));
        listPanel.setBackground(new Color(143, 207, 246));

        DefaultListModel<String> animalListModel = new DefaultListModel<>();
        JList<String> animalList = new JList<>(animalListModel);
        JScrollPane scrollPane = new JScrollPane(animalList);
        listPanel.add(scrollPane, BorderLayout.CENTER);

        JPanel detailPanel = new JPanel(new BorderLayout());
        detailPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(255, 128, 0), 2),
                "Animal Image",
                TitledBorder.DEFAULT_JUSTIFICATION,
                TitledBorder.DEFAULT_POSITION,
                new Font("Arial", Font.BOLD, 25)
        ));
        detailPanel.setBackground(new Color(232, 232, 215));
        animalImageLabel = new JLabel();
        animalImageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        animalImageLabel.setPreferredSize(new Dimension(400, 400));
        animalDetailsTextArea = new JTextArea();
        animalDetailsTextArea.setEditable(false);
        animalDetailsTextArea.setFont(new Font("Arial", Font.PLAIN, 18));
        animalDetailsTextArea.setBackground(new Color(250, 167, 167));
        animalDetailsTextArea.setLineWrap(true);
        detailPanel.add(animalImageLabel, BorderLayout.NORTH);
        detailPanel.add(new JScrollPane(animalDetailsTextArea), BorderLayout.CENTER);

        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        actionPanel.setBackground(new Color(239, 123, 229));
        JButton deleteButton = new JButton("Delete Selected");
        deleteButton.setBackground(new Color(230, 16, 16));
        deleteButton.setForeground(Color.WHITE);
        searchField = new JTextField(15);
        JButton searchButton = new JButton("Search by Name");
        searchButton.setBackground(new Color(11, 163, 246));
        searchButton.setForeground(Color.WHITE);

        actionPanel.add(searchButton);
        actionPanel.add(searchField);
        actionPanel.add(deleteButton);

        mainPanel.add(inputPanel, BorderLayout.NORTH);
        mainPanel.add(listPanel, BorderLayout.CENTER);
        mainPanel.add(detailPanel, BorderLayout.EAST);
        mainPanel.add(actionPanel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> addAnimal(animalListModel));
        deleteButton.addActionListener(e -> deleteAnimal(animalList, animalListModel));
        searchButton.addActionListener(e -> searchAnimal());
        uploadButton.addActionListener(e -> uploadImage());

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        frame.setVisible(true);
    }

    private void loadAnimalImages() {
        animalImages.push("images/cow.jpg");
        animalImages.push("images/chicken.jpg");
        animalImages.push("images/sheep.jpg");
        animalImages.push("images/goat.jpg");
        animalImages.push("images/horse.jpg");
    }

    private void uploadImage() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Select Animal Image");
        fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Image Files", "jpg", "png", "jpeg"));
        int result = fileChooser.showOpenDialog(frame);
        if (result == JFileChooser.APPROVE_OPTION) {
            uploadedImage = fileChooser.getSelectedFile();
            JOptionPane.showMessageDialog(frame, "Image uploaded successfully!");
        }
    }

    private void addAnimal(DefaultListModel<String> animalListModel) {
        try {
            String type = (String) animalTypeComboBox.getSelectedItem();
            String name = animalNameField.getText().trim();
            int age = Integer.parseInt(animalAgeField.getText().trim());
            String healthStatus = (String) healthComboBox.getSelectedItem();
            String species = speciesField.getText().trim();
            int quantity = Integer.parseInt(quantityField.getText().trim());

            if (!type.isEmpty() && !name.isEmpty()) {
                String imagePath = (uploadedImage != null) ? uploadedImage.getAbsolutePath() : null;
                Animal newAnimal = new Animal(type, name, age, healthStatus, species, quantity, imagePath);
                animals.add(newAnimal);
                animalQueue.offer(newAnimal.name);
                animalListModel.addElement(newAnimal.name);
                saveAnimalToFile(newAnimal);
                animalTypeComboBox.setSelectedIndex(0);
                animalNameField.setText("");
                animalAgeField.setText("");
                quantityField.setText("");
                speciesField.setText("");
                JOptionPane.showMessageDialog(frame, "Animal added successfully!");
            } else {
                JOptionPane.showMessageDialog(frame, "Please fill all fields!");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Age and Quantity must be valid numbers.");
        }
    }

    private void saveAnimalToFile(Animal animal) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("animal_details.txt", true))) {
            writer.write("Type: " + animal.type);
            writer.newLine();
            writer.write("Name: " + animal.name);
            writer.newLine();
            writer.write("Age: " + animal.age);
            writer.newLine();
            writer.write("Health: " + animal.healthStatus);
            writer.newLine();
            writer.write("Species: " + animal.species);
            writer.newLine();
            writer.write("Quantity: " + animal.quantity);
            writer.newLine();
            writer.write("Image: " + (animal.imagePath != null ? animal.imagePath : "No Image"));
            writer.newLine();
            writer.write("----------------------------------------------");
            writer.newLine(); // To separate different animals' details
        } catch (IOException e) {
            JOptionPane.showMessageDialog(frame, "Error saving animal details to file.");
        }
    }
    

    private void deleteAnimal(JList<String> animalList, DefaultListModel<String> animalListModel) {
        int selectedIndex = animalList.getSelectedIndex();
        if (selectedIndex != -1) {
            animals.remove(selectedIndex);
            animalQueue.remove();
            animalListModel.removeElementAt(selectedIndex);
            animalImageLabel.setIcon(null);
            animalDetailsTextArea.setText("");
            JOptionPane.showMessageDialog(frame, "Animal deleted successfully!");
        } else {
            JOptionPane.showMessageDialog(frame, "Please select an animal to delete.");
        }
    }


    private void displayImage(String imagePath) {
        try {
            ImageIcon icon = new ImageIcon(imagePath);
            Image img = icon.getImage().getScaledInstance(animalImageLabel.getWidth(), animalImageLabel.getHeight(), Image.SCALE_SMOOTH);
            animalImageLabel.setIcon(new ImageIcon(img));
        } catch (Exception e) {
            animalImageLabel.setIcon(null); // Clear the label on error
            JOptionPane.showMessageDialog(frame, "Error displaying the image.");
        }
    }
    
    private void searchAnimal() {
        String searchQuery = searchField.getText().trim().toLowerCase();
        if (searchQuery.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Please enter an animal name to search.");
            return;
        }
    
        for (Animal animal : animals) {
            if (animal.name.toLowerCase().equals(searchQuery)) {
                // Display animal details in the text area
                animalDetailsTextArea.setText(
                    "Type: " + animal.type + "\n" +
                    "Name: " + animal.name + "\n" +
                    "Age: " + animal.age + "\n" +
                    "Health: " + animal.healthStatus + "\n" +
                    "Species: " + animal.species + "\n" +
                    "Quantity: " + animal.quantity
                );
    
                // Display the image if available
                if (animal.imagePath != null && new File(animal.imagePath).exists()) {
                    displayImage(animal.imagePath);
                } else {
                    animalImageLabel.setIcon(null); // Clear the label if no image is found
                    JOptionPane.showMessageDialog(frame, "No image available for this animal.");
                }
    
                return;
            }
        }
    
        // If no match is found
        animalDetailsTextArea.setText("");
        animalImageLabel.setIcon(null);
        JOptionPane.showMessageDialog(frame, "No animal found with the given name.");
    }
    
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(DSA::new);
    }
}