package package1;

import java.awt.EventQueue;

import java.sql.*;
import javax.swing.JFrame;
import javax.swing.AbstractButton;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.Image;
import java.awt.Color;
import javax.swing.JPanel;
import javax.swing.border.LineBorder;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.awt.event.ActionEvent;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;

public class OnclickRecipe {

    JFrame frame;
    private JTextField name;
    private Connection con;
    private String recipeId;
    private JLabel Img_recipe; // Declare Img_recipe as a class member
	private JTextArea about;
	private JTextArea ingredients;
	private JTextArea process;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    String recipeId = "your_recipe_id";
                    OnclickRecipe window = new OnclickRecipe(recipeId);
                    window.frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the application.
     */
    public OnclickRecipe(String recipeId) {
        this.recipeId = recipeId; // Set the recipeId
        initialize();
        establishConnection();
    }

    private void establishConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost/recipe_app", "root", "");

            // Use this.recipeId to fetch data for the specific recipe
            String query = "SELECT * FROM own_recipe WHERE id = ?";
            PreparedStatement statement = con.prepareStatement(query);
            statement.setString(1, this.recipeId); // Use this.recipeId

            // Execute the query and get the ResultSet
            ResultSet resultSet = statement.executeQuery();

            // Check if the result set has at least one row
            if (resultSet.next()) {
                try {
                    // Fetch data from the ResultSet
                    String recipeimg = resultSet.getString("dish_image");
                    String recipeName = resultSet.getString("dish_name");
                    String recipeingredient = resultSet.getString("dish_ingredient");
                    String recipecuisine = resultSet.getString("dish_cuisine");
                    String recipeprocedure = resultSet.getString("dish_procedure");
                    String description = resultSet.getString("dish_introduction");

                    // Set the fetched data to your UI components
                    name.setText(recipeName);
                    about.setText(description);
                    ingredients.setText(recipeingredient);
                    process.setText(recipeprocedure);

                    // Set the image icon for Img_recipe after recipeimg is initialized
                    ImageIcon imageIcon = new ImageIcon(recipeimg);
                    Image image = imageIcon.getImage().getScaledInstance(342, 336, Image.SCALE_SMOOTH);
                    Img_recipe.setIcon(new ImageIcon(image));

                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            } else {
                // Handle the case where no data is found for the given recipeId
                System.out.println("No data found for recipeId: " + this.recipeId);
            }

        } catch (ClassNotFoundException ex) {
            ex.printStackTrace();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    private ImageIcon resizeImageIcon(String imagePath, int width, int height) {
        ImageIcon icon = new ImageIcon(imagePath); // Load the original image
        Image img = icon.getImage(); // Get the image
        Image resizedImg = img.getScaledInstance(width, height, Image.SCALE_SMOOTH); // Scale the image to fit the button size
        return new ImageIcon(resizedImg); // Return the resized image icon
    }

    /**
     * Initialize the contents of the frame.
     */
    private void initialize() {
        frame = new JFrame();
        frame.setBounds(100, 100, 959, 713);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(null);

        JButton btnNewButton = new JButton("");
        btnNewButton.setBackground(new Color(255, 255, 255));
        btnNewButton.setIcon(resizeImageIcon("C:\\Design\\back.png", 65, 55)); // Resize and set icon for the button
        btnNewButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                Your_own_recipes yor = new Your_own_recipes();
                yor.frame.setVisible(true);
                frame.dispose();

            }
        });
        btnNewButton.setBounds(10, 26, 65, 55);
        frame.getContentPane().add(btnNewButton);

        JLabel lblCheckThisOut = new JLabel("Check this one out");
        lblCheckThisOut.setFont(new Font("Tahoma", Font.PLAIN, 20));
        lblCheckThisOut.setBounds(85, 38, 167, 30);
        frame.getContentPane().add(lblCheckThisOut);

        JLabel lblAddRecipeOf_1 = new JLabel("!");
        lblAddRecipeOf_1.setForeground(new Color(255, 128, 0));
        lblAddRecipeOf_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
        lblAddRecipeOf_1.setBounds(253, 38, 16, 30);
        frame.getContentPane().add(lblAddRecipeOf_1);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBorder(new LineBorder(new Color(0, 0, 0)));
        panel.setBounds(92, 95, 781, 551);
        frame.getContentPane().add(panel);

        Img_recipe = new JLabel("");

        Img_recipe.setBackground(Color.GRAY);
        Img_recipe.setOpaque(true);
        Img_recipe.setBounds(15, 22, 342, 336);
        panel.add(Img_recipe);

        name = new JTextField();
        name.setBackground(new Color(223, 223, 223));
        name.setFont(new Font("Tahoma", Font.BOLD, 22));
        name.setEditable(false);
        name.setBackground(panel.getBackground()); // Set the background color of the text field to match its container
        name.setBorder(null);
        name.setBounds(370, 24, 388, 51);
        panel.add(name);
        name.setColumns(10);

        JLabel lblNewLabel = new JLabel("Ingredients\r\n");
        lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 21));
        lblNewLabel.setBounds(370, 203, 140, 30);
        panel.add(lblNewLabel);

        JLabel lblNewLabel_1 = new JLabel("Procedure");
        lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 21));
        lblNewLabel_1.setBounds(15, 369, 140, 30);
        panel.add(lblNewLabel_1);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(370, 86, 388, 111);
        panel.add(scrollPane);
        
        about = new JTextArea();
        about.setBackground(panel.getBackground()); // Set the background color of the text area to match its container
        about.setBorder(null); 
        about.setLineWrap(true);
        about.setEditable(false);
        scrollPane.setViewportView(about);

        JScrollPane scrollPane_1 = new JScrollPane();
        scrollPane_1.setBounds(367, 238, 199, 122);
        panel.add(scrollPane_1);
        
        ingredients = new JTextArea();
        ingredients.setBackground(panel.getBackground()); // Set the background color of the text field to match its container
        ingredients.setBorder(null);
        ingredients.setLineWrap(true);
        ingredients.setEditable(false);
        scrollPane_1.setViewportView(ingredients);

        JScrollPane scrollPane_1_1 = new JScrollPane();
        scrollPane_1_1.setBounds(15, 407, 740, 122);
        panel.add(scrollPane_1_1);
        process = new JTextArea();
        process.setBackground(panel.getBackground()); // Set the background color of the text field to match its container
        process.setBorder(null);
        process.setLineWrap(true);
        
        
        scrollPane_1_1.setViewportView(process);
        process.setEditable(false);
        
        JButton delete = new JButton("");
        delete.setIcon(resizeImageIcon("C:\\Design\\trash.png", 65, 55)); // Resize and set icon for the button
        delete.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		try {
                    // Establish connection
                    Class.forName("com.mysql.cj.jdbc.Driver");
                    Connection con = DriverManager.getConnection("jdbc:mysql://localhost/recipe_app", "root", "");

                    // Create the delete query
                    String deleteQuery = "DELETE FROM own_recipe WHERE id = ?";
                    PreparedStatement deleteStatement = con.prepareStatement(deleteQuery);
                    deleteStatement.setString(1, recipeId); // Use the recipeId to delete the specific recipe

                    // Execute the delete query
                    int deletedRows = deleteStatement.executeUpdate();

                    if (deletedRows > 0) {
                        System.out.println("Recipe deleted successfully.");
                        // Optionally, you can reset the UI components here
                        name.setText("");
                        about.setText("");
                        ingredients.setText("");
                        process.setText("");
                        Img_recipe.setIcon(null); // Clear the image
                        
                        JOptionPane.showMessageDialog(frame, "Recipe deleted successfully.");
                        
                        frame.dispose();               
                        Your_own_recipes yor = new Your_own_recipes();
                        yor.frame.setVisible(true);

                    } else {
                        System.out.println("Failed to delete recipe.");
                    }

                    con.close(); // Close the connection

                } catch (ClassNotFoundException ex) {
                    ex.printStackTrace();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
        		
        	}
        });
        delete.setBackground(Color.WHITE);
        delete.setBounds(870, 26, 65, 55);
        frame.getContentPane().add(delete);
        
        JButton update = new JButton("");
        update.setIcon(resizeImageIcon("C:\\Design\\update.png", 65, 55)); // Resize and set icon for the button
        update.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		String update = recipeId; 
        		Updaterecipe ur = new Updaterecipe(recipeId);
        		ur.frame.setVisible(true);
				frame.dispose();
        	}
        });
        update.setBackground(Color.WHITE);
        update.setBounds(795, 26, 65, 55);
        frame.getContentPane().add(update);
    }
}
