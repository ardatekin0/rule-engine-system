package engine;

import domain.Event;
import domain.Rule;

import java.util.ArrayList;
import java.util.List;

public class RuleEngine {

    private List<Rule> rules = new ArrayList<>();

    public void process(Event event){
        for (Rule rule : rules){
            rule.execute(event);
        }
    }

    public void addRule(Rule rule){
        rules.add(rule);
    }
}
