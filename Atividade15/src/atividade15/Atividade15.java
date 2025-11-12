package atividade15;

import java.sql.*;

public class Atividade15 {
    String url = "jdbc:mysql://localhost:3306/escola";
    String usuario = "root";
    String senha = "";

    public void inserirDados(String nome,int idade)
    {
        
        String sql = "INSERT INTO alunos (nome, idade) VALUES (?, ?)";
        
        try (Connection conexao = DriverManager.getConnection(url, usuario, senha);

            PreparedStatement ps = conexao.prepareStatement(sql)) {

            ps.setString(1, nome);
            ps.setDouble(2, idade);
            ps.executeUpdate();

            System.out.println("Registros inseridos com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao acessar o banco: " + e.getMessage());
        }
    }
    
    public void atualizarDados(int id, String nome, int idade)
    {
        String sql = "UPDATE alunos SET nome = ?, idade = ? WHERE id = ?";

        try (Connection conexao = DriverManager.getConnection(url, usuario, senha);
             PreparedStatement ps = conexao.prepareStatement(sql)) {

            ps.setString(1, nome);
            ps.setInt(2, idade);
            ps.setInt(3, id);

            int linhas = ps.executeUpdate();
            if (linhas > 0)
                System.out.println("Nome atualizado com sucesso");
            else
                System.out.println("Nenhum aluno encontrado com esse ID");

        } catch (SQLException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
    
    public ResultSet listarAlunos() {
    String sql = "SELECT * FROM alunos";
    try {
        Connection conexao = DriverManager.getConnection(url, usuario, senha);
        PreparedStatement ps = conexao.prepareStatement(sql);
        return ps.executeQuery();
    } catch (SQLException e) {
        System.out.println("Erro ao listar alunos: " + e.getMessage());
        return null;
    }
}
    
    public static void main(String[] args) {
        // TODO code application logic here
    }
    
}
