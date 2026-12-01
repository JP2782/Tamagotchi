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
import javax.swing.JLabel;
import javax.swing.border.LineBorder;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import javax.swing.SwingConstants;
import javax.swing.ImageIcon;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class TamagotchiGUI extends JFrame {

	private static final long serialVersionUID = 1L;
	CardLayout cardLayout = new CardLayout(0,0);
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
	private JPanel homeScreen;
	private JPanel shopScreen;
	private JLabel shopLabel;
	private JPanel productPanel;
	private JPanel moneyPanel;
	private JPanel skateboardPanel;
	private JPanel bowPanel;
	private JPanel headphonesPanel;
	private JLabel headphonesLabel;
	private JLabel bowLabel;
	private JLabel skateboardLabel;
	private JLabel moneyLabel;
	private JLabel bowIcon;
	private JLabel headphonesIcon;
	private JLabel skateboardIcon;
	private JLabel bowInfo;
	private JButton bowBuy;
	private JButton headphonesBuy;
	private JButton skateboardBuy;
	private JLabel headphonesInfo;
	private JLabel skateboardInfo;
	private JButton shopBackButton;
	private JPanel foodScreen;
	private JButton shopReturnButton;
	private JLabel foodLabel;
	private JPanel foodsPanel;
	private JPanel cake;
	private JPanel bread;
	private JPanel pizza;
	private JLabel cakeLabel;
	private JLabel breadLabel;
	private JLabel pizzaLabel;
	private JLabel cakeImage;
	private JLabel breadImage;
	private JLabel pizzaImage;
	private JButton buyCake;
	private JButton buyBread;
	private JButton buyPizza;
	private JButton button;
	private JButton foodReturnButton;
	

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
		contentPane.setBackground(new Color(255, 222, 232));
		contentPane.setLayout(cardLayout);
		
		
		homeScreen = new JPanel();	
		contentPane.add(homeScreen, "HOME");
		homeScreen.setLayout(new BorderLayout(0, 0));
		
		createHomeScreen();

		shopScreen = new JPanel();
		contentPane.add(shopScreen, "shopScreen");
		shopScreen.setBorder(new EmptyBorder(5, 5, 5, 5));
		shopScreen.setLayout(new BorderLayout(0, 0));
		
		createShopScreen();
		
		foodScreen = new JPanel();
		contentPane.add(foodScreen, "name_2623806143074300");
		foodScreen.setLayout(new BorderLayout(0, 0));
		
		createFoodScreen();
		
		contentPane.add(homeScreen, "HOME");
		contentPane.add(shopScreen, "SHOP");
		contentPane.add(foodScreen, "FOOD");
		
		foodReturnButton = new JButton("Return Home");
		foodReturnButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cardLayout.show(contentPane, "HOME");
			}
		});
		foodScreen.add(foodReturnButton, BorderLayout.SOUTH);
		
		shopReturnButton = new JButton("Return Home");
		shopReturnButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cardLayout.show(contentPane, "HOME");
			}
			
		});
		shopScreen.add(shopReturnButton, BorderLayout.SOUTH);
		
		
		
		
		
	}

	private void createFoodScreen() {
		foodLabel = new JLabel("Feed Me!");
		foodScreen.add(foodLabel, BorderLayout.NORTH);
		
		foodsPanel = new JPanel();
		foodsPanel.setPreferredSize(new Dimension(500, 500));
		foodScreen.add(foodsPanel, BorderLayout.CENTER);
		foodsPanel.setLayout(new GridLayout(1, 0, 0, 0));
		
		cake = new JPanel();
		foodsPanel.add(cake);
		cake.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
		
		cakeLabel = new JLabel("Cake");
		cake.add(cakeLabel);
		
		cakeImage = new JLabel("image");
		cake.add(cakeImage);
		
		buyCake = new JButton("BUY");
		buyCake.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cardLayout.show(contentPane, "HOME");
			}
		});
		cake.add(buyCake);
		
		bread = new JPanel();
		foodsPanel.add(bread);
		
		breadLabel = new JLabel("Bread");
		bread.add(breadLabel);
		
		breadImage = new JLabel("image");
		bread.add(breadImage);
		
		buyBread = new JButton("BUY");
		bread.add(buyBread);
		buyBread.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cardLayout.show(contentPane, "HOME");
			}
		});

		
		pizza = new JPanel();
		foodsPanel.add(pizza);
		
		pizzaLabel = new JLabel("Pizza");
		pizza.add(pizzaLabel);
		
		pizzaImage = new JLabel("image");
		pizza.add(pizzaImage);
		
		buyPizza = new JButton("BUY");
		pizza.add(buyPizza);
		buyPizza.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cardLayout.show(contentPane, "HOME");
			}
		});

	}

	private void createShopScreen() {
		shopScreen.setBackground(new Color(255, 222, 232));
		
				
		
		shopLabel = new JLabel("Shop!");
		shopLabel.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 30));
		shopLabel.setHorizontalAlignment(SwingConstants.CENTER);
		shopScreen.add(shopLabel, BorderLayout.NORTH);
		
		productPanel = new JPanel();
		productPanel.setPreferredSize(new Dimension(200, 10));
		shopScreen.add(productPanel, BorderLayout.WEST);
		productPanel.setLayout(new GridLayout(0, 1, 0, 0));
		
		bow();
		
		headphones();
		
		skatebeoard();
		
		moneyPanel = new JPanel();
		moneyPanel.setPreferredSize(new Dimension(250, 10));
		shopScreen.add(moneyPanel, BorderLayout.EAST);
		GridBagLayout gbl_moneyPanel = new GridBagLayout();
		gbl_moneyPanel.columnWidths = new int[]{49, 0};
		gbl_moneyPanel.rowHeights = new int[]{417, 0};
		gbl_moneyPanel.columnWeights = new double[]{0.0, Double.MIN_VALUE};
		gbl_moneyPanel.rowWeights = new double[]{0.0, Double.MIN_VALUE};
		moneyPanel.setLayout(gbl_moneyPanel);
		
		moneyLabel = new JLabel("MONEY: 400\r\n");
		moneyLabel.setPreferredSize(new Dimension(100, 50));
		GridBagConstraints gbc_moneyLabel = new GridBagConstraints();
		gbc_moneyLabel.weighty = 1.0;
		gbc_moneyLabel.weightx = 1.0;
		gbc_moneyLabel.gridx = 0;
		gbc_moneyLabel.gridy = 0;
		moneyPanel.add(moneyLabel, gbc_moneyLabel);
		
		
	}

	private void skatebeoard() {
		skateboardPanel = new JPanel();
		productPanel.add(skateboardPanel);
		skateboardPanel.setLayout(new BorderLayout(0, 0));
		
		skateboardLabel = new JLabel("Skateboard");
		skateboardLabel.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 20));
		skateboardLabel.setHorizontalAlignment(SwingConstants.CENTER);
		skateboardPanel.add(skateboardLabel, BorderLayout.NORTH);
		
		skateboardIcon = new JLabel("picture");
		skateboardIcon.setPreferredSize(new Dimension(110, 14));
		skateboardPanel.add(skateboardIcon, BorderLayout.WEST);
		
		skateboardBuy = new JButton("Buy (+7 happiness)");
		skateboardPanel.add(skateboardBuy, BorderLayout.SOUTH);
		
		skateboardInfo = new JLabel("New label");
		skateboardPanel.add(skateboardInfo, BorderLayout.EAST);
	}

	private void headphones() {
		headphonesPanel = new JPanel();
		productPanel.add(headphonesPanel);
		headphonesPanel.setLayout(new BorderLayout(0, 0));
		
		headphonesLabel = new JLabel("Headphones");
		headphonesLabel.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 20));
		headphonesLabel.setHorizontalAlignment(SwingConstants.CENTER);
		headphonesPanel.add(headphonesLabel, BorderLayout.NORTH);
		
		headphonesIcon = new JLabel("picture");
		headphonesIcon.setPreferredSize(new Dimension(110, 14));
		headphonesPanel.add(headphonesIcon, BorderLayout.WEST);
		
		headphonesBuy = new JButton("Buy (+ 5 happiness)");
		headphonesPanel.add(headphonesBuy, BorderLayout.SOUTH);
		
		headphonesInfo = new JLabel("New label");
		headphonesPanel.add(headphonesInfo, BorderLayout.EAST);
	}

	private void bow() {
		bowPanel = new JPanel();
		productPanel.add(bowPanel);
		bowPanel.setLayout(new BorderLayout(0, 0));
		
		bowLabel = new JLabel("Bow");
		bowLabel.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 20));
		bowLabel.setHorizontalAlignment(SwingConstants.CENTER);
		bowPanel.add(bowLabel, BorderLayout.NORTH);
		
		bowIcon = new JLabel("picture");
		bowIcon.setPreferredSize(new Dimension(110, 14));
		bowPanel.add(bowIcon, BorderLayout.WEST);
		
		bowInfo = new JLabel("400 gold\r\n");
		bowPanel.add(bowInfo, BorderLayout.EAST);
		
		bowBuy = new JButton("Buy (+ 3 happiness)");
		bowPanel.add(bowBuy, BorderLayout.SOUTH);
	}

	private void createHomeScreen() {
		tamaDisplay();
		homeScreen.add(tamaDisplay, BorderLayout.CENTER);
		tamaDisplay.setLayout(new BorderLayout(0, 0));
		
		nameLabel();
		tamaDisplay.add(nameLabel, BorderLayout.NORTH);
		
		picture();
		tamaDisplay.add(picture, BorderLayout.CENTER);
		
		createTopRow();
		homeScreen.add(topRow, BorderLayout.NORTH);
		
		feedButton();
		topRow.setLayout(null);
		topRow.add(feedButton);
		
		schoolButton();
		topRow.add(schoolButton);
		
		playButton();
		topRow.add(playButton);
		
		createBottomRow();
		homeScreen.add(bottomRow, BorderLayout.SOUTH);
		bottomRow.setLayout(null);
		
		shopButton();
		bottomRow.add(shopButton);
		
		mailButton();
		
		button = new JButton("New button");
		button.setBounds(0, 0, 88, 22);
		bottomRow.add(button);
		bottomRow.add(mailButton);
		
		medicineButton();
		bottomRow.add(medicineButton);
		
		createRightColumn();
		homeScreen.add(rightColumn, BorderLayout.EAST);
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
		feedButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cardLayout.show(contentPane, "FOOD");
			}
		});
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
		shopButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cardLayout.show(contentPane, "SHOP");
			}
		});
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
		rightColumn.setBackground(new Color(214, 248, 255));
	}
}
