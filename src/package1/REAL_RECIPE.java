package package1;

import java.awt.EventQueue;
import java.awt.Image;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.JTextArea;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFileChooser;

import java.awt.event.ActionListener;
import java.io.File;
import java.awt.event.ActionEvent;

public class REAL_RECIPE {

	private JFrame frame;
	private JTextField name;
	private JTextField img;
	private Connection con; // Database connection variable
	private JTextField cuisine;
	private JTextArea steps;
	private JTextArea intro;
	private JButton browse;
	private JTextArea ingredients;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					REAL_RECIPE window = new REAL_RECIPE();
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
	public REAL_RECIPE() {
		initialize();
		establishConnection();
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


	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 654, 685);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		name = new JTextField();
		name.setBounds(10, 26, 346, 39);
		frame.getContentPane().add(name);
		name.setColumns(10);
		
		img = new JTextField();
		img.setColumns(10);
		img.setBounds(10, 76, 346, 39);
		frame.getContentPane().add(img);
		
		cuisine = new JTextField();
		cuisine.setText("Western");
		cuisine.setColumns(10);
		cuisine.setBounds(10, 176, 346, 39);
		frame.getContentPane().add(cuisine);
		
		steps = new JTextArea();
		steps.setBounds(10, 226, 346, 296);
		frame.getContentPane().add(steps);
		
		intro = new JTextArea();
		intro.setBounds(10, 532, 346, 57);
		frame.getContentPane().add(intro);
		
		JLabel lblNewLabel = new JLabel("name");
		lblNewLabel.setBounds(385, 32, 212, 27);
		frame.getContentPane().add(lblNewLabel);
		
		JLabel lblImgpath = new JLabel("img_path");
		lblImgpath.setBounds(407, 82, 55, 27);
		frame.getContentPane().add(lblImgpath);
		
		JLabel lblIngredients = new JLabel("ingredients ");
		lblIngredients.setBounds(385, 138, 212, 27);
		frame.getContentPane().add(lblIngredients);
		
		JLabel lblCuisine = new JLabel("cuisine");
		lblCuisine.setBounds(385, 176, 212, 27);
		frame.getContentPane().add(lblCuisine);
		
		JLabel lblSteps = new JLabel("steps");
		lblSteps.setBounds(396, 252, 212, 27);
		frame.getContentPane().add(lblSteps);
		
		JLabel lblIntroduction = new JLabel("introduction");
		lblIntroduction.setBounds(407, 545, 212, 27);
		frame.getContentPane().add(lblIntroduction);
		
		JButton add = new JButton("New button");
		add.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String names, ingredient, cuisines, procedures, imgs, intros;
		
		        
		        // Get the text from the GUI components
				names = name.getText();
				ingredient = ingredients.getText();
				cuisines = cuisine.getText();
				procedures = steps.getText();
		        imgs = img.getText();
		        intros = intro.getText();
		        PreparedStatement pst = null;
		        
		        try {
		            // Create a prepared statement for the INSERT query
		            pst = con.prepareStatement("INSERT INTO recipes (name, img, ingredients, cuisine, step, introduction) VALUES (?,?, ?, ?, ?, ?)");
		            pst.setString(1, names);
		            pst.setString(2, imgs);
		            pst.setString(3, ingredient);
		            pst.setString(4, cuisines);
		            pst.setString(5, procedures);
		            pst.setString(6, intros);
		            
		            // Execute the INSERT query
		            pst.executeUpdate();
		            
		            // Clear the text fields and text areas after adding the recipe
		            name.setText("");
		            img.setText("");
		            ingredients.setText("");
		            steps.setText("");
		            intro.setText("");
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

		add.setBounds(10, 593, 219, 44);
		frame.getContentPane().add(add);
		
		browse = new JButton("browse");
		browse.addActionListener(new ActionListener() {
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
			          
			            
			            // Set the path in txt_img JTextField
			            img.setText(imagePath);
					
				}
			}
		});
		browse.setBounds(462, 73, 157, 44);
		frame.getContentPane().add(browse);
		
		ingredients = new JTextArea();
		ingredients.setBounds(10, 121, 346, 44);
		frame.getContentPane().add(ingredients);
	}
}
