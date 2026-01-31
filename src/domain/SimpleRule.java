package domain;

import domain.Action;
import domain.Condition;
import domain.Event;
import domain.Rule;

import java.util.ArrayList;
import java.util.List;


public class SimpleRule implements Rule {

    private Condition condition;
    private List<Action> actions = new ArrayList<>();


    @Override
    public void execute(Event event) {
        if (condition != null && condition.evaluate(event)) {
            for(Action action : actions) {
                action.execute(event);
            }
        }
    }

    @Override
    public void addAction(Action action) {
        actions.add(action);
        System.out.println("Added action!");
    }

    @Override
    public void setCondition(Condition condition) {
        this.condition = condition;
    }
}
