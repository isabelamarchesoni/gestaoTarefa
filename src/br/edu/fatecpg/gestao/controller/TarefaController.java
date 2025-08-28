package br.edu.fatecpg.gestao.controller;

import br.edu.fatecpg.gestao.model.Banco;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class TarefaController {
    public String inserirTarefa(int id_tarefa, String nm_tarefa, boolean ic_status) {
        String query = "INSERT INTO tb_tarefa(id_tarefa, nm_tarefa, ic_status) VALUES(?,?,?)";
        try (var conexao = Banco.conectar()) {
            PreparedStatement stmt = conexao.prepareStatement(query);
            stmt.setInt(1, id_tarefa);
            stmt.setString(2, nm_tarefa);
            stmt.setBoolean(3, ic_status);
            stmt.execute();
            return "Tarefa Inserida com Sucesso!";

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public String deletarTarefa(int id_tarefa){
        String query = "DELETE FROM tb_tarefa WHERE id = ? ";
        try (var conexao = Banco.conectar()) {
            PreparedStatement stmt = conexao.prepareStatement(query);
            stmt.setInt(1, id_tarefa);
            stmt.execute();
            return "Tarefa Apagada com Sucesso!";
        }catch(SQLException e){
            throw new RuntimeException();
        }

    }

    public String editarTarefa(String nm_tarefa, boolean ic_status){
        String query = "UPDATE tb_tarefa SET nm_tarefa = ?, ic_status = ? WHERE id_tarefa = ?";
        try (var conexao = Banco.conectar()) {
            PreparedStatement stmt = conexao.prepareStatement(query);
            stmt.setString(1, nm_tarefa);
            stmt.setBoolean(2,ic_status);
            stmt.execute();
            return "Sua tarefa foi atualizada!";
        }catch(SQLException e){
            throw new RuntimeException();
        }
    }
}