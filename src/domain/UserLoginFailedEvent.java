package domain;

import java.util.Map;

public class UserLoginFailedEvent implements Event {

    private final String userId;
    private final int failedLoginCount;

    public UserLoginFailedEvent(String userId, int failedLoginCount) {
        this.userId = userId;
        this.failedLoginCount = failedLoginCount;
    }


    @Override
    public String getType() {
        return "USER_LOGIN_FAILED";
    }

    @Override
    public Map<String, Object> getData() {
        return Map.of(
                "userId", userId,
                "failedLoginCount", failedLoginCount
        );
    }

    public String getUserId() {
        return userId;
    }

    public int getFailedLoginCount() {
        return failedLoginCount;
    }
}