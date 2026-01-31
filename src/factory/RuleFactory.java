package factory;

import domain.Action;
import domain.Condition;
import domain.Rule;
import domain.SimpleRule;
import dto.ActionDTO;
import dto.ConditionDTO;
import dto.RuleDTO;

import java.util.List;

public class RuleFactory {

    private final ActionFactory actionFactory;
    private final ConditionFactory conditionFactory;

    public RuleFactory(ActionFactory actionFactory, ConditionFactory conditionFactory) {
        this.actionFactory = actionFactory;
        this.conditionFactory = conditionFactory;
    }

    public Rule createRule(RuleDTO ruleDTO, List<ActionDTO> actionDTOs, ConditionDTO conditionDTO) {
        SimpleRule rule = new SimpleRule();

        Condition condition = conditionFactory.createCondition(conditionDTO);
        rule.setCondition(condition);
        for (ActionDTO actionDto : actionDTOs) {
            Action action = actionFactory.createAction(actionDto);
            rule.addAction(action);
        }
        return rule;
    }
}
