package tamagotchi;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import javax.swing.JButton;
import java.awt.GridLayout;
import java.awt.FlowLayout;
import java.awt.Dimension;
import java.awt.CardLayout;
import com.jgoodies.forms.layout.FormLayout;
import com.jgoodies.forms.layout.ColumnSpec;
import com.jgoodies.forms.layout.RowSpec;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.border.LineBorder;
import java.awt.Color;
import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.ImageIcon;

public class TamagotchiGUI extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JPanel tamaDisplay;
	private JPanel topRow;
	private JButton feedButton;
	private JButton schoolButton;
	private JButton playButton;
	private JPanel bottomRow;
	private JButton shopButton;
	private JButton mailButton;
	private JButton medicineButton;
	private JPanel rightColumn;
	private JButton loadButton;
	private JButton statsButton;
	private JButton saveButton;
	private JLabel nameLabel;
	private JLabel picture;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					TamagotchiGUI frame = new TamagotchiGUI();
					frame.setVisible(true);
					frame.setResizable(false);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public TamagotchiGUI() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 500, 500);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		contentPane.setBackground(new Color(255, 222, 232));
		
		tamaDisplay();
		contentPane.add(tamaDisplay, BorderLayout.CENTER);
		tamaDisplay.setLayout(new BorderLayout(0, 0));
		
		nameLabel();
		tamaDisplay.add(nameLabel, BorderLayout.NORTH);
		
		picture();
		tamaDisplay.add(picture, BorderLayout.CENTER);
		
		createTopRow();
		contentPane.add(topRow, BorderLayout.NORTH);
		
		feedButton();
		topRow.setLayout(null);
		topRow.add(feedButton);
		
		schoolButton();
		topRow.add(schoolButton);
		
		playButton();
		topRow.add(playButton);
		
		createBottomRow();
		contentPane.add(bottomRow, BorderLayout.SOUTH);
		bottomRow.setLayout(null);
		
		shopButton();
		bottomRow.add(shopButton);
		
		mailButton();
		bottomRow.add(mailButton);
		
		medicineButton();
		bottomRow.add(medicineButton);
		
		createRightColumn();
		contentPane.add(rightColumn, BorderLayout.EAST);
		rightColumn.setLayout(new GridLayout(0, 1, 0, 0));
		
		statsButton();
		rightColumn.add(statsButton);
		
		saveButton();
		rightColumn.add(saveButton);
		
		loadButton();
		rightColumn.add(loadButton);

	}

	private void picture() {
		picture = new JLabel("");
		picture.setPreferredSize(new Dimension(100, 50));
		picture.setIcon(new ImageIcon(TamagotchiGUI.class.getResource("/resources/cat1.png")));
	}

	private void nameLabel() {
		nameLabel = new JLabel("Name of Pet");
		nameLabel.setHorizontalAlignment(SwingConstants.CENTER);
		nameLabel.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 22));
	}

	private void tamaDisplay() {
		tamaDisplay = new JPanel();
		tamaDisplay.setBackground(new Color(255, 250, 232));
	}

	private void playButton() {
		playButton = new JButton("Play");
		playButton.setBorder(new LineBorder(new Color(253, 185, 217), 8, true));
		playButton.setBackground(new Color(255, 248, 199));
		playButton.setPreferredSize(new Dimension(50, 40));
		playButton.setBounds(0, 0, 100, 100);
	}

	private void schoolButton() {
		schoolButton = new JButton("School");
		schoolButton.setBorder(new LineBorder(new Color(253, 185, 217), 8, true));
		schoolButton.setBackground(new Color(255, 248, 199));
		schoolButton.setBounds(139, 0, 100, 100);
	}

	private void feedButton() {
		feedButton = new JButton("Feed");
		feedButton.setBorder(new LineBorder(new Color(253, 185, 217), 8, true));
		feedButton.setBackground(new Color(255, 248, 199));
		feedButton.setBounds(278, 0, 100, 100);

	}

	private void loadButton() {
		loadButton = new JButton("Load");
		loadButton.setBackground(new Color(181, 227, 235));
	}

	private void saveButton() {
		saveButton = new JButton("Save");
		saveButton.setBackground(new Color(181, 227, 235));
	}

	private void statsButton() {
		statsButton = new JButton("Stats");
		statsButton.setBackground(new Color(181, 227, 235));
	}

	private void medicineButton() {
		medicineButton = new JButton("Medicine");
		medicineButton.setBorder(new LineBorder(new Color(253, 185, 217), 8, true));
		medicineButton.setBackground(new Color(255, 248, 199));
		medicineButton.setBounds(278, 0, 100, 100);
	}

	private void mailButton() {
		mailButton = new JButton("Mail");
		mailButton.setBorder(new LineBorder(new Color(253, 185, 217), 8, true));
		mailButton.setBackground(new Color(255, 248, 199));
		mailButton.setBounds(139, 0, 100, 100);
	}

	private void shopButton() {
		shopButton = new JButton("Shop");
		shopButton.setBorder(new LineBorder(new Color(253, 185, 217), 8, true));
		shopButton.setBackground(new Color(255, 248, 199));
		shopButton.setPreferredSize(new Dimension(50, 40));
		shopButton.setBounds(0, 0, 100, 100);
	}

	private void createBottomRow() {
		bottomRow = new JPanel();
		bottomRow.setPreferredSize(new Dimension(0, 100));
		bottomRow.setBackground(new Color(255, 222, 232));
	}

	private void createTopRow() {
		topRow = new JPanel();
		topRow.setPreferredSize(new Dimension(0, 100));
		topRow.setBackground(new Color(255, 222, 232));
	}
	
	private void createRightColumn() {
		rightColumn = new JPanel();
		rightColumn.setPreferredSize(new Dimension(100, 10));
		rightColumn.setSize(new Dimension(0, 20));
		rightColumn.setBackground(new Color(255, 222, 232));
	}
}
