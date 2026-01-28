package examples;

public class UserRepository {
    private final Map<String, String> users = new HashMap<>();
    private final Map<String, String> emails = new HashMap<>();

    public void addUser(String username, String password, String email) {
        users.put(username, password);
        emails.put(username, email);
    }

    public boolean isValidCredentials(String username, String password) {
        return password.equals(users.get(username));
    }

    public String getEmail(String username) {
        return emails.get(username);
    }
}

public class RoleService {
    private final Map<String, Set<String>> roles = new HashMap<>();

    public void assignRole(String username, String role) {
        roles.computeIfAbsent(username, u -> new HashSet<>()).add(role);
    }

    public boolean hasRole(String username, String role) {
        return roles.getOrDefault(username, Collections.emptySet()).contains(role);
    }
}

public class AuditLogger {
    private final List<String> auditLog = new ArrayList<>();

    public void log(String message) {
        auditLog.add(message);
    }

    public void printAuditLog() {
        auditLog.forEach(System.out::println);
    }
}

public class UserService {
    private final UserRepository userRepository = new UserRepository();
    private final RoleService roleService = new RoleService();
    private final AuditLogger auditLogger = new AuditLogger();

    public void registerUser(String username, String password, String email) {
        userRepository.addUser(username, password, email);
        auditLogger.log("Registered user: " + username);
    }

    public boolean login(String username, String password) {
        boolean success = userRepository.isValidCredentials(username, password);
        auditLogger.log("Login attempt by " + username + " success=" + success);
        return success;
    }

    public void assignRole(String username, String role) {
        roleService.assignRole(username, role);
        auditLogger.log("Assigned role " + role + " to " + username);
    }

    public boolean hasRole(String username, String role) {
        return roleService.hasRole(username, role);
    }

    public void printAuditLog() {
        auditLogger.printAuditLog();
    }
}

