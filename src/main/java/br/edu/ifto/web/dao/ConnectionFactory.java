package br.edu.ifto.web.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class ConnectionFactory {
    private ConnectionFactory() {
    }

    static {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException(
                    "Driver JDBC PostgreSQL não encontrado.", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        String url = env("DB_URL", "jdbc:postgresql://"
                + env("DB_HOST", "localhost") + ":"
                + env("DB_PORT", "5432") + "/"
                + env("DB_NAME", "loja_web"));
        return DriverManager.getConnection(
                url, env("DB_USER", "aluno"), env("DB_PASSWORD", "aluno123"));
    }

    private static String env(String name, String defaultValue) {
        String value = System.getenv(name);
        return value == null || value.trim().isEmpty() ? defaultValue : value;
    }

}
