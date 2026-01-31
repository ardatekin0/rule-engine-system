package domain;

import java.util.Map;

public class LogFailedLoginAction implements Action {
    @Override
    public void execute(Event event) {
        Map<String, Object> data = event.getData();
        String userId = (String) data.get("userId");

        System.out.println("Logging failed login for user: " + userId);
    }
}
