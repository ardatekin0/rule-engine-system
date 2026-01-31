import domain.*;
import dto.ActionDTO;
import dto.ConditionDTO;
import dto.RuleDTO;
import engine.RuleEngine;
import factory.ActionFactory;
import factory.ConditionFactory;
import factory.RuleFactory;
import repository.JdbcActionRepository;
import repository.JdbcConditionRepository;
import repository.JdbcRuleRepository;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        JdbcRuleRepository ruleRepo  = new JdbcRuleRepository();
        JdbcActionRepository actionRepo = new JdbcActionRepository();
        JdbcConditionRepository conditionRepo = new JdbcConditionRepository();

        ActionFactory  actionFactory = new ActionFactory();
        ConditionFactory conditionFactory = new ConditionFactory();
        RuleFactory ruleFactory = new RuleFactory(actionFactory, conditionFactory);

        RuleEngine engine = new RuleEngine();

        List<RuleDTO> ruleDTOs = ruleRepo.getRuleByEventType("USER_LOGIN_FAILED");

        for(RuleDTO ruleDTO : ruleDTOs){
            ConditionDTO conditionDTO = conditionRepo.getConditionByRuleId(ruleDTO.getId());
            if(conditionDTO == null){
                System.err.println("Condition not found for ruleId: " + ruleDTO.getId());
                continue;
            }

            List<ActionDTO> actionDTOs = actionRepo.getActionByRuleID(ruleDTO.getId());
            if(actionDTOs == null || actionDTOs.isEmpty()){
                System.err.println("Actions not found for ruleId: " + ruleDTO.getId());
                continue;
            }

            Rule rule = ruleFactory.createRule(ruleDTO, actionDTOs, conditionDTO);

            engine.addRule(rule);
        }

        Event loginFailedEvent = new UserLoginFailedEvent("user1",4);
        engine.process(loginFailedEvent);

    }
}