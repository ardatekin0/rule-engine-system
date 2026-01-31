package domain;
import domain.Event;

public interface Condition {

    boolean evaluate(Event event);
}
