package COS221;

import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.util.HashMap;
import javax.swing.*;



public class Notes extends JFrame implements ActionListener {
	private String loggedInRegNum;
	private Connection conn;
	
    JButton newBtn = new JButton("New");
    JButton saveBtn = new JButton("Save");
    JButton deleteBtn = new JButton("Delete");
    DefaultListModel<String> listModel = new DefaultListModel<>();
    JTextArea noteArea = new JTextArea();
    JList<String> noteList = new JList<>(listModel);
    HashMap<String, String> notesMap = new HashMap<>();
    

    Notes(String regNum) {
    	this.loggedInRegNum = regNum;
    	DatabaseFunctions db = new DatabaseFunctions();
        conn =  db.connect_to_db("tutdb", "postgres", "johanliebert");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(900, 600);
        this.setTitle("Notes");

        // Background panel
        JPanel bgPanel = new JPanel(new GridBagLayout());
        bgPanel.setBackground(Theme.BACKGROUND);

        // Card container
        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(Theme.BACKGROUND);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.ACCENT, 1, true),
                BorderFactory.createEmptyBorder(25, 25, 25, 25)));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.BOTH;

        // Title
        JLabel title = new JLabel("Notes", JLabel.CENTER);
        title.setFont(Theme.TITLE_FONT);
        title.setForeground(Theme.TEXT);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        gbc.weighty = 0;
        card.add(title, gbc);

        // Note List
        noteList.setBackground(Theme.PANEL);
        noteList.setForeground(Theme.TEXT);
        noteList.setFont(Theme.BODY_FONT);
        noteList.setSelectionBackground(Theme.TEXT);
        noteList.setSelectionForeground(Theme.PANEL);

        JScrollPane listScroll = new JScrollPane(noteList);
        listScroll.setBorder(BorderFactory.createLineBorder(Theme.ACCENT, 1, true));
        listScroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        gbc.gridy = 1;
        gbc.gridx = 0;
        gbc.gridwidth = 1;
        gbc.weightx = 0.3;   
        gbc.weighty = 1.0;
        card.add(listScroll, gbc);

        // Note Area
        noteArea.setBackground(Theme.PANEL);
        noteArea.setForeground(Theme.TEXT);
        noteArea.setFont(Theme.BODY_FONT);
        noteArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        noteArea.setLineWrap(true);
        noteArea.setWrapStyleWord(true);

        JScrollPane noteScroll = new JScrollPane(noteArea);
        noteScroll.setBorder(BorderFactory.createLineBorder(Theme.ACCENT, 1, true));
        noteScroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        gbc.gridx = 1;
        gbc.weightx = 0.7;   
        card.add(noteScroll, gbc);

        // Button row
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        buttonPanel.setBackground(Theme.BACKGROUND);

        styleButton(newBtn);
        styleButton(deleteBtn);
        styleButton(saveBtn);

        saveBtn.addActionListener(this);
        newBtn.addActionListener(this);
        deleteBtn.addActionListener(this);

        buttonPanel.add(saveBtn);
        buttonPanel.add(newBtn);
        buttonPanel.add(deleteBtn);

        gbc.gridy = 2;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        gbc.weighty = 0;
        card.add(buttonPanel, gbc);

        // Center card in bgPanel
        GridBagConstraints bgc = new GridBagConstraints();
        bgc.gridx = 0;
        bgc.gridy = 0;
        bgc.fill = GridBagConstraints.BOTH;
        bgc.weightx = 1.0;
        bgc.weighty = 1.0;
        bgPanel.add(card, bgc);

        this.add(bgPanel);
        this.setVisible(true);
        
        
        
        loadNotesFromDB();
        

        // List selection listener
        noteList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                String selectedTitle = noteList.getSelectedValue();
                if (selectedTitle != null) {
                    noteArea.setText(notesMap.getOrDefault(selectedTitle, ""));
                }
                else {
                	noteArea.setText("");
                }
            }
        });
    }

    // Consistent button styling
    private void styleButton(JButton button) {
        button.setBackground(Theme.ACCENT);
        button.setForeground(Theme.TEXT);
        button.setFont(Theme.BUTTON_FONT);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
    }
    

    
    private void loadNotesFromDB() {
    	listModel.clear();
    	notesMap.clear();
    	java.util.List<String> titles = NotesDAO.loadNotes(conn, loggedInRegNum, notesMap);
    	
    	for(String t: titles) {
    		listModel.addElement(t);
    	}
    	
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == saveBtn) {
            String content = noteArea.getText().trim();
            if (!content.isEmpty()) {
                String title = JOptionPane.showInputDialog(this, "Enter a title for your note");
                if (title != null && !title.trim().isEmpty()) {
                    listModel.addElement(title);
                    notesMap.put(title, content);
                    noteList.setSelectedIndex(listModel.size() - 1);
                    noteArea.setText("");
                    NotesDAO.saveNote(conn, loggedInRegNum, title, content);
                    loadNotesFromDB();
                } else {
                    JOptionPane.showMessageDialog(this, "Note title cannot be empty");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Note area cannot be empty");
            }
        }

        if (e.getSource() == deleteBtn) {
            int selectedIndex = noteList.getSelectedIndex();
            String selectedTitle = noteList.getSelectedValue();

            if (selectedIndex == -1) {
                JOptionPane.showMessageDialog(this, "Please select a title");
                return;
            }

            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete this note?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION);

            if (choice == JOptionPane.YES_OPTION) {
                listModel.remove(selectedIndex);
                notesMap.remove(selectedTitle);
                noteArea.setText("");
                loadNotesFromDB();
                NotesDAO.deleteNote(conn, loggedInRegNum, selectedTitle);
            }
        }
        if(e.getSource()==newBtn) {
        	noteArea.setText("");
        }
    }
}

