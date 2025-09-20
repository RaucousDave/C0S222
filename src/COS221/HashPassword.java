package COS221;

import java.security.MessageDigest;

class HashPassword {
public static String hashedPassword(String password){
		try {
			MessageDigest md = MessageDigest.getInstance("SHA-256");
			byte[] hashBytes = md.digest(password.getBytes());
			StringBuilder sb = new StringBuilder();
			for(byte b: hashBytes){
				sb.append(String.format("%02x", b));
			}
			return sb.toString();
		} catch (Exception e) {
			System.out.println(e);
		}
		return null;
	}
}
