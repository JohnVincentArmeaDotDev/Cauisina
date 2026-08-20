package package1;

import java.awt.EventQueue;

import java.sql.*;
import javax.swing.JFrame;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.Image;
import java.awt.Color;
import javax.swing.JPanel;
import javax.swing.JLayeredPane;
import javax.swing.JOptionPane;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.border.LineBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.JTextArea;
import java.awt.event.ActionListener;
import java.io.File;
import java.awt.event.ActionEvent;
import javax.swing.JScrollPane;


public class Addrecipe {

	JFrame frame;
	private JTextField txt_img;
	private JTextField txt_name_dish;
	private JTextField txt_cuisine;
	private JTextArea txt_ingredients;
    private JTextArea txt_cook_procedure;
    private JTextArea txt_introduction;
    private Connection con; // Database connection variable
    private JLabel Img_recipe;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Addrecipe window = new Addrecipe();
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
	public Addrecipe() {
		initialize();
        establishConnection(); // Call the method to establish the database connection
	}
	
	 private void establishConnection() {
	        try {
	            Class.forName("com.mysql.cj.jdbc.Driver");
	            con = DriverManager.getConnection("jdbc:mysql://localhost/recipe_app", "root", "");
	        } catch (ClassNotFoundException ex) {
	            ex.printStackTrace();
	        } catch (SQLException ex) {
	            ex.printStackTrace();
	        }
	    }
	
	// Resize method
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
		frame.setBounds(100, 100, 959, 618);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JButton btnNewButton = new JButton("");
		btnNewButton.setBackground(Color.WHITE);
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
		
		JButton btnNewButton_1 = new JButton("");
		btnNewButton_1.setBackground(Color.WHITE);
		btnNewButton_1.setIcon(resizeImageIcon("C:\\Design\\add.png", 65, 55)); // Resize and set icon for the button
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String name, ingredient, cuisine, procedure, img, intro;
		
		        
		        // Get the text from the GUI components
		        name = txt_name_dish.getText();
		        ingredient = txt_ingredients.getText();
		        cuisine = txt_cuisine.getText();
		        procedure = txt_cook_procedure.getText();
		        img = txt_img.getText();
		        intro = txt_introduction.getText();
		        PreparedStatement pst = null;
		        
		        try {
		            // Create a prepared statement for the INSERT query
		            pst = con.prepareStatement("INSERT INTO own_recipe (dish_image, dish_name, dish_ingredient, dish_cuisine, dish_procedure, dish_introduction) VALUES (?,?, ?, ?, ?, ?)");
		            pst.setString(1, img);
		            pst.setString(2, name);
		            pst.setString(3, ingredient);
		            pst.setString(4, cuisine);
		            pst.setString(5, procedure);
		            pst.setString(6, intro);
		            
		            // Execute the INSERT query
		            pst.executeUpdate();
		            
		            JOptionPane.showMessageDialog(null, "Recipe Added!!");
		            
		            // Clear the text fields and text areas after adding the recipe
		            txt_name_dish.setText("");
		            txt_ingredients.setText("");
		            txt_cuisine.setText("");
		            txt_cook_procedure.setText("");
		            txt_introduction.setText("");
		        } catch (SQLException ex) {
		            ex.printStackTrace();
		        } finally {
		            // Close the prepared statement
		            try {
		                if (pst != null) {
		                    pst.close();
		                }
		            } catch (SQLException ex) {
		                ex.printStackTrace();
		            }
		        }
			}
		});
		btnNewButton_1.setBounds(870, 26, 65, 55);
		frame.getContentPane().add(btnNewButton_1);
		
		JLabel lblAddRecipeOf = new JLabel("Add recipe of your");
		lblAddRecipeOf.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblAddRecipeOf.setBounds(85, 38, 163, 30);
		frame.getContentPane().add(lblAddRecipeOf);
		
		JLabel lblOwn = new JLabel("own");
		lblOwn.setForeground(new Color(255, 128, 0));
		lblOwn.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblOwn.setBounds(254, 38, 37, 30);
		frame.getContentPane().add(lblOwn);
		
		JLabel lblAddRecipeOf_1 = new JLabel("!");
		lblAddRecipeOf_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblAddRecipeOf_1.setBounds(291, 38, 16, 30);
		frame.getContentPane().add(lblAddRecipeOf_1);
		
		
		
		JPanel panel = new JPanel();
		panel.setForeground(Color.LIGHT_GRAY);
		panel.setBorder(new LineBorder(new Color(0, 0, 0)));
		panel.setBounds(85, 92, 781, 444);
		frame.getContentPane().add(panel);
		panel.setLayout(null);
		
		Img_recipe = new JLabel("");
		Img_recipe.setBackground(Color.GRAY);
		Img_recipe.setOpaque(true);
		Img_recipe.setBounds(25, 71, 292, 161);
		panel.add(Img_recipe);
		
		JButton btnNewButton_2 = new JButton("Browse \r\n");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				 JFileChooser fileChooser = new JFileChooser();
			        
			        // Set file filter to display only PNG, JPG, and JPEG files
			        FileNameExtensionFilter filter = new FileNameExtensionFilter("Image Files", "png", "jpg", "jpeg");
			        fileChooser.setFileFilter(filter);
			        
			        // Show the file chooser dialog
			        int returnValue = fileChooser.showOpenDialog(null);
			        
			        // Check if a file is selected
			        if (returnValue == JFileChooser.APPROVE_OPTION) {
			            // Get the selected file
			            File selectedFile = fileChooser.getSelectedFile();
			            
			            // Get the absolute path of the selected file
			            String imagePath = selectedFile.getAbsolutePath();
			            
			            // Display the image in Img_recipe JLabel
			            ImageIcon icon = new ImageIcon(imagePath);
			            Image img = icon.getImage().getScaledInstance(Img_recipe.getWidth(), Img_recipe.getHeight(), Image.SCALE_SMOOTH);
			            Img_recipe.setIcon(new ImageIcon(img));
			            
			            // Set the path in txt_img JTextField
			            txt_img.setText(imagePath);
					
				}
			}
		});
		btnNewButton_2.setBounds(10, 29, 110, 31);
		panel.add(btnNewButton_2);
		
		
		txt_img = new JTextField();
		txt_img.setEditable(false);
		txt_img.setBounds(124, 29, 205, 31);
		panel.add(txt_img);
		txt_img.setColumns(10);
		
		txt_name_dish = new JTextField();
		txt_name_dish.setForeground(Color.BLACK);
		txt_name_dish.setFont(new Font("Tahoma", Font.PLAIN, 15));
		txt_name_dish.setColumns(10);
		txt_name_dish.setBounds(335, 46, 436, 41);
		panel.add(txt_name_dish);
		
		txt_cuisine = new JTextField();
		txt_cuisine.setForeground(Color.BLACK);
		txt_cuisine.setFont(new Font("Tahoma", Font.PLAIN, 15));
		txt_cuisine.setColumns(10);
		txt_cuisine.setBounds(335, 204, 436, 41);
		panel.add(txt_cuisine);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(335, 122, 436, 56);
		panel.add(scrollPane);
		
		txt_ingredients = new JTextArea();
		scrollPane.setViewportView(txt_ingredients);
		txt_ingredients.setForeground(Color.BLACK);
		txt_ingredients.setFont(new Font("Tahoma", Font.PLAIN, 14));
		
		JLabel lblNewLabel = new JLabel("Name of dish\r\n");
		lblNewLabel.setForeground(Color.GRAY);
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 19));
		lblNewLabel.setBounds(337, 16, 112, 31);
		panel.add(lblNewLabel);
		
		JLabel lblIngredients = new JLabel("Ingredients ");
		lblIngredients.setForeground(Color.GRAY);
		lblIngredients.setFont(new Font("Tahoma", Font.PLAIN, 19));
		lblIngredients.setBounds(337, 91, 112, 31);
		panel.add(lblIngredients);
		
		JLabel lblCuisine = new JLabel("Cuisine \r\n");
		lblCuisine.setForeground(Color.GRAY);
		lblCuisine.setFont(new Font("Tahoma", Font.PLAIN, 19));
		lblCuisine.setBounds(335, 174, 112, 31);
		panel.add(lblCuisine);
		
		JLabel lblNewLabel_1 = new JLabel("Add an image\r\n\r\n");
		lblNewLabel_1.setForeground(Color.GRAY);
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 19));
		lblNewLabel_1.setBounds(124, 0, 117, 25);
		panel.add(lblNewLabel_1);
		
		JLabel lblNewLabel_1_1 = new JLabel("Cooking procedure \r\n\r\n\r\n");
		lblNewLabel_1_1.setForeground(Color.GRAY);
		lblNewLabel_1_1.setFont(new Font("Tahoma", Font.PLAIN, 19));
		lblNewLabel_1_1.setBounds(10, 245, 165, 25);
		panel.add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_1_1_1 = new JLabel("Dish introduction");
		lblNewLabel_1_1_1.setForeground(Color.GRAY);
		lblNewLabel_1_1_1.setFont(new Font("Tahoma", Font.PLAIN, 19));
		lblNewLabel_1_1_1.setBounds(400, 245, 165, 25);
		panel.add(lblNewLabel_1_1_1);
		
		JScrollPane scrollPane_1 = new JScrollPane();
		scrollPane_1.setBounds(400, 272, 371, 161);
		panel.add(scrollPane_1);
		
		txt_introduction = new JTextArea();
		scrollPane_1.setViewportView(txt_introduction);
		txt_introduction.setLineWrap(true);
		txt_introduction.setForeground(Color.BLACK);
		txt_introduction.setFont(new Font("Tahoma", Font.PLAIN, 14));
		
		JScrollPane scrollPane_2 = new JScrollPane();
		scrollPane_2.setBounds(10, 272, 371, 161);
		panel.add(scrollPane_2);
		
		txt_cook_procedure = new JTextArea();
		txt_cook_procedure.setLineWrap(true);
		scrollPane_2.setViewportView(txt_cook_procedure);
		txt_cook_procedure.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txt_cook_procedure.setForeground(new Color(0, 0, 0));
	}
}
