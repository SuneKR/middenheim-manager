package dk.kochroennow.middenheim_manager.dao.enums;

public enum RelationType {
    FAMILY("Familie", "#FF6B6B"),
    FRIEND("Ven", "#4ECDC4"),
    ENEMY("Fjende", "#FF0000"),
    BUSINESS("Forretning", "#95E1D3"),
    ROMANTIC("Romantisk", "#FF69B4"),
    MENTOR("Mentor", "#9B59B6"),
    RIVAL("Rival", "#FF8C00"),
    ALLY("Allieret", "#3498DB"),
    SERVANT("Tjener", "#7F8C8D"),
    MASTER("Herre", "#2C3E50"),
    UNKNOWN("Ukendt", "#95A5A6"),
    CUSTOM("Brugerdefineret", "#34495E");

    private final String displayName;
    private final String defaultColor;

    RelationType(String displayName, String defaultColor) {
        this.displayName = displayName;
        this.defaultColor = defaultColor;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getDefaultColor() {
        return defaultColor;
    }
}
