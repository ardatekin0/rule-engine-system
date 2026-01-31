package dto;

public class ConditionDTO {

    private int id;
    private int ruleId;
    private String type;
    private String value;

    public  ConditionDTO(int id, int ruleId, String type, String value) {
        this.id = id;
        this.ruleId = ruleId;
        this.type = type;
        this.value = value;
    }
    public ConditionDTO() {
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public int getRuleId() {
        return ruleId;
    }
    public void setRuleId(int ruleId) {
        this.ruleId = ruleId;
    }
    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }
    public String getValue() {
        return value;
    }
    public void setValue(String value) {
        this.value = value;
    }
}
