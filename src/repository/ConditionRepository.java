package repository;

import dto.ConditionDTO;

import java.util.List;

public interface ConditionRepository {

    ConditionDTO getConditionByRuleId(int ruleId);
}
