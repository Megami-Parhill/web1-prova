package br.edu.ifto.web.dao;

import br.edu.ifto.web.model.ItemCarrinho;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class PedidoDAO {
    public int criarPedido(int usuarioId, List<ItemCarrinho> itens)
            throws SQLException {
        if (itens == null || itens.isEmpty()) {
            throw new IllegalArgumentException("Não é possível criar um pedido vazio.");
        }

        BigDecimal total = BigDecimal.ZERO;
        for (ItemCarrinho item : itens) {
            total = total.add(item.getSubtotal());
        }

        try (Connection connection = ConnectionFactory.getConnection()) {
            connection.setAutoCommit(false);
            try {
                int pedidoId;
                String pedidoSql = "INSERT INTO pedido (usuario_id, total) "
                        + "VALUES (?, ?) RETURNING id";
                try (PreparedStatement statement =
                             connection.prepareStatement(pedidoSql)) {
                    statement.setInt(1, usuarioId);
                    statement.setBigDecimal(2, total);
                    try (ResultSet result = statement.executeQuery()) {
                        if (!result.next()) {
                            throw new SQLException("O banco não retornou o ID do pedido.");
                        }
                        pedidoId = result.getInt(1);
                    }
                }

                String itemSql = "INSERT INTO pedido_item "
                        + "(pedido_id, produto_id, quantidade, preco_unitario) "
                        + "VALUES (?, ?, ?, ?)";
                try (PreparedStatement statement =
                             connection.prepareStatement(itemSql)) {
                    for (ItemCarrinho item : itens) {
                        statement.setInt(1, pedidoId);
                        statement.setInt(2, item.getProduto().getId());
                        statement.setInt(3, item.getQuantidade());
                        statement.setBigDecimal(4, item.getProduto().getPreco());
                        statement.addBatch();
                    }
                    statement.executeBatch();
                }
                connection.commit();
                return pedidoId;
            } catch (SQLException | RuntimeException e) {
                try {
                    connection.rollback();
                } catch (SQLException rollbackError) {
                    e.addSuppressed(rollbackError);
                }
                throw e;
            }
        }
    }
}
