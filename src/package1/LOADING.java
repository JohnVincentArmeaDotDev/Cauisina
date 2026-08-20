package package1;

import java.awt.EventQueue;
import java.awt.Image;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.ImageIcon;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;

public class LOADING {

	private JFrame frame;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					LOADING window = new LOADING();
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
	public LOADING() {
        initialize();
        
        java.util.Timer timer = new java.util.Timer();
        timer.schedule(new java.util.TimerTask() {
            @Override
            public void run() {
                frame.dispose(); 
                
                HomeScreen homeScreen = new HomeScreen();
                homeScreen.frame.setVisible(true);
            }
        }, 5000); 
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
		frame.getContentPane().setBackground(new Color(255, 255, 255));
		frame.setBounds(100, 100, 959, 618);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(resizeImageIcon("C:\\Design\\logo.png", 289, 267)); // Resize and set icon for the button
		lblNewLabel.setBounds(329, 98, 289, 267);
		frame.getContentPane().add(lblNewLabel);
		
		JLabel lblI = new JLabel("Cuisina");
		lblI.setHorizontalAlignment(SwingConstants.CENTER);
		lblI.setFont(new Font("Wide Latin", Font.BOLD, 56));
		lblI.setBounds(0, 396, 945, 81);
		frame.getContentPane().add(lblI);
		
		
	}
}
