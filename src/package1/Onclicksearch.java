package package1;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JLabel;
import javax.swing.JTextArea;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;

import javax.swing.SwingConstants;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.awt.event.ActionEvent;

public class Onclicksearch {

	JFrame frame;
	private JTextField textField;
	private final JPanel panel_1 = new JPanel();
	

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Onclicksearch window = new Onclicksearch();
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
	public Onclicksearch() {
		initialize();
	}
	
	// Resize method
			private ImageIcon resizeImageIcon(String imagePath, int width, int height) {
			    ImageIcon icon = new ImageIcon(imagePath); // Load the original image
			    Image img = icon.getImage(); // Get the image
			    Image resizedImg = img.getScaledInstance(width, height, Image.SCALE_SMOOTH); // Scale the image to fit the button size
			    return new ImageIcon(resizedImg); // Return the resized image icon
			}
			
			  private void fetchDataAndPopulatePanel() {
				  
				  String searchQuery = textField.getText().trim();
			        try {
			            Class.forName("com.mysql.cj.jdbc.Driver");
			            Connection con = DriverManager.getConnection("jdbc:mysql://localhost/recipe_app", "root", "");
			            PreparedStatement statement = con.prepareStatement("SELECT * FROM recipes WHERE  name LIKE ?");
			            
			            statement.setString(1, "%" + searchQuery + "%");
			            ResultSet rs = statement.executeQuery();
			            int yOffset = 0;
			            
			            panel_1.removeAll();
			            while (rs.next()) {
			                JPanel recipe = new JPanel();
			                recipe.setBounds(10, 11 + yOffset, 757, 207);     
			                panel_1.add(recipe);
			                recipe.setLayout(null);
			                
			                // Fetch data from the ResultSet
			                String id = rs.getString("id");
			                String imagePath = rs.getString("img");
			                String dishName = rs.getString("name");
			                String dishInfo = rs.getString("introduction");
			                String dishType = rs.getString("cuisine");

			                // Create and configure JLabel for image
			                JLabel img_recipe = new JLabel();
			                ImageIcon imageIcon = new ImageIcon(imagePath);
			                Image image = imageIcon.getImage().getScaledInstance(251, 191, Image.SCALE_SMOOTH);
			                img_recipe.setIcon(new ImageIcon(image));

			                img_recipe.setBounds(0, 5, 251, 191);
			                recipe.add(img_recipe);

			                // Create and configure JTextArea for dish info
			                JTextArea info_dish = new JTextArea();
			                info_dish.setBackground(new Color(192, 192, 192));
			                info_dish.setBounds(261, 37, 474, 105);
			                info_dish.setFont(new Font("Tahoma", Font.PLAIN, 14));
			                info_dish.setOpaque(false);
			                info_dish.setText(dishInfo);
			                info_dish.setLineWrap(true);
			                info_dish.setEditable(false);
			                recipe.add(info_dish);

			                // Create and configure JLabel for dish name
			                JLabel Name_dish = new JLabel(dishName);
			                Name_dish.setFont(new Font("Tahoma", Font.BOLD, 14));
			                Name_dish.setBounds(261, 11, 182, 28);
			                recipe.add(Name_dish);

			                // Create and configure JLabel for dish type
			                JLabel Type_of_dish = new JLabel(dishType);
			                Type_of_dish.setForeground(new Color(255, 255, 255));
			                Type_of_dish.setBackground(new Color(255, 128, 64));
			                Type_of_dish.setFont(new Font("Tahoma", Font.BOLD, 13));
			                Type_of_dish.setBounds(603, 155, 132, 30);
			                Type_of_dish.setOpaque(true);
			                Type_of_dish.setHorizontalAlignment(SwingConstants.CENTER);
			                recipe.add(Type_of_dish);

			                // Create and configure JButton
			                JButton btnNewButton_2 = new JButton("");
			                btnNewButton_2.setBackground(Color.WHITE);
			                btnNewButton_2.setOpaque(false);
			                btnNewButton_2.setForeground(new Color(255, 255, 255));
			                btnNewButton_2.addActionListener(e -> {
			                    
			                    String recipeId = id; 
			                    FromSearchrecipe ocr = new FromSearchrecipe(recipeId); 
			                    ocr.frame.setVisible(true);
			                    frame.dispose();
			                });
			                btnNewButton_2.setBounds(0, 5, 747, 191);
			                recipe.add(btnNewButton_2);
			                yOffset += 220;
			                panel_1.setPreferredSize(new Dimension(757, yOffset));
			                
			            }
			            con.close();
			        } catch (ClassNotFoundException | SQLException ex) {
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
		btnNewButton.setBackground(new Color(255, 255, 255));
		btnNewButton.setIcon(resizeImageIcon("C:\\Design\\addrecipe.png", 65, 55)); // Resize and set icon for the button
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
		btnNewButton_1.setBackground(new Color(255, 255, 255));
		btnNewButton_1.setIcon(resizeImageIcon("C:\\Design\\back.png", 65, 55)); // Resize and set icon for the button
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				HomeScreen hs = new HomeScreen();
				hs.frame.setVisible(true);
				frame.dispose();
			}
		});
		btnNewButton_1.setBounds(870, 26, 65, 55);
		frame.getContentPane().add(btnNewButton_1);
		
		textField = new JTextField();
		textField.setColumns(10);
		textField.setBounds(99, 30, 644, 48);
		frame.getContentPane().add(textField);
		
		JButton btnNewButton_1_1 = new JButton("Search");
		btnNewButton_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
		        
		        fetchDataAndPopulatePanel();

			}
		});
		btnNewButton_1_1.setForeground(Color.WHITE);
		btnNewButton_1_1.setBackground(new Color(255, 128, 0));
		btnNewButton_1_1.setFont(new Font("Tahoma", Font.PLAIN, 18));
		btnNewButton_1_1.setBounds(753, 31, 89, 44);
		frame.getContentPane().add(btnNewButton_1_1);
		
		JLabel lblYouSearchFor = new JLabel("You search for\r\n");
		lblYouSearchFor.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblYouSearchFor.setBounds(99, 98, 135, 30);
		frame.getContentPane().add(lblYouSearchFor);
		
		JLabel lblDishes = new JLabel("dishes");
		lblDishes.setForeground(new Color(255, 128, 0));
		lblDishes.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblDishes.setBounds(234, 98, 55, 30);
		frame.getContentPane().add(lblDishes);
		
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(85, 133, 775, 425);
		frame.getContentPane().add(scrollPane);
		scrollPane.setColumnHeaderView(panel_1);
		panel_1.setLayout(null);
	    scrollPane.setViewportView(panel_1);

		
		
		
		fetchDataAndPopulatePanel();
	}
}
