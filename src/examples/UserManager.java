package examples;

public class UserManager {

    // User data
    private Map<String, String> users = new HashMap<>(); // username -> password
    private Map<String, String> emails = new HashMap<>(); // username -> email

    // Logging
    private List<String> auditLog = new ArrayList<>();

    // Permissions
    private Map<String, Set<String>> roles = new HashMap<>(); // username -> roles

    public void registerUser(String username, String password, String email) {
        users.put(username, password);
        emails.put(username, email);
        auditLog.add("Registered user: " + username);
    }

    public boolean login(String username, String password) {
        boolean success = password.equals(users.get(username));
        auditLog.add("Login attempt by " + username + " success=" + success);
        return success;
    }

    public void assignRole(String username, String role) {
        roles.computeIfAbsent(username, u -> new HashSet<>()).add(role);
        auditLog.add("Assigned role " + role + " to " + username);
    }

    public boolean hasRole(String username, String role) {
        return roles.getOrDefault(username, Collections.emptySet()).contains(role);
    }

    public void printAuditLog() {
        for (String entry : auditLog) {
            System.out.println(entry);
        }
    }

    // More methods mixing authentication, logging, and authorization...
}
