package web.service;

/**
 * Business logic to handle login functions.
 */
public class LoginService {

    private static final String VALID_USERNAME = "ahsan";
    private static final String VALID_PASSWORD = "ahsan_pass";
    private static final String VALID_DOB = "2000-01-01";

    /**
     * Static method returns true for successful login, false otherwise.
     *
     * Authentication is successful only when username, password, and date of birth
     * all match the expected valid credentials.
     *
     * @param username user name entered from login form
     * @param password password entered from login form
     * @param dob date of birth entered from login form in yyyy-mm-dd format
     * @return true if all credentials are valid, otherwise false
     */
    public static boolean login(String username, String password, String dob) {

        if (username == null || password == null || dob == null) {
            return false;
        }

        username = username.trim();
        password = password.trim();
        dob = dob.trim();

        if (username.isEmpty() || password.isEmpty() || dob.isEmpty()) {
            return false;
        }

        return VALID_USERNAME.equals(username)
                && VALID_PASSWORD.equals(password)
                && VALID_DOB.equals(dob);
    }
}