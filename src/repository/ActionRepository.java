package repository;

import dto.ActionDTO;

import java.util.List;

public interface ActionRepository {

    List<ActionDTO> getActionByRuleID(int ruleID);

}
