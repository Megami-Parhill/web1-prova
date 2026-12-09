package br.edu.ifto.web.listener;

import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;
import javax.servlet.ServletContext;

public class SessoesListener implements HttpSessionListener {
    @Override
    public void sessionCreated(HttpSessionEvent event) {
        atualizarContador(event.getSession().getServletContext(), 1);
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent event) {
        atualizarContador(event.getSession().getServletContext(), -1);
    }

    private void atualizarContador(ServletContext context, int incremento) {
        synchronized (context) {
            Integer sessoesAtivas = (Integer) context.getAttribute("sessoesAtivas");
            int total = sessoesAtivas == null ? 0 : sessoesAtivas;
            context.setAttribute("sessoesAtivas", Math.max(0, total + incremento));
        }
    }
}
