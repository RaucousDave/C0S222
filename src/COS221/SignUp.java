package COS221;

import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import javax.swing.*;

public class SignUp extends JFrame implements ActionListener {

	JButton loginRedirect = new JButton("Login");
	JButton signUp = new JButton("Sign Up");

	JTextField regNumText = new JTextField("23/SC/C0/109");
	JTextField userText = new JTextField("davies");
	JPasswordField userPassword = new JPasswordField();

	public SignUp() {
		this.setSize(420, 350);
		this.setTitle("Sign Up");
		// this.setResizable(false);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		// Background panel
		JPanel bgPanel = new JPanel(new GridBagLayout());
		bgPanel.setBackground(UserTheme.BACKGROUND);

		// Card panel (the form container)
		JPanel card = new JPanel();
		card.setLayout(new GridBagLayout());
		card.setBackground(UserTheme.BACKGROUND);
		card.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createLineBorder(UserTheme.ACCENT, 2, true),
				BorderFactory.createEmptyBorder(30, 50, 50, 30)));

		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(10, 7, 10, 7);
		gbc.fill = GridBagConstraints.HORIZONTAL;

		// Header
		JLabel header = new JLabel("Create Account", JLabel.CENTER);
		header.setFont(new Font("Roboto", Font.BOLD, 25));
		header.setForeground(UserTheme.TEXT_PRIMARY);
		gbc.gridx = 0;
		gbc.gridy = 0;
		gbc.gridwidth = 4;
		card.add(header, gbc);

		// Registration Number
		gbc.gridy++;
		gbc.gridwidth = 1;
		gbc.weightx = 0;
		JLabel regNumLabel = new JLabel("Reg.No");
		regNumLabel.setFont(UserTheme.LABEL_FONT);
		regNumLabel.setForeground(UserTheme.TEXT_PRIMARY);
		card.add(regNumLabel, gbc);

		gbc.gridx = 1;
		gbc.gridwidth = 3;
		gbc.weightx = 1.0;
		gbc.fill = GridBagConstraints.HORIZONTAL;
		regNumText.setBackground(UserTheme.PANEL);
		regNumText.setBorder(BorderFactory.createLineBorder(UserTheme.ACCENT, 1, true));
		regNumText.setMargin(new Insets(5, 10, 10, 5));
		regNumText.setForeground(UserTheme.TEXT_SECONDARY);
		regNumText.setFont(UserTheme.INPUT_FONT);
		card.add(regNumText, gbc);

		// Username
		gbc.gridx = 0;
		gbc.gridwidth = 1;
		gbc.gridy++;
		gbc.weightx = 0;
		JLabel userLabel = new JLabel("Username");
		userLabel.setFont(UserTheme.LABEL_FONT);
		userLabel.setForeground(UserTheme.TEXT_PRIMARY);
		card.add(userLabel, gbc);
		

		gbc.gridx = 1;
		gbc.weightx = 1.0;
		gbc.gridwidth = 3;
		gbc.fill = GridBagConstraints.HORIZONTAL;
		userText.setBackground(UserTheme.PANEL);
		userText.setForeground(UserTheme.TEXT_SECONDARY);
		userText.setBorder(BorderFactory.createLineBorder(UserTheme.ACCENT, 1, true));
		userText.setMargin(new Insets(2, 5, 5, 2));
		userText.setFont(UserTheme.INPUT_FONT);		
		card.add(userText, gbc);

		// Password
		gbc.gridx = 0;
		gbc.gridy++;
		gbc.weightx = 0;
		gbc.gridwidth = 1;
		JLabel passwordLabel = new JLabel("Password");
		passwordLabel.setFont(UserTheme.LABEL_FONT);
		passwordLabel.setForeground(UserTheme.TEXT_PRIMARY);
		card.add(passwordLabel, gbc);

		gbc.gridx = 1;
		gbc.weightx = 1.0;
		gbc.gridwidth = 3;
		gbc.fill = GridBagConstraints.HORIZONTAL;
		userPassword.setBackground(UserTheme.PANEL);
		userPassword.setFont(UserTheme.INPUT_FONT);
		userPassword.setBorder(BorderFactory.createLineBorder(UserTheme.ACCENT, 1, true));
		userPassword.setMargin(new Insets(2, 5, 5, 2));
		userPassword.setForeground(UserTheme.TEXT_PRIMARY);
		card.add(userPassword, gbc);

		// Sign Up Button
		gbc.gridx = 0;
		gbc.gridy++;
		gbc.gridwidth = 4;
		gbc.fill = GridBagConstraints.HORIZONTAL;
		UserTheme.styleButton(signUp);
		card.add(signUp, gbc);
		signUp.addActionListener(this);

		// Redirect row
		gbc.gridy++;
		JPanel redirectPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
		redirectPanel.setBackground(UserTheme.PANEL);

		JLabel loginPrompt = new JLabel("Already have an account?");
		loginPrompt.setFont(UserTheme.LABEL_FONT);
		loginPrompt.setForeground(UserTheme.TEXT_SECONDARY);

		loginRedirect.setFont(UserTheme.LABEL_FONT);
		loginRedirect.setForeground(UserTheme.ACCENT);
		loginRedirect.setOpaque(false);
		loginRedirect.setContentAreaFilled(false);
		loginRedirect.setBorderPainted(false);
		loginRedirect.setFocusPainted(false);
		loginRedirect.addActionListener(this);

		redirectPanel.add(loginPrompt);
		redirectPanel.add(loginRedirect);

		card.add(redirectPanel, gbc);

		bgPanel.add(card);
		this.add(bgPanel);
		this.setVisible(true);

	

		// Placeholder behavior
		userText.addFocusListener(new FocusAdapter() {
			@Override
			public void focusGained(FocusEvent e) {
				if (userText.getText().equals("davies")) {
					userText.setText("");
					userText.setForeground(UserTheme.TEXT_PRIMARY);
				}
			}
		});

		regNumText.addFocusListener(new FocusAdapter() {
			@Override
			public void focusGained(FocusEvent e) {
				if (regNumText.getText().equals("23/SC/C0/109")) {
					regNumText.setText("");
					regNumText.setForeground(UserTheme.TEXT_PRIMARY);
				}
			}
		});
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == loginRedirect) {
			this.dispose();
			new Login();
		}
		if (e.getSource() == signUp) {
			JOptionPane.showMessageDialog(this, "Account created successfully", "Success",
					JOptionPane.INFORMATION_MESSAGE);

			this.dispose();
			String username = userText.getText();
			String reg_num = regNumText.getText();
			char[] passwordChars = userPassword.getPassword();
			String raw_password = new String(passwordChars);
			String password = HashPassword.hashedPassword(raw_password);

			DatabaseFunctions databaseFunctions = new DatabaseFunctions();
			Connection conn = databaseFunctions.connect_to_db("tutdb", "postgres", "johanliebert");

			UserDAO db = new UserDAO();
			db.register(conn, "Students", username, reg_num, password);
		}
	}
}
