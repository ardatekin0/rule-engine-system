package repository;

import dto.RuleDTO;

import java.util.List;

public interface RuleRepository {

    List<RuleDTO> getRuleByEventType(String eventType);
}
