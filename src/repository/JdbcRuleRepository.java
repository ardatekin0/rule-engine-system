package repository;

import dto.RuleDTO;
import infrastructure.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class JdbcRuleRepository implements RuleRepository {

    @Override
    public List<RuleDTO> getRuleByEventType(String eventType) {

        List<RuleDTO> rules = new ArrayList<>();

        String sql = "SELECT DISTINCT id, rule_name, event_type, is_active " +
                "FROM rules WHERE event_type = ? AND is_active = true";

        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;

        try {
            connection = DatabaseConnection.getInstance().getConnection();
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, eventType);

            resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                RuleDTO ruleDTO = new RuleDTO();
                ruleDTO.setId(resultSet.getInt("id"));
                ruleDTO.setRuleName(resultSet.getString("rule_name"));
                ruleDTO.setEventType(resultSet.getString("event_type"));
                ruleDTO.setActive(resultSet.getBoolean("is_active"));

                rules.add(ruleDTO);
            }

        }
        catch (Exception e) {
            System.err.println("Rule fetch error: " + e.getMessage());

        }
        finally {

            if (resultSet != null) {
                try {
                    resultSet.close();
                } catch (Exception e) {
                    System.err.println("ResultSet close error: " + e.getMessage());
                }
            }

            if (preparedStatement != null) {
                try {
                    preparedStatement.close();
                } catch (Exception e) {
                    System.err.println("PreparedStatement close error: " + e.getMessage());
                }
            }

            if (connection != null) {
                try {
                    connection.close();
                } catch (Exception e) {
                    System.err.println("Connection close error: " + e.getMessage());
                }
            }
        }

        return rules;
    }
}
