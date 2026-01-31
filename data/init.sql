CREATE DATABASE IF NOT EXISTS rule_engine_system;
USE rule_engine_system;


CREATE TABLE IF NOT EXISTS rules (
    id INT AUTO_INCREMENT PRIMARY KEY,
    rule_name VARCHAR(255) NOT NULL,
    event_type VARCHAR(255) NOT NULL,
    is_active TINYINT(1) DEFAULT 1
    );

CREATE TABLE IF NOT EXISTS conditions (
    id INT AUTO_INCREMENT PRIMARY KEY,
    rule_id INT NOT NULL,
    condition_type VARCHAR(255) NOT NULL,
    condition_value VARCHAR(255),
    FOREIGN KEY (rule_id) REFERENCES rules(id)
    );

CREATE TABLE IF NOT EXISTS actions (
    id INT AUTO_INCREMENT PRIMARY KEY,
    rule_id INT NOT NULL,
    action_type VARCHAR(255) NOT NULL,
    action_order INT NOT NULL,
    params VARCHAR(255),
    FOREIGN KEY (rule_id) REFERENCES rules(id)
    );


INSERT INTO rules (id, rule_name, event_type, is_active) VALUES
    (1, 'User Lock Rule', 'USER_LOGIN_FAILED', 1);

INSERT INTO conditions (id, rule_id, condition_type, condition_value) VALUES
    (1, 1, 'USER_LOGIN_FAILED', '3');

INSERT INTO actions (id, rule_id, action_type, action_order, params) VALUES
    (1, 1, 'LOCK_USER', 1, NULL),
    (2, 1, 'SEND_NOTIFICATION', 2, 'Your account has been locked due to 3 failed login attempts.');