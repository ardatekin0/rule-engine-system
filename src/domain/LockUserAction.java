package domain;

public class LockUserAction implements Action {

    @Override
    public void execute(Event event) {
        System.out.println("Locking user: " + event.getData().get("userId"));
        System.out.println("User locked!");
    }
}
