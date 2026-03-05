package memoranda.ui;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * Task 30: Verification and validation of users.
 * Simple credential check for now.
 * (Task 31 will hook login into user-specific data loading.)
 */
public final class AuthService {

    // Demo users. Replace/extend later if needed.
    private static final Map<String, String> USERS;
    static {
        Map<String, String> m = new HashMap<>();
        m.put("admin", "admin");
        m.put("user", "password");
        USERS = Collections.unmodifiableMap(m);
    }

    private AuthService() { }

    /** Basic non-empty validation. */
    public static boolean isInputValid(String username, String password) {
        return username != null && !username.trim().isEmpty()
            && password != null && !password.isEmpty();
    }

    /** Returns true if username exists and password matches. */
    public static boolean verify(String username, String password) {
        if (!isInputValid(username, password)) return false;
        String expected = USERS.get(username.trim());
        return expected != null && expected.equals(password);
    }
    
private static String currentUser = null;

public static void setCurrentUser(String username) {
    currentUser = username;
}

public static String getCurrentUser() {
    return currentUser;
}

public static boolean isOwner() {
    return currentUser != null && currentUser.equalsIgnoreCase("admin");
}
}

