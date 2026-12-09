package br.edu.ifto.web.dao;

import br.edu.ifto.web.model.Produto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO {
    public List<Produto> listarTodos() throws SQLException {
        String sql = "SELECT id, nome, descricao, preco FROM produto "
                + "WHERE ativo = TRUE ORDER BY id";
        List<Produto> produtos = new ArrayList<>();
        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                produtos.add(mapearProduto(result));
            }
        }
        return produtos;
    }

    public Produto buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, nome, descricao, preco FROM produto "
                + "WHERE id = ? AND ativo = TRUE";
        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            try (ResultSet result = statement.executeQuery()) {
                return result.next() ? mapearProduto(result) : null;
            }
        }
    }

    private Produto mapearProduto(ResultSet result) throws SQLException {
        return new Produto(result.getInt("id"), result.getString("nome"),
                result.getString("descricao"), result.getBigDecimal("preco"));
    }
}
