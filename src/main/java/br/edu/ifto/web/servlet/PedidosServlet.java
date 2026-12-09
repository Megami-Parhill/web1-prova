package br.edu.ifto.web.servlet;

import br.edu.ifto.web.dao.PedidoDAO;
import br.edu.ifto.web.model.CarrinhoSessao;
import br.edu.ifto.web.model.ItemCarrinho;
import br.edu.ifto.web.model.Usuario;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/pedidos")
public class PedidosServlet extends HttpServlet {
    private final PedidoDAO pedidoDAO = new PedidoDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        synchronized (session) {
            Usuario usuario = (Usuario) session.getAttribute("usuarioLogado");
            if (usuario == null) {
                response.sendRedirect(request.getContextPath() + "/login");
                return;
            }
            List<ItemCarrinho> carrinho = CarrinhoSessao.obter(session);
            if (carrinho.isEmpty()) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                        "O carrinho está vazio.");
                return;
            }
            try {
                int pedidoId = pedidoDAO.criarPedido(usuario.getId(), carrinho);
                carrinho.clear();
                response.sendRedirect(request.getContextPath()
                        + "/pedidos?pedidoId=" + pedidoId);
            } catch (SQLException | IllegalArgumentException e) {
                throw new ServletException("Não foi possível registrar o pedido.", e);
            }
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String pedidoId = request.getParameter("pedidoId");
        if (pedidoId != null) {
            try {
                int id = Integer.parseInt(pedidoId);
                if (id <= 0) {
                    response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                            "Número de pedido inválido.");
                    return;
                }
                request.setAttribute("pedidoId", id);
            } catch (NumberFormatException e) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                        "Número de pedido inválido.");
                return;
            }
        }
        request.getRequestDispatcher("/WEB-INF/views/pedido-confirmado.jsp")
                .forward(request, response);
    }
}
