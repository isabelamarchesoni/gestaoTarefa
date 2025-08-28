package br.edu.fatecpg.gestao.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Banco {

    private static final String url = "jdbc:postgresql://localhost:5432/db_tarefa";  //final = constante
    private static final String user = "fatec";
    private static final String password = "fatec777";

    public static Connection conectar() throws SQLException {
        try{
            return DriverManager.getConnection(url, user, password);//tem q passar static nos atributos para n dar erro
        }catch (SQLException e) {
        System.err.println("Erro ao conectar ao banco: " + e.getMessage());
        throw e;
        }
    }
}
