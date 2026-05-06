package web.service;

/**
 * Business logic to handle login functions.
 * 
 * @author Ahsan.
 */
public class LoginService {

	/**
	 * Static method returns true for successful login, false otherwise.
	 * @param username
	 * @param password
	 * @return
	 */
	public static boolean login(String username, String password, String dob) {

	    if (username == null || password == null || dob == null) {
	        return false;
	    }

	    if (username.trim().isEmpty() || password.trim().isEmpty() || dob.trim().isEmpty()) {
	        return false;
	    }

	    if (!dob.matches("\\d{4}-\\d{2}-\\d{2}")) {
	        return false;
	    }

	    if ("palak".equals(username) 
	            && "palak_pass".equals(password) 
	            && "2005-12-06".equals(dob)) {
	        return true;
	    }

	    return false;
	}
	
	
}
