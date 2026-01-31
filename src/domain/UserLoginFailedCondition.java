package domain;

import java.util.Map;

public class UserLoginFailedCondition implements Condition {

    private final int limit;

    public UserLoginFailedCondition(int limit) {
        this.limit = limit;
    }

    @Override
    public boolean evaluate(Event event) {
        Map<String, Object> data = event.getData();

        int failedLoginCount = (Integer) data.getOrDefault("failedLoginCount",0);
        return  failedLoginCount >= limit;
    }
}