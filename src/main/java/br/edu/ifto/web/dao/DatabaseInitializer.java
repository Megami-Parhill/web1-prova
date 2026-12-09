package br.edu.ifto.web.dao;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public final class DatabaseInitializer {
    private DatabaseInitializer() {
    }

    public static void initialize() throws SQLException, IOException {
        InputStream resource = DatabaseInitializer.class
                .getClassLoader().getResourceAsStream("db/init.sql");
        if (resource == null) {
            throw new IOException("O script db/init.sql não foi encontrado.");
        }

        StringBuilder script = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(resource, StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                script.append(line).append('\n');
            }
        }

        try (Connection connection = ConnectionFactory.getConnection();
             Statement statement = connection.createStatement()) {
            for (String sql : script.toString().split(";")) {
                if (!sql.trim().isEmpty()) {
                    statement.execute(sql);
                }
            }
        }
    }
}
