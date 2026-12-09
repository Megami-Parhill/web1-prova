package br.edu.ifto.web.dao;

import br.edu.ifto.web.model.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Locale;

public class UsuarioDAO {
    public Usuario autenticar(String email, String senha) throws SQLException {
        String sql = "SELECT id, nome, email, senha FROM usuario "
                + "WHERE LOWER(email) = LOWER(?) AND ativo = TRUE";
        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, email);
            try (ResultSet result = statement.executeQuery()) {
                if (!result.next()
                        || !PasswordHasher.matches(senha, result.getString("senha"))) {
                    return null;
                }
                return new Usuario(result.getInt("id"),
                        result.getString("nome"), result.getString("email"));
            }
        }
    }

    public Usuario cadastrar(String nome, String email, String senha)
            throws SQLException {
        String normalizedEmail = email.toLowerCase(Locale.ROOT);
        String sql = "INSERT INTO usuario (nome, email, senha, ativo) "
                + "VALUES (?, ?, ?, TRUE)";
        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement statement = connection.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {
            statement.setString(1, nome);
            statement.setString(2, normalizedEmail);
            statement.setString(3, PasswordHasher.hash(senha));
            statement.executeUpdate();
            try (ResultSet keys = statement.getGeneratedKeys()) {
                if (!keys.next()) {
                    throw new SQLException("O banco não retornou o ID da conta criada.");
                }
                return new Usuario(keys.getInt(1), nome, normalizedEmail);
            }
        }
    }
}
