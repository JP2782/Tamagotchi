package tamagotchi;

import shop.*;
import java.awt.EventQueue;
import javax.swing.*;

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
import javax.swing.JOptionPane;
import javax.swing.border.LineBorder;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import javax.swing.SwingConstants;
import javax.swing.ImageIcon;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.Timer;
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
	private JButton buybread;
	private JButton buyPizza;
	private JButton button;
	private JButton foodReturnButton;
	private Color lightYellow = new Color(255, 248, 199);
	private Color lightPink = new Color(255, 222, 232);;
	private Color darkPink = new Color(253, 185, 217);
	private Color lightBlue = new Color(181, 227, 235);
	private EmptyBorder padding = new EmptyBorder(5,5,5,5);
	private EmptyBorder extraPadding = new EmptyBorder(10,10,10,10);
	private ImageIcon catNeutral = new ImageIcon(TamagotchiGUI.class.getResource("/resources/cat1.png"));
	private ImageIcon catHappy = new ImageIcon(TamagotchiGUI.class.getResource("/resources/cat2.png"));
	private ImageIcon catSad = new ImageIcon(TamagotchiGUI.class.getResource("/resources/cat3.png"));
	private ImageIcon catSick = new ImageIcon(TamagotchiGUI.class.getResource("/resources/cat4.png"));
	Item hp = new Item("Heaphones", 500, 5);
	Item sb = new Item("Skateboard", 600, 6);
	Item bow = new Item("Bow", 400, 4);
	ArrayList<Item> items = new ArrayList<>();//making the items 
	private Shop shop = new Shop(items, 0);
	private JPanel firstScreen;
	private JTextField nameTextField;
	private JLabel nameInputLabel;
	private JButton submitButton;
	private JPanel loadPanel;
	private JLabel orLabel;
	private JButton btnLoadSave;
	private JLabel catPicture;
	private Pet pet = new Pet("NAME");
	private JPanel statsScreen;
	private JPanel statImagePanel;
	private JLabel statImageLabel;
	private JLabel statsLabel;
	private JPanel statsPanel;
	private JPanel namePanel;
	private JPanel agePanel;
	private JPanel happinessPanel;
	private JPanel hungerPanel;
	private JLabel statNameLabel;
	private JLabel statNameValue;
	private JLabel statAgeLabel;
	private JLabel statAgeValue;
	private JLabel statHappinessLabel;
	private JLabel statHungerLabel;
	private JLabel statHappinessValue;
	private JLabel statHungerValue;
	private JButton statsReturnButton;
	
	
	//TODO implement mail
	//TODO fix image statiscs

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
		contentPane.setBackground(lightPink);
		contentPane.setLayout(cardLayout);
		
		
		homeScreen = new JPanel();	
		contentPane.add(homeScreen, "HOME");
		homeScreen.setLayout(new BorderLayout(0, 0));
		
		createHomeScreen();

		shopScreen = new JPanel();
		contentPane.add(shopScreen, "shopScreen");
		shopScreen.setBorder(new EmptyBorder(10, 10, 10, 10));
		shopScreen.setLayout(new BorderLayout(0, 0));
		
		createShopScreen();
		
		foodScreen = new JPanel();
		contentPane.add(foodScreen, "name_2623806143074300");
		foodScreen.setLayout(new BorderLayout(0, 0));
		
		createFoodScreen();
		
		firstScreen = new JPanel();
		contentPane.add(firstScreen, "name_3024735060514200");
		firstScreen.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
		
		createFirstScreen();
		
		statsScreen = new JPanel();
		statsScreen.setBackground(lightPink);
		contentPane.add(statsScreen, "name_3027570864287800");
		statsScreen.setLayout(new BorderLayout(0, 0));
		
		createStatsScreen();
		
		catPicture = new JLabel("");
		catPicture.setIcon(new ImageIcon(TamagotchiGUI.class.getResource("/resources/cat1.png")));
		firstScreen.add(catPicture);
		contentPane.add(firstScreen, "FIRST");
		contentPane.add(homeScreen, "HOME");
		contentPane.add(shopScreen, "SHOP");
		contentPane.add(foodScreen, "FOOD");
		contentPane.add(statsScreen, "STATS");
		
		Timer sickTimer = new Timer(90000, new ActionListener() {
		    @Override
		    public void actionPerformed(ActionEvent e) {
		    	if (pet.isSick()) {
		    		if (pet.getHappiness() >= 5) {
		    			pet.setHappiness(pet.getHappiness() - 5);
		    		}
		    	}
		        pet.setSick(true);
		        setMood();
		    }
		});
		
		Timer mailTimer = new Timer(120000, new ActionListener() {
		    @Override
		    public void actionPerformed(ActionEvent e) {
		        pet.setMail(true);
		        JOptionPane.showMessageDialog(contentPane, "You have mail!", "Mail", JOptionPane.INFORMATION_MESSAGE);
		    }
		});
		
		sickTimer.start();
		mailTimer.start();
		
				
	}

	private void createStatsScreen() {
		statImagePanel = new JPanel();
		statsScreen.add(statImagePanel, BorderLayout.EAST);
		statImagePanel.setOpaque(false);
		picture.setPreferredSize(new Dimension(100, 50));
		
		statImageLabel = new JLabel("");
		statImageLabel.setIcon(new ImageIcon(TamagotchiGUI.class.getResource("/resources/statCat.png")));
		statImagePanel.add(statImageLabel);
		
		statsLabel = new JLabel("Pet Info!");
		statsLabel.setHorizontalAlignment(SwingConstants.CENTER);
		statsLabel.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 30));
		statsLabel.setBackground(darkPink);
		statsScreen.add(statsLabel, BorderLayout.NORTH);
		
		statsPanel = new JPanel();
		statsPanel.setBorder(new EmptyBorder(50, 30, 0, 0));
		statsPanel.setBackground(lightPink);
		statsScreen.add(statsPanel, BorderLayout.WEST);
		statsPanel.setLayout(new GridLayout(4, 1, 0, 0));
		
		statsReturnButton = new JButton("Return Home");
		statsScreen.add(statsReturnButton, BorderLayout.SOUTH);
		statsReturnButton.setBackground(darkPink);
		statsReturnButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setMood();
			}
			
		});
		
		namePanel();
		
		agePanel();
		
		happinessPanel();
		
		hungerPanel();
		
		updateStats();
	}

	private void hungerPanel() {
		hungerPanel = new JPanel();
		hungerPanel.setOpaque(false);
		statsPanel.add(hungerPanel);
		
		statHungerLabel = new JLabel("HUNGER:");
		statHungerLabel.setOpaque(true);
		statHungerLabel.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 20));
		statHungerLabel.setBorder(extraPadding);
		statHungerLabel.setBackground(new Color(181, 227, 235));
		hungerPanel.add(statHungerLabel);
		
		statHungerValue = new JLabel();
		statHungerValue.setOpaque(true);
		statHungerValue.setFont(new Font("Tahoma", Font.PLAIN, 20));
		statHungerValue.setBorder(extraPadding);
		statHungerValue.setBackground(new Color(255, 248, 199));
		hungerPanel.add(statHungerValue);
	}

	private void happinessPanel() {
		happinessPanel = new JPanel();
		happinessPanel.setOpaque(false);
		statsPanel.add(happinessPanel);
		
		statHappinessLabel = new JLabel("HAPPINESS:");
		statHappinessLabel.setOpaque(true);
		statHappinessLabel.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 20));
		statHappinessLabel.setBorder(extraPadding);
		statHappinessLabel.setBackground(new Color(181, 227, 235));
		happinessPanel.add(statHappinessLabel);
		
		statHappinessValue = new JLabel();
		statHappinessValue.setOpaque(true);
		statHappinessValue.setFont(new Font("Tahoma", Font.PLAIN, 20));
		statHappinessValue.setBorder(extraPadding);
		statHappinessValue.setBackground(new Color(255, 248, 199));
		happinessPanel.add(statHappinessValue);
	}

	private void agePanel() {
		agePanel = new JPanel();
		agePanel.setName("");
		agePanel.setOpaque(false);
		statsPanel.add(agePanel);
		
		statAgeLabel = new JLabel("AGE:");
		statAgeLabel.setOpaque(true);
		statAgeLabel.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 20));
		statAgeLabel.setBorder(extraPadding);
		statAgeLabel.setBackground(new Color(181, 227, 235));
		agePanel.add(statAgeLabel);
		
		statAgeValue = new JLabel();
		statAgeValue.setOpaque(true);
		statAgeValue.setFont(new Font("Tahoma", Font.PLAIN, 20));
		statAgeValue.setBorder(extraPadding);
		statAgeValue.setBackground(new Color(255, 248, 199));
		agePanel.add(statAgeValue);
	}

	private void namePanel() {
		namePanel = new JPanel();
		namePanel.setOpaque(false);
		statsPanel.add(namePanel);
		
		statNameLabel = new JLabel("NAME: ");
		statNameLabel.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 20));
		statNameLabel.setBorder(extraPadding);
		statNameLabel.setBackground(lightBlue);
		statNameLabel.setOpaque(true);
		
		namePanel.add(statNameLabel);
		
		statNameValue = new JLabel(pet.getName());
		statNameValue.setFont(new Font("Tahoma", Font.PLAIN, 20));
		statNameValue.setBorder(extraPadding);
		statNameValue.setBackground(lightYellow);
		statNameValue.setOpaque(true);
		namePanel.add(statNameValue);
	}

	private void createFirstScreen() {
		firstScreen.setBackground(lightPink);
				
		nameInputLabel = new JLabel("Enter a name for new your pet cat here:");
		nameInputLabel.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 14));
		firstScreen.add(nameInputLabel);
		
		nameTextField = new JTextField();
		firstScreen.add(nameTextField);
		nameTextField.setColumns(10);
		
		submitButton = new JButton("Submit");
		submitButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				pet = new Pet(nameTextField.getText());
				nameLabel.setText(nameTextField.getText());
				setMood();
				
			}
		});
		submitButton.setBackground(darkPink);
		firstScreen.add(submitButton);
		
		loadPanel = new JPanel();
		loadPanel.setBackground(lightYellow);
		loadPanel.setBorder(padding);
		firstScreen.add(loadPanel);
		
		orLabel = new JLabel("OR, load a previous save here.");
		loadPanel.add(orLabel);
		
		btnLoadSave = new JButton("Load Save");
		btnLoadSave.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				loadGame();
			}
		});
		btnLoadSave.setBackground(lightBlue);
		loadPanel.add(btnLoadSave);
	}

	private void createFoodScreen() {
		foodLabel = new JLabel("Feed Me!");
		foodLabel.setOpaque(true);
		foodLabel.setBorder(new EmptyBorder(10, 30, 10, 30));
		foodLabel.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 30));
		foodLabel.setHorizontalAlignment(SwingConstants.CENTER);
		foodLabel.setBackground(lightYellow);
		foodScreen.add(foodLabel, BorderLayout.NORTH);
		
		foodsPanel = new JPanel();
		foodsPanel.setPreferredSize(new Dimension(500, 500));
		foodScreen.add(foodsPanel, BorderLayout.CENTER);
		foodsPanel.setLayout(new GridLayout(1, 0, 0, 0));
		foodsPanel.setBackground(lightPink);
		
		cake = new JPanel();
		foodsPanel.add(cake);
		cake.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
		cake.setBackground(lightPink);
		
		cakeLabel = new JLabel("Cake");
		cakeLabel.setBorder(padding);
		cakeLabel.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 25));
		cake.add(cakeLabel);
		
		cakeImage = new JLabel();
		cake.add(cakeImage);
		cakeImage.setIcon(new ImageIcon(TamagotchiGUI.class.getResource("/resources/cakeicon.png")));
		
		buyCake = new JButton("FEED");
		buyCake.setBackground(lightBlue);
		buyCake.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				feedPet(Foods.CAKE);
			}
		});
		cake.add(buyCake);
		
		bread = new JPanel();
		foodsPanel.add(bread);
		bread.setBackground(lightPink);
		
		breadLabel = new JLabel("Bread");
		breadLabel.setBorder(padding);
		breadLabel.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 25));
		bread.add(breadLabel);
		
		breadImage = new JLabel();
		bread.add(breadImage);
		breadImage.setIcon(new ImageIcon(TamagotchiGUI.class.getResource("/resources/breadicon.png")));
		
		buybread = new JButton("FEED");
		bread.add(buybread);
		buybread.setBackground(lightBlue);
		buybread.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				feedPet(Foods.BREAD);
			}
		});

		
		pizza = new JPanel();
		pizza.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 25));
		foodsPanel.add(pizza);
		pizza.setBackground(lightPink);
		
		pizzaLabel = new JLabel("Pizza");
		pizzaLabel.setBorder(padding);
		pizzaLabel.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 25));
		pizza.add(pizzaLabel);
		
		pizzaImage = new JLabel();
		pizza.add(pizzaImage);
		pizzaImage.setIcon(new ImageIcon(TamagotchiGUI.class.getResource("/resources/pizzaicon.png")));
		
		buyPizza = new JButton("FEED");
		buyPizza.setBackground(lightBlue);
		pizza.add(buyPizza);
		buyPizza.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				feedPet(Foods.PIZZA);
			}
		});
		
		foodReturnButton = new JButton("Return Home");
		foodReturnButton.setBackground(darkPink);
		foodReturnButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setMood();
			}
		});
		foodScreen.add(foodReturnButton, BorderLayout.SOUTH);
	}

	private void createShopScreen() {
		items.add(hp);
		items.add(sb);
		items.add(bow);
		shopScreen.setBackground(lightPink);
		
		shopLabel = new JLabel("Shop!");
		shopLabel.setBorder(new EmptyBorder(0, 0, 0, 20));
		shopLabel.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 30));
		shopLabel.setHorizontalAlignment(SwingConstants.CENTER);
		shopScreen.add(shopLabel, BorderLayout.NORTH);
		
		productPanel = new JPanel();
		productPanel.setPreferredSize(new Dimension(200, 10));
		shopScreen.add(productPanel, BorderLayout.WEST);
		productPanel.setLayout(new GridLayout(0, 1, 0, 0));
		
		bow();
		
		headphones();
		
		skateboard();
		
		moneyPanel = new JPanel();
		moneyPanel.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 30));
		moneyPanel.setPreferredSize(new Dimension(250, 10));
		shopScreen.add(moneyPanel, BorderLayout.EAST);
		GridBagLayout gbl_moneyPanel = new GridBagLayout();
		gbl_moneyPanel.columnWidths = new int[]{49, 0};
		gbl_moneyPanel.rowHeights = new int[]{417, 0};
		gbl_moneyPanel.columnWeights = new double[]{0.0, Double.MIN_VALUE};
		gbl_moneyPanel.rowWeights = new double[]{0.0, Double.MIN_VALUE};
		moneyPanel.setLayout(gbl_moneyPanel);
		moneyPanel.setBackground(lightPink);
		moneyLabel = new JLabel("MONEY: " + shop.getMoney());
		moneyLabel.setBorder(new EmptyBorder(5, 5, 5, 5));
		moneyLabel.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 25));
		moneyLabel.setPreferredSize(new Dimension(140, 70));
		GridBagConstraints gbc_moneyLabel = new GridBagConstraints();
		gbc_moneyLabel.weighty = 1.0;
		gbc_moneyLabel.weightx = 1.0;
		gbc_moneyLabel.gridx = 0;
		gbc_moneyLabel.gridy = 0;
		moneyPanel.add(moneyLabel, gbc_moneyLabel);
		
		shopReturnButton = new JButton("Return Home");
		shopReturnButton.setBackground(darkPink);
		shopReturnButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setMood();
			}
			
		});
		shopScreen.add(shopReturnButton, BorderLayout.SOUTH);
		
		
	}

	private void skateboard() {
		skateboardPanel = new JPanel();
		productPanel.add(skateboardPanel);
		skateboardPanel.setLayout(new BorderLayout(0, 0));
		skateboardPanel.setBackground(lightYellow);
		
		skateboardLabel = new JLabel("Skateboard");
		skateboardLabel.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 20));
		skateboardLabel.setHorizontalAlignment(SwingConstants.CENTER);
		skateboardLabel.setBorder(new EmptyBorder(5, 5, 5, 5));
		skateboardPanel.add(skateboardLabel, BorderLayout.NORTH);
		
		skateboardIcon = new JLabel("");
		skateboardIcon.setIcon(new ImageIcon(TamagotchiGUI.class.getResource("/resources/skateboardIcon.png")));
		skateboardIcon.setPreferredSize(new Dimension(110, 14));
		skateboardPanel.add(skateboardIcon, BorderLayout.WEST);
		
		skateboardBuy = new JButton("Buy (+6 happiness)");
		skateboardBuy.setBackground(lightBlue);
		skateboardPanel.add(skateboardBuy, BorderLayout.SOUTH);
		
		skateboardBuy.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				buyItem(shop.getInventory().get(1), 6);
			}
		});

		skateboardInfo = new JLabel("600 money");
		skateboardInfo.setBorder(new EmptyBorder(5, 5, 5, 30));
		skateboardPanel.add(skateboardInfo, BorderLayout.EAST);
	}

	private void headphones() {
		headphonesPanel = new JPanel();
		productPanel.add(headphonesPanel);
		headphonesPanel.setLayout(new BorderLayout(0, 0));
		headphonesPanel.setBackground(lightYellow);
		
		headphonesLabel = new JLabel("Headphones");
		headphonesLabel.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 20));
		headphonesLabel.setHorizontalAlignment(SwingConstants.CENTER);
		headphonesLabel.setBorder(new EmptyBorder(5, 5, 5, 5));
		headphonesPanel.add(headphonesLabel, BorderLayout.NORTH);
		
		headphonesIcon = new JLabel("");
		headphonesIcon.setIcon(new ImageIcon(TamagotchiGUI.class.getResource("/resources/headphonesIcon.png")));
		headphonesIcon.setPreferredSize(new Dimension(110, 14));
		headphonesPanel.add(headphonesIcon, BorderLayout.WEST);
		
		headphonesBuy = new JButton("Buy (+ 5 happiness)");
		headphonesBuy.setBackground(lightBlue);
		headphonesPanel.add(headphonesBuy, BorderLayout.SOUTH);
		
		headphonesBuy.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				buyItem(shop.getInventory().get(0), 5);
			}
		});
		
		headphonesInfo = new JLabel("500 money");
		headphonesInfo.setBorder(new EmptyBorder(5, 5, 5, 30));
		headphonesPanel.add(headphonesInfo, BorderLayout.EAST);
	}

	private void bow() {
		bowPanel = new JPanel();
		productPanel.add(bowPanel);
		bowPanel.setLayout(new BorderLayout(0, 0));
		bowPanel.setBackground(lightYellow);	
		bowLabel = new JLabel("Bow");
		bowLabel.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 20));
		bowLabel.setHorizontalAlignment(SwingConstants.CENTER);
		bowLabel.setBorder(new EmptyBorder(5, 5, 5, 5));
		bowPanel.add(bowLabel, BorderLayout.NORTH);
		
		bowIcon = new JLabel("");
		bowIcon.setIcon(new ImageIcon(TamagotchiGUI.class.getResource("/resources/bowIcon.png")));
		bowIcon.setPreferredSize(new Dimension(110, 14));
		bowPanel.add(bowIcon, BorderLayout.WEST);
		
		bowInfo = new JLabel("400 money\r\n");
		bowInfo.setBorder(new EmptyBorder(5, 5, 5, 30));
		bowPanel.add(bowInfo, BorderLayout.EAST);
		
		bowBuy = new JButton("Buy (+ 4 happiness)");
		bowBuy.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				buyItem(shop.getInventory().get(2), 4);
			}
		});
		bowBuy.setBackground(lightBlue);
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
		picture.setIcon(catNeutral);
	}

	private void nameLabel() {
		nameLabel = new JLabel(pet .getName());
		nameLabel.setHorizontalAlignment(SwingConstants.CENTER);
		nameLabel.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 22));
	}

	private void tamaDisplay() {
		tamaDisplay = new JPanel();
		tamaDisplay.setBackground(new Color(255, 250, 232));
	}

	private void playButton() {
		playButton = new JButton("Play");
		playButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showMessageDialog(contentPane, "Played with " + pet.getName() + "! (Happiness Increased)", "Play", JOptionPane.INFORMATION_MESSAGE);
				pet.play();
				setMood();
				showHappy();
			}
		});
		playButton.setBorder(new LineBorder(darkPink, 8, true));
		playButton.setBackground(lightYellow);
		playButton.setPreferredSize(new Dimension(50, 40));
		playButton.setBounds(0, 0, 100, 100);
		playButton.setIcon(new ImageIcon(TamagotchiGUI.class.getResource("/resources/playIcon.png")));
	}

	private void schoolButton() {
		schoolButton = new JButton("School");
		schoolButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int oldAge = pet.getAge();
				int schoolMoney = pet.goToSchool() + 1;
				shop.addMoney(schoolMoney);
				if (oldAge < pet.getAge()) {
					JOptionPane.showMessageDialog(contentPane, "Sent your pet to school! It got older!"
							+ " (+" + Integer.toString(schoolMoney) + " Money)", "School", JOptionPane.INFORMATION_MESSAGE);
				}
				else JOptionPane.showMessageDialog(contentPane, "Sent your pet to school! (+" + Integer.toString(schoolMoney)
					+ " Money)", "School", JOptionPane.INFORMATION_MESSAGE);
				setMood();
				moneyLabel.setText("MONEY: " + shop.getMoney());
			}
		});
		schoolButton.setBorder(new LineBorder(darkPink, 8, true));
		schoolButton.setBackground(lightYellow);
		schoolButton.setBounds(139, 0, 100, 100);
		schoolButton.setIcon(new ImageIcon(TamagotchiGUI.class.getResource("/resources/schoolicon.png")));
	}

	private void feedButton() {
		feedButton = new JButton("Feed");
		feedButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cardLayout.show(contentPane, "FOOD");
			}
		});
		feedButton.setBorder(new LineBorder(darkPink, 8, true));
		feedButton.setBackground(lightYellow);
		feedButton.setBounds(278, 0, 100, 100);
		feedButton.setIcon(new ImageIcon(TamagotchiGUI.class.getResource("/resources/feedicon.png")));

	}

	private void loadButton() {
		loadButton = new JButton("Load");
		loadButton.setBackground(lightBlue);
		loadButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				loadGame();
			}
		});
	}

	private void saveButton() {
		saveButton = new JButton("Save");
		saveButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				TamagotchiFileIO.saveGame(shop, pet);
				JOptionPane.showMessageDialog(contentPane, "Game Saved!", "Info", JOptionPane.INFORMATION_MESSAGE);
			}
		});
		saveButton.setBackground(lightBlue);
	}

	private void statsButton() {
		statsButton = new JButton("Stats");
		statsButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				updateStats();
				cardLayout.show(contentPane, "STATS");
			}
		});
		statsButton.setBackground(lightBlue);
	}

	private void medicineButton() {
		medicineButton = new JButton("Medicine");
		medicineButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showMessageDialog(contentPane, "Gave " + pet.getName() + " medicine!", "Medicine", JOptionPane.INFORMATION_MESSAGE);
				pet.giveMedicine();
				setMood();
			}
		});
		medicineButton.setBorder(new LineBorder(darkPink, 8, true));
		medicineButton.setBackground(lightYellow);
		medicineButton.setBounds(278, 0, 100, 100);
		medicineButton.setIcon(new ImageIcon(TamagotchiGUI.class.getResource("/resources/needleicon.png")));
	}

	private void mailButton() {
		mailButton = new JButton("Mail");
		mailButton.setBorder(new LineBorder(darkPink, 8, true));
		mailButton.setBackground(lightYellow);
		mailButton.setBounds(139, 0, 100, 100);
		mailButton.setIcon(new ImageIcon(TamagotchiGUI.class.getResource("/resources/mailicon.png")));
		mailButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (pet.isMail()) {
					if (picture.getIcon() == catHappy) {
						JOptionPane.showMessageDialog(contentPane, pet.getName() + " wrote you a thank you note! (+50 money)", "Mail", JOptionPane.INFORMATION_MESSAGE);
						shop.addMoney(50);
						}
					else if (picture.getIcon() == catNeutral) {
						JOptionPane.showMessageDialog(contentPane, pet.getName() + " wrote you a letter! (+30 money)", "Mail", JOptionPane.INFORMATION_MESSAGE);
						shop.addMoney(30);
						}
					else {
						JOptionPane.showMessageDialog(contentPane, pet.getName() + " wrote you a hate letter, and stole from you while you were reading it! (-30 money)", "Mail", JOptionPane.INFORMATION_MESSAGE);
						shop.subtractMoney(30);
						}
					}
				else {
					JOptionPane.showMessageDialog(contentPane, "Sorry, you have no mail yet!", "Mail", JOptionPane.INFORMATION_MESSAGE);
				}
				pet.setMail(false);
				moneyLabel.setText("MONEY: " + Integer.toString(shop.getMoney()));
				
			
		}});
	}

	private void shopButton() {
		shopButton = new JButton("Shop");
		shopButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cardLayout.show(contentPane, "SHOP");
			}
		});
		shopButton.setBorder(new LineBorder(darkPink, 8, true));
		shopButton.setBackground(lightYellow);
		shopButton.setPreferredSize(new Dimension(50, 40));
		shopButton.setBounds(0, 0, 100, 100);
		shopButton.setIcon(new ImageIcon(TamagotchiGUI.class.getResource("/resources/shopicon.png")));
	}

	private void createBottomRow() {
		bottomRow = new JPanel();
		bottomRow.setPreferredSize(new Dimension(0, 100));
		bottomRow.setBackground(lightPink);
	}

	private void createTopRow() {
		topRow = new JPanel();
		topRow.setPreferredSize(new Dimension(0, 100));
		topRow.setBackground(lightPink);
	}
	
	private void createRightColumn() {
		rightColumn = new JPanel();
		rightColumn.setPreferredSize(new Dimension(100, 10));
		rightColumn.setSize(new Dimension(0, 20));
		rightColumn.setBackground(new Color(214, 248, 255));
	}
	
	private void showHappy() {
		ImageIcon oldIcon = (ImageIcon) picture.getIcon();
		picture.setIcon(catHappy);
		 Timer imageTimer = new Timer(500, e -> picture.setIcon(oldIcon));
	        imageTimer.setRepeats(false);
	        imageTimer.start();
	}
	
	private void buyItem(Item item, int happiness) {
		if (shop.buyItem(item, pet)) {
			JOptionPane.showMessageDialog(contentPane, "Item Bought! + " + happiness + " Happiness", "Shop", JOptionPane.INFORMATION_MESSAGE);
			moneyLabel.setText("MONEY: " + shop.getMoney());
			setMood();
			showHappy();
		}
		else {
			JOptionPane.showMessageDialog(contentPane, "You can't afford this!", "Shop", JOptionPane.INFORMATION_MESSAGE);
		}
		
	}
	
	private void feedPet(Foods food) {
		JOptionPane.showMessageDialog(contentPane, "Fed your pet " + food + "! Hunger decreased.", "Food", JOptionPane.INFORMATION_MESSAGE);
		pet.feed(food);
		setMood();
		showHappy();
	}
	
	private void updateStats() {
		statNameValue.setText(pet.getName());
		statAgeValue.setText(Integer.toString(pet.getAge()));
		statHappinessValue.setText(Integer.toString(pet.getHappiness()));
		statHungerValue.setText(Integer.toString(pet.getHunger()));
		
	}
	
	private void setMood() {
		
		if (pet.isSick()) {
			picture.setIcon(catSick);
		}
		else if (pet.getHunger() > 50 || pet.getHappiness() <= 5) {
			picture.setIcon(catSad);
		}
		else if (pet.getHappiness() > 15 && pet.getHunger() < 50) {
			picture.setIcon(catHappy);
		}
		else {
			picture.setIcon(catNeutral);
		}
		cardLayout.show(contentPane, "HOME");
		
	}
	
	private void loadGame() {
		GameState save = TamagotchiFileIO.loadGame();
		if (save.getPet() == null) {
			JOptionPane.showMessageDialog(contentPane, "Game could not be loaded. No save file found.", "Info", JOptionPane.INFORMATION_MESSAGE);
		}
		else {
			pet = save.getPet();
			shop.addMoney(save.getMoney());
			JOptionPane.showMessageDialog(contentPane, "Game Loaded!", "Info", JOptionPane.INFORMATION_MESSAGE);
			setMood();
			nameLabel.setText(pet.getName());
			statNameValue.setText(pet.getName());
			moneyLabel.setText("MONEY: " + Integer.toString(shop.getMoney()));
		}
	}
	
}
