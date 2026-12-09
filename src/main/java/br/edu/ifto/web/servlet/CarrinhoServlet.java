package br.edu.ifto.web.servlet;

import br.edu.ifto.web.model.CarrinhoSessao;
import br.edu.ifto.web.model.ItemCarrinho;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@WebServlet("/carrinho")
public class CarrinhoServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        List<ItemCarrinho> carrinho = CarrinhoSessao.copiar(session);
        int quantidadeTotal = 0;
        BigDecimal valorTotal = BigDecimal.ZERO;
        for (ItemCarrinho item : carrinho) {
            quantidadeTotal += item.getQuantidade();
            valorTotal = valorTotal.add(item.getSubtotal());
        }
        request.setAttribute("itensCarrinho", carrinho);
        request.setAttribute("quantidadeTotal", quantidadeTotal);
        request.setAttribute("valorTotal", valorTotal);
        request.getRequestDispatcher("/WEB-INF/views/carrinho.jsp")
                .forward(request, response);
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        HttpSession session = request.getSession(false);
        if (session != null) {
            CarrinhoSessao.limpar(session);
        }
        response.setStatus(HttpServletResponse.SC_NO_CONTENT);
    }
}
