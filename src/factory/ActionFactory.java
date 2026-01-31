package factory;

import domain.Action;
import domain.LockUserAction;
import domain.SendNotificationAction;
import dto.ActionDTO;

public class ActionFactory {

    public Action createAction(ActionDTO actionDTO) {
        String type = actionDTO.getType();

        if("SEND_NOTIFICATION".equals(type)){
            return new SendNotificationAction(actionDTO.getParams());
        }
        else if("LOCK_USER".equals(type)){
            return new LockUserAction();
        }

        throw new IllegalArgumentException("Unknown action type: " + type);
    }
}
