package package1;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JTextField;
import java.awt.BorderLayout;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.Image;
import java.awt.Color;
import javax.swing.SwingConstants;

public class HomeScreen {

	JFrame frame;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					HomeScreen window = new HomeScreen();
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
	public HomeScreen() {
		initialize();
		
		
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
		
		JLabel lblNewLabel = new JLabel("Taste various ");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel.setBounds(99, 98, 124, 30);
		frame.getContentPane().add(lblNewLabel);
		
		JLabel lblDishes = new JLabel("dishes");
		lblDishes.setForeground(new Color(255, 128, 0));
		lblDishes.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblDishes.setBounds(225, 98, 55, 30);
		frame.getContentPane().add(lblDishes);
		
		JLabel lblFromAroundThe = new JLabel("from around the");
		lblFromAroundThe.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblFromAroundThe.setBounds(286, 98, 145, 30);
		frame.getContentPane().add(lblFromAroundThe);
		
		JLabel lblNewLabel_1 = new JLabel("world");
		lblNewLabel_1.setForeground(new Color(255, 128, 0));
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1.setBounds(434, 104, 55, 19);
		frame.getContentPane().add(lblNewLabel_1);
		
		JButton btnNewButton_2 = new JButton("Chinese Cuisine");
		btnNewButton_2.setForeground(Color.WHITE);
		btnNewButton_2.setIcon(resizeImageIcon("C:\\Design\\chinese_cuisine.jpg", 370, 200)); // Resize and set icon for the button
		btnNewButton_2.setFont(new Font("Tahoma", Font.BOLD, 23));
		btnNewButton_2.setHorizontalTextPosition(SwingConstants.CENTER); 
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Chinese yor = new Chinese();
				yor.frame.setVisible(true);
				frame.dispose();
			}
		});
		btnNewButton_2.setBounds(99, 138, 370, 200);
		frame.getContentPane().add(btnNewButton_2);
		
		JButton btnNewButton_2_1 = new JButton("Indonesian Cuisine");
		btnNewButton_2_1.setForeground(Color.WHITE);
		btnNewButton_2_1.setIcon(resizeImageIcon("C:\\Design\\indo.jpg", 370, 200));
		btnNewButton_2_1.setFont(new Font("Tahoma", Font.BOLD, 23));
		btnNewButton_2_1.setHorizontalTextPosition(SwingConstants.CENTER); 
		btnNewButton_2_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Indonesian yor = new Indonesian();
				yor.frame.setVisible(true);
				frame.dispose();
				
			}
		});
		btnNewButton_2_1.setBounds(477, 138, 370, 200);
		frame.getContentPane().add(btnNewButton_2_1);
		
		JButton btnNewButton_2_1_1 = new JButton("Western Cuisine");
		btnNewButton_2_1_1.setForeground(new Color(255, 255, 255));
		btnNewButton_2_1_1.setIcon(resizeImageIcon("C:\\Design\\steak.jpg", 370, 200));
		btnNewButton_2_1_1.setHorizontalTextPosition(SwingConstants.CENTER); 
		btnNewButton_2_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Western yor = new Western();
				yor.frame.setVisible(true);
				frame.dispose();
				
			}
		});
		btnNewButton_2_1_1.setFont(new Font("Tahoma", Font.BOLD, 23));
		btnNewButton_2_1_1.setBounds(99, 348, 370, 200);
		frame.getContentPane().add(btnNewButton_2_1_1);
		
		JButton btnNewButton_2_1_2 = new JButton("Filipino Cuisine");
		btnNewButton_2_1_2.setForeground(new Color(255, 255, 255));
		btnNewButton_2_1_2.setIcon(resizeImageIcon("C:\\Design\\FILIPINO.jpg", 370, 200));
		btnNewButton_2_1_2.setHorizontalTextPosition(SwingConstants.CENTER); 
		btnNewButton_2_1_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Filipino yor = new Filipino();
				yor.frame.setVisible(true);
				frame.dispose();
				
			}
		});
		btnNewButton_2_1_2.setFont(new Font("Tahoma", Font.BOLD, 23));
		btnNewButton_2_1_2.setBounds(477, 348, 370, 200);
		frame.getContentPane().add(btnNewButton_2_1_2);
		
		JButton btnNewButton_1 = new JButton("Type Something Here...\r\n");
		btnNewButton_1.setForeground(new Color(192, 192, 192));
		btnNewButton_1.setHorizontalAlignment(SwingConstants.LEFT);
		btnNewButton_1.setFont(new Font("Tahoma", Font.PLAIN, 21));
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Onclicksearch search = new Onclicksearch();
				search.frame.setVisible(true);
				frame.dispose();
			}
		});
		btnNewButton_1.setBackground(Color.WHITE);
		btnNewButton_1.setBounds(99, 30, 748, 48);
		frame.getContentPane().add(btnNewButton_1);
	}
}
