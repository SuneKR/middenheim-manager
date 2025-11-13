package dk.kochroennow.middenheim_manager.dao.enums;

public enum AuthorType {
    GM("Game Master"),
    NPC("Non-Player Character"),
    PLAYER("Spiller");

    private final String displayName;

    AuthorType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
