package COS221;

import java.sql.*;
import java.util.*;

public class NotesDAO {
    
    public static java.util.List<String> loadNotes(Connection conn, String regnum, HashMap<String, String> notesMap) {
        java.util.List<String> titles = new ArrayList<>();
        
        try {
            String query = "SELECT title, content FROM notes WHERE reg_number = ?";
            PreparedStatement pst = conn.prepareStatement(query);
            pst.setString(1, regnum);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                String title = rs.getString("title");
                String content = rs.getString("content");
                titles.add(title);
                notesMap.put(title, content);
            }
            System.out.println("Query: "+ query);
        } catch (Exception e) {
            System.out.println(e);
        }
        return titles;
    }

    public static void saveNote(Connection conn, String regnum, String title, String content) {
        try {
            // If note with same title exists for this user → update, else insert
            String check = "SELECT id FROM notes WHERE reg_number=? AND title=?";
            PreparedStatement checkStmt = conn.prepareStatement(check);
            checkStmt.setString(1, regnum);
            checkStmt.setString(2, title);
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
                int id = rs.getInt("id");
                String update = "UPDATE notes SET content=?, updated_at=NOW() WHERE id=?";
                PreparedStatement pst = conn.prepareStatement(update);
                pst.setString(1, content);
                pst.setInt(2, id);
                pst.executeUpdate();
                System.out.println("Note saved succesfully");
            } else {
                String insert = "INSERT INTO notes(reg_number, title, content) VALUES (?, ?, ?)";
                PreparedStatement pst = conn.prepareStatement(insert);
                pst.setString(1, regnum);
                pst.setString(2, title);
                pst.setString(3, content);
                pst.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void deleteNote(Connection conn, String regnum, String title) {
        try {
            String query = "DELETE FROM notes WHERE reg_number=? AND title=?";
            PreparedStatement pst = conn.prepareStatement(query);
            pst.setString(1, regnum);
            pst.setString(2, title);
            pst.executeUpdate();
            System.out.println("Note deleted successfully");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void createNoteTable(Connection conn) {
    	String query = "create table if not exists notes (" + "id serial primary key, " + "reg_number VARCHAR(50) REFERENCES Students(reg_number), " + "title text not null, " + "content text not null, " + "created_at TIMESTAMP DEFAULT NOW(), " + "updated_at TIMESTAMP DEFAULT NOW()" + ")";
    	
    	try(Statement stmt = conn.createStatement()) {
    		stmt.execute(query);
    		System.out.println("Note table has been successfully created");
    	}
    	catch(Exception e) {
    		System.out.println(e);
    	}
    	
    		
   
    		
    	
    }
}
