/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;


import Model.Projeto;
import Model.Tarefa;
import java.sql.*;
import java.util.ArrayList;

public class TarefaDAO {
    
     private final Connection connection;

    public TarefaDAO(Connection connection) {
        this.connection = connection;
    }
    
    public void insert(Tarefa tarefa) throws SQLException{
        String sql = "insert into tarefas(projetoid, descricao, status, dataconclusao) values (?, ?, ?, ?);";
        PreparedStatement stmt = connection.prepareStatement(sql);
        
        stmt.setInt(1, tarefa.getProjetoId());
        stmt.setString(2, tarefa.getDescricao());
        stmt.setString(3, tarefa.getStatus());
        stmt.setDate(4, new java.sql.Date(tarefa.getDataConclusao().getTime()));
        stmt.execute();
        connection.close();
        
    }

    public ArrayList<Tarefa> select() throws SQLException {
        String sql = "SELECT * FROM tarefas;";
        PreparedStatement stmt = connection.prepareStatement(sql);

        ResultSet resultSet = stmt.executeQuery();

        ArrayList<Tarefa> tarefas = new ArrayList<>();

        while (resultSet.next()) {
            Tarefa tarefa = new Tarefa(
                resultSet.getInt("id"),
                resultSet.getInt("projetoid"),
                resultSet.getString("descricao"),
                resultSet.getString("status"),
                resultSet.getDate("dataconclusao")
            );
            tarefas.add(tarefa);
        }

        resultSet.close();
        stmt.close();

        return tarefas;
    }

    public void delete(Tarefa tarefa) throws SQLException{
        String sql = "delete from tarefas where id = ?";
        PreparedStatement stmt = connection.prepareStatement(sql);
        
        stmt.setInt(1, tarefa.getId());
        stmt.execute();
    }
    
    public void update(Tarefa tarefa) throws SQLException{
        String sql = "update tarefas set projetoid = ?, descricao = ?, status = ?, dataconclusao = ? where id = ?";
        PreparedStatement stmt = connection.prepareStatement(sql);
        
        stmt.setInt(1, tarefa.getProjetoId());
        stmt.setString(2, tarefa.getDescricao());
        stmt.setString(3, tarefa.getStatus());
        stmt.setDate(4, new java.sql.Date(tarefa.getDataConclusao().getTime()));
        stmt.setInt(5, tarefa.getId());
        stmt.execute();
    }
}
