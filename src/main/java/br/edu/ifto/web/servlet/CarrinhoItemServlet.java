package br.edu.ifto.web.servlet;

import br.edu.ifto.web.dao.ProdutoDAO;
import br.edu.ifto.web.model.CarrinhoSessao;
import br.edu.ifto.web.model.Produto;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/carrinho/itens")
public class CarrinhoItemServlet extends HttpServlet {
    private final ProdutoDAO produtoDAO = new ProdutoDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String idTexto = request.getParameter("id");
        try {
            int id = Integer.parseInt(idTexto);
            if (id <= 0) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "ID inválido.");
                return;
            }
            Produto produto = produtoDAO.buscarPorId(id);
            if (produto == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND,
                        "Produto não encontrado.");
                return;
            }
            CarrinhoSessao.adicionar(request.getSession(), produto);
            response.sendRedirect(request.getContextPath() + "/carrinho");
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "ID inválido.");
        } catch (SQLException e) {
            throw new ServletException(
                    "Não foi possível adicionar o produto ao carrinho.", e);
        }
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String idTexto = request.getParameter("id");
        if (idTexto == null) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "Informe o id na query string.");
            return;
        }
        try {
            int id = Integer.parseInt(idTexto);
            if (id <= 0) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "ID inválido.");
                return;
            }
            CarrinhoSessao.remover(request.getSession(), id);
            response.setStatus(HttpServletResponse.SC_NO_CONTENT);
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "ID inválido.");
        }
    }
}
