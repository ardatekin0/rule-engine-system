package repository;

import dto.ActionDTO;
import infrastructure.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class JdbcActionRepository implements ActionRepository {
    @Override
    public List<ActionDTO> getActionByRuleID(int ruleID) {
        List<ActionDTO> actions = new ArrayList<>();
        Set<Integer> addedActionIds = new HashSet<>();

        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;


        try{

            String sql ="SELECT DISTINCT id, rule_id, action_type, action_order, params " +
                    "FROM actions " +
                    "WHERE rule_id = ? " +
                    "ORDER BY action_order ASC";

            connection = DatabaseConnection.getInstance().getConnection();
            preparedStatement = connection.prepareStatement(sql);

            preparedStatement.setInt(1, ruleID);

            resultSet = preparedStatement.executeQuery();

            while(resultSet.next()){
                int actionId = resultSet.getInt("id");
                if (addedActionIds.contains(actionId)) continue;
                addedActionIds.add(actionId);

                ActionDTO actionDTO = new ActionDTO();
                actionDTO.setId(resultSet.getInt("id"));
                actionDTO.setRuleId(resultSet.getInt("rule_id"));
                actionDTO.setType(resultSet.getString("action_type"));
                actionDTO.setActionOrder(resultSet.getInt("action_order"));
                actionDTO.setParams(resultSet.getString("params"));
                actions.add(actionDTO);
            }

        }
        catch (Exception e){
            System.err.println("Database connection error: " + e.getMessage());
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
        return actions;
    }
}
