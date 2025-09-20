package COS221;

import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import javax.swing.*;

public class Login extends JFrame implements ActionListener {

	JButton signUpRedirect = new JButton("Sign Up");
	JButton login = new JButton("Login");

	JTextField regNumText = new JTextField();
	JTextField userText = new JTextField();
	JPasswordField passwordText = new JPasswordField();

	public Login() {
		this.setSize(420, 320);
		this.setTitle("Login");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		// Background panel
		JPanel bgPanel = new JPanel(new GridBagLayout());
		bgPanel.setBackground(UserTheme.BACKGROUND);

		// Card panel
		JPanel card = new JPanel(new GridBagLayout());
		card.setBackground(UserTheme.BACKGROUND);
		card.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createLineBorder(UserTheme.ACCENT, 2, true),
				BorderFactory.createEmptyBorder(30, 50, 50, 30)));

		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(10, 7, 10, 7);
		gbc.fill = GridBagConstraints.HORIZONTAL;

		// Header
		JLabel header = new JLabel("Login", JLabel.CENTER);
		header.setFont(new Font("Roboto", Font.BOLD, 25));
		header.setForeground(UserTheme.TEXT_PRIMARY);
		gbc.gridx = 0;
		gbc.gridy = 0;
		gbc.gridwidth = 4;
		card.add(header, gbc);

		// Registration Number
		gbc.gridy++;
		gbc.weightx = 0;
		gbc.gridwidth = 1;
		JLabel regNumLabel = new JLabel("Reg.No");
		regNumLabel.setFont(UserTheme.LABEL_FONT);
		regNumLabel.setForeground(UserTheme.TEXT_PRIMARY);
		card.add(regNumLabel, gbc);

		gbc.gridx = 1;
		gbc.gridwidth = 3;
		gbc.fill = GridBagConstraints.HORIZONTAL;
		gbc.weightx = 1.0;
		regNumText.setBackground(UserTheme.PANEL);
		regNumText.setForeground(UserTheme.TEXT_SECONDARY);
		regNumText.setFont(UserTheme.INPUT_FONT);
		regNumText.setBorder(BorderFactory.createLineBorder(UserTheme.ACCENT, 1, true));
		regNumText.setMargin(new Insets(8, 12, 8, 12));
		card.add(regNumText, gbc);

		// Username
		gbc.gridx = 0;
		gbc.gridy++;
		gbc.weightx = 0;
		gbc.gridwidth = 1;
		JLabel userLabel = new JLabel("Username");
		userLabel.setFont(UserTheme.LABEL_FONT);
		userLabel.setForeground(UserTheme.TEXT_PRIMARY);
		card.add(userLabel, gbc);

		gbc.gridx = 1;
		gbc.gridwidth = 3;
		gbc.weightx = 1.0;
		gbc.fill = GridBagConstraints.HORIZONTAL;
		userText.setBackground(UserTheme.PANEL);
		userText.setForeground(UserTheme.TEXT_SECONDARY);
		userText.setFont(UserTheme.INPUT_FONT);
		userText.setBorder(BorderFactory.createLineBorder(UserTheme.ACCENT, 1, true));
		userText.setMargin(new Insets(8, 12, 8, 12));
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
		passwordText.setBackground(UserTheme.PANEL);
		passwordText.setForeground(UserTheme.TEXT_PRIMARY);
		passwordText.setBorder(BorderFactory.createLineBorder(UserTheme.ACCENT, 1, true));
		passwordText.setFont(UserTheme.INPUT_FONT);
		passwordText.setMargin(new Insets(8, 12, 8, 12));
		card.add(passwordText, gbc);

		// Login button
		gbc.gridx = 0;
		gbc.gridy++;
		gbc.gridwidth = 4;
		UserTheme.styleButton(login);
		card.add(login, gbc);
		login.addActionListener(this);

		// Redirect row
		gbc.gridy++;
		JPanel redirectPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
		redirectPanel.setBackground(UserTheme.PANEL);

		JLabel signUpPrompt = new JLabel("Don't have an account?");
		signUpPrompt.setFont(UserTheme.LABEL_FONT);
		signUpPrompt.setForeground(UserTheme.TEXT_SECONDARY);

		signUpRedirect.setFont(UserTheme.LABEL_FONT);
		signUpRedirect.setForeground(UserTheme.ACCENT);
		signUpRedirect.setOpaque(false);
		signUpRedirect.setContentAreaFilled(false);
		signUpRedirect.setBorderPainted(false);
		signUpRedirect.setFocusPainted(false);
		signUpRedirect.addActionListener(this);

		redirectPanel.add(signUpPrompt);
		redirectPanel.add(signUpRedirect);

		card.add(redirectPanel, gbc);

		bgPanel.add(card);
		this.add(bgPanel);

		this.setVisible(true);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == signUpRedirect) {
			this.dispose();
			new SignUp();
		}
		if (e.getSource() == login) {
			DatabaseFunctions db = new DatabaseFunctions();
			Connection conn = db.connect_to_db("tutdb", "postgres", "johanliebert");

			UserDAO data = new UserDAO();
			data.read_data(conn, "Students");

			String username = userText.getText();
			String reg_number = regNumText.getText();
			char[] passwordChars = passwordText.getPassword();
			String raw_password = new String(passwordChars);

			if (data.login(conn, "Students", username, reg_number, raw_password)) {
				this.dispose();
				Notes notesWindow = new Notes(reg_number);
				notesWindow.setVisible(true);
			} else {
				JOptionPane.showMessageDialog(this, "Invalid login details", "Error", JOptionPane.ERROR_MESSAGE);
			}
		}
	}
}
