package dto;

public class ActionDTO {

    private int id;
    private int ruleId;
    private String type;
    private int actionOrder;
    private String params;

    public ActionDTO(int id, int ruleId, String type, int actionOrder, String params) {
        this.id = id;
        this.ruleId = ruleId;
        this.type = type;
        this.actionOrder = actionOrder;
        this.params = params;
    }
    public ActionDTO() {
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
    public int getActionOrder() {
        return actionOrder;
    }
    public void setActionOrder(int actionOrder) {
        this.actionOrder = actionOrder;
    }
    public String getParams() {
        return params;
    }
    public void setParams(String params) {
        this.params = params;
    }

}
