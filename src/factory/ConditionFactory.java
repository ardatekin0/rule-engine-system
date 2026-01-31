package factory;

import domain.Condition;
import domain.UserLoginFailedCondition;
import dto.ConditionDTO;

public class ConditionFactory {

    public Condition createCondition(ConditionDTO conditionDTO) {

        String type = conditionDTO.getType();

        if("USER_LOGIN_FAILED".equals(type) || "FAILED_LOGIN_COUNT".equals(type)){
            int limit = Integer.parseInt(conditionDTO.getValue());
            return new UserLoginFailedCondition(limit);
        }

        throw new IllegalArgumentException("Unknown condition type: " + type);
    }
}