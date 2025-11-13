package dk.kochroennow.middenheim_manager.dao.enums;

public enum UserRole {
    GAME_MASTER("Game Master"),
    PLAYER("Spiller");

    private final String displayName;

    UserRole(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getAuthority() {
        return "ROLE_" + this.name();
    }
}
