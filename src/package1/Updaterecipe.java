package package1;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.LineBorder;
import javax.swing.filechooser.FileNameExtensionFilter;

import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JTextField;
import java.awt.Font;
import java.awt.Image;

import javax.swing.JScrollPane;
import java.awt.event.ActionListener;
import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.awt.event.ActionEvent;
import javax.swing.JTextArea;

public class Updaterecipe {

	JFrame frame;
	private String recipeId;
	private JTextField path;
	private JTextField name;
	private JTextField cuisine;
	private JTextArea ingredients;
	private JTextArea intro;
	private JTextArea process;
	private JLabel Img_recipe;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					String recipeId = "your_recipe_id";
					Updaterecipe window = new Updaterecipe(recipeId);
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	// Resize method
	private ImageIcon resizeImageIcon(String imagePath, int width, int height) {
	    ImageIcon icon = new ImageIcon(imagePath); // Load the original image
	    Image img = icon.getImage(); // Get the image
	    Image resizedImg = img.getScaledInstance(width, height, Image.SCALE_SMOOTH); // Scale the image to fit the button size
	    return new ImageIcon(resizedImg); // Return the resized image icon
	}
	
	/**
	 * Create the application.
	 * @param recipeId2 
	 */
	public Updaterecipe(String recipeId2) {
		this.recipeId = recipeId2; // Set the recipeId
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
	            
	            if (resultSet.next()) {
	            	String recipeimg = resultSet.getString("dish_image");
                    String recipeName = resultSet.getString("dish_name");
                    String recipeingredient = resultSet.getString("dish_ingredient");
                    String recipecuisine = resultSet.getString("dish_cuisine");
                    String recipeprocedure = resultSet.getString("dish_procedure");
                    String description = resultSet.getString("dish_introduction");
	                // Fetch other details as needed

	                
                    this.name.setText(recipeName);
                    this.cuisine.setText(recipecuisine);
                    this.ingredients.setText(recipeingredient);
                    this.intro.setText(description);
                    this.process.setText(recipeprocedure);
                    this.path.setText(recipeimg);
	              
                    ImageIcon icon = new ImageIcon(recipeimg);
                    Image image = icon.getImage();
                    Image newImg = image.getScaledInstance(292, 161, Image.SCALE_SMOOTH);
                    ImageIcon newIcon = new ImageIcon(newImg);
                    this.Img_recipe.setIcon(newIcon);
	            } else {
	                System.out.println("No recipe found for ID: " + this.recipeId);
	            }

	            // Check if the result set has at least one row
	            	              
	        } catch (ClassNotFoundException ex) {
	            ex.printStackTrace();
	        } catch (SQLException ex) {
	            ex.printStackTrace();
	        }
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
		btnNewButton.setIcon(resizeImageIcon("C:\\Design\\back.png", 65, 55)); // Resize and set icon for the button
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
                Your_own_recipes yor = new Your_own_recipes();
                yor.frame.setVisible(true);
                frame.dispose();
				
			}
		});
		btnNewButton.setBackground(Color.WHITE);
		btnNewButton.setBounds(10, 26, 65, 55);
		frame.getContentPane().add(btnNewButton);
		
		JButton updatebtn = new JButton("");
		updatebtn.setIcon(resizeImageIcon("C:\\Design\\update.png", 65, 55)); // Resize and set icon for the button
		updatebtn.addActionListener(new ActionListener() {
	            public void actionPerformed(ActionEvent e) {
	                // Get updated values from text fields and text areas
	                String updatedName = name.getText();
	                String updatedCuisine = cuisine.getText();
	                String updatedIngredients = ingredients.getText();
	                String updatedIntro = intro.getText();
	                String updatedProcess = process.getText();
	                String updatedImagePath = path.getText();

	                try {
	                    Class.forName("com.mysql.cj.jdbc.Driver");
	                    Connection con = DriverManager.getConnection("jdbc:mysql://localhost/recipe_app", "root", "");

	                    String query = "UPDATE own_recipe SET dish_image = ?, dish_name = ?, dish_ingredient = ?, dish_cuisine = ?, dish_procedure = ?,  dish_introduction = ?   WHERE id = ?";
	                    PreparedStatement statement = con.prepareStatement(query);
	                    
	                    statement.setString(7, recipeId);
	                    
	                    statement.setString(1, updatedImagePath);
	                    statement.setString(2, updatedName);
	                    statement.setString(3, updatedIngredients);
	                    statement.setString(4, updatedCuisine);
	                    statement.setString(5, updatedProcess);
	                    statement.setString(6, updatedIntro);
	                    
	                    
	                   

	                    int rowsUpdated = statement.executeUpdate();

	                    if (rowsUpdated > 0) {
	                    	 JOptionPane.showMessageDialog(frame, "Recipe updated successfully.");
	                         frame.dispose();
	                         
	                         String update = recipeId; 
	                         OnclickRecipe ocr = new OnclickRecipe(update); 
	                         ocr.frame.setVisible(true);                    
	                         } else {
	                        System.out.println("Failed to update recipe.");
	                    }

	                    con.close();
	                } catch (ClassNotFoundException | SQLException ex) {
	                    ex.printStackTrace();
	                }
	            }
	        });		updatebtn.setBackground(Color.WHITE);
		updatebtn.setBounds(870, 26, 65, 55);
		frame.getContentPane().add(updatebtn);
		
		JLabel lblUpdate = new JLabel("Update");
		lblUpdate.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblUpdate.setBounds(85, 37, 65, 30);
		frame.getContentPane().add(lblUpdate);
		
		JLabel lblRecipe = new JLabel("Recipe");
		lblRecipe.setForeground(new Color(255, 128, 0));
		lblRecipe.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblRecipe.setBounds(153, 37, 65, 30);
		frame.getContentPane().add(lblRecipe);
		
		JPanel panel = new JPanel();
		panel.setLayout(null);
		panel.setForeground(Color.LIGHT_GRAY);
		panel.setBorder(new LineBorder(new Color(0, 0, 0)));
		panel.setBounds(85, 92, 781, 444);
		frame.getContentPane().add(panel);
		
		Img_recipe = new JLabel("");
		Img_recipe.setOpaque(true);
		Img_recipe.setBackground(Color.GRAY);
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
			            path.setText(imagePath);
					
				}
			}
		});		btnNewButton_2.setBounds(10, 29, 110, 31);
		panel.add(btnNewButton_2);
		
		path = new JTextField();
		path.setEditable(false);
		path.setColumns(10);
		path.setBounds(124, 29, 205, 31);
		panel.add(path);
		
		name = new JTextField();
		name.setForeground(Color.BLACK);
		name.setFont(new Font("Tahoma", Font.PLAIN, 15));
		name.setColumns(10);
		name.setBounds(335, 46, 436, 41);
		panel.add(name);
		
		cuisine = new JTextField();
		cuisine.setForeground(Color.BLACK);
		cuisine.setFont(new Font("Tahoma", Font.PLAIN, 15));
		cuisine.setColumns(10);
		cuisine.setBounds(335, 204, 436, 41);
		panel.add(cuisine);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(335, 122, 436, 56);
		panel.add(scrollPane);
		
		ingredients = new JTextArea();
		ingredients.setLineWrap(true);
		scrollPane.setViewportView(ingredients);
		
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
		
		intro = new JTextArea();
		intro.setLineWrap(true);
		scrollPane_1.setViewportView(intro);
		
		JScrollPane scrollPane_2 = new JScrollPane();
		scrollPane_2.setBounds(10, 272, 371, 161);
		panel.add(scrollPane_2);
		
		process = new JTextArea();
		process.setLineWrap(true);
		scrollPane_2.setViewportView(process);
	}
}
