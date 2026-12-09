package br.edu.ifto.web.listener;

import br.edu.ifto.web.dao.DatabaseInitializer;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import java.io.IOException;
import java.sql.SQLException;
import java.util.Date;

public class AplicacaoListener implements ServletContextListener {
    @Override
    public void contextInitialized(ServletContextEvent event) {
        event.getServletContext().setAttribute("inicioAplicacao", new Date());
        event.getServletContext().setAttribute("sessoesAtivas", 0);
        try {
            DatabaseInitializer.initialize();
            event.getServletContext().log("Conexão com PostgreSQL validada.");
        } catch (SQLException | IOException e) {
            event.getServletContext().log(
                    "Falha ao inicializar/verificar o PostgreSQL.", e);
            throw new IllegalStateException(
                    "Não foi possível inicializar o banco de dados PostgreSQL.", e);
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent event) {
    }
}
