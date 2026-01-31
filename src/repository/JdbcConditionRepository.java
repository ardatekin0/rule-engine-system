package repository;

import dto.ConditionDTO;
import infrastructure.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


public class JdbcConditionRepository implements ConditionRepository {
    @Override
    public ConditionDTO getConditionByRuleId(int ruleId) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        ConditionDTO conditionDTO = null;

        try{

            String sql = " SELECT id, rule_id, condition_type, condition_value " +
                    " FROM conditions " +
                    " WHERE rule_id = ? " ;

            connection = DatabaseConnection.getInstance().getConnection();
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, ruleId);

            resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                conditionDTO = new ConditionDTO();
                conditionDTO.setId(resultSet.getInt("id"));
                conditionDTO.setRuleId(resultSet.getInt("rule_id"));
                conditionDTO.setType(resultSet.getString("condition_type"));
                conditionDTO.setValue(resultSet.getString("condition_value"));
            }

        }
        catch(Exception e){
            System.err.println("Database connection error: " +  e.getMessage());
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
        return conditionDTO;
    }
}
