package domain;
import domain.Condition;

public interface Rule {

    void execute(Event event);
    void addAction(Action action);               //Yeni action ekleme
    void setCondition(Condition condition);      //Condition ekleme veya güncelleme
}
