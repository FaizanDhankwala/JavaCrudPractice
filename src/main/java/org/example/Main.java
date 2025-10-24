package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    static final String JDBC_URL= "jdbc:postgresql://localhost:5432/TODO?currentSchema=public&user=postgres&password=password";

    static void main() throws Exception {

        var connection= DriverManager.getConnection(JDBC_URL);
        //createTable(connection);
        CreateOperation(connection);
        retreiveOperation(connection);

        var updateSql= "update SIGMA set name= ? where name= 'Learn Spring!!!'";
        var preparedStatement= connection.prepareStatement(updateSql);
        preparedStatement.setString(1, "Learn Spring Boot!!!");
        preparedStatement.execute();
        System.out.println("Record Updated!");

        var deleteSql= "DELETE FROM SIGMA";
        var statement= connection.createStatement();
        statement.execute(deleteSql);
        System.out.println("Record Deleted!");
    }




    private static void retreiveOperation(Connection connection) throws SQLException {
        var selectSql= "select * from SIGMA";
        var statement= connection.createStatement();
        var resultSet= statement.executeQuery(selectSql);
        while(resultSet.next()){
            System.out.println(resultSet.getString("name"));
        }
    }

    private static void CreateOperation(Connection connection) throws SQLException {
        var insertSql= "insert into SIGMA (name) values (?) ";
        var preparedStatement= connection.prepareStatement(insertSql);
        preparedStatement.setString(1, "Learn Mojo");
        preparedStatement.execute();
        System.out.println("Record Created!");
    }

    private static void createTable(Connection connection) throws SQLException {
        var statement= connection.createStatement();
        var createTableStatement= "CREATE TABLE SIGMA ( id SERIAL PRIMARY KEY, name VARCHAR(255))";
        statement.executeUpdate(createTableStatement);
        System.out.println("Table created successfully");
    }
}

