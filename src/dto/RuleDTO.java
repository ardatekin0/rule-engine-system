package dto;

public class RuleDTO {

    private int id;
    private String ruleName;
    private String eventType;
    private boolean isActive;

    public RuleDTO(int id, String ruleName, String eventType, boolean isActive) {
        this.id = id;
        this.ruleName = ruleName;
        this.eventType = eventType;
        this.isActive = isActive;
    }

    public RuleDTO() {
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getRuleName() {
        return ruleName;
    }
    public void setRuleName(String ruleName) {
        this.ruleName = ruleName;
    }
    public String getEventType() {
        return eventType;
    }
    public void setEventType(String eventType) {
        this.eventType = eventType;
    }
    public boolean isActive() {
        return isActive;
    }
    public void setActive(boolean active) {
        isActive = active;
    }


}
