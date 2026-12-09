package br.edu.ifto.web.servlet;

import br.edu.ifto.web.dao.UsuarioDAO;
import br.edu.ifto.web.model.Usuario;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.Locale;
import java.util.regex.Pattern;

@WebServlet("/cadastro")
public class CadastroServlet extends HttpServlet {
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");
    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/views/cadastro.jsp")
                .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String nome = request.getParameter("nome");
        String email = request.getParameter("email");
        String senha = request.getParameter("senha");
        String confirmacao = request.getParameter("confirmacao");

        nome = nome == null ? "" : nome.trim();
        email = email == null ? "" : email.trim().toLowerCase(Locale.ROOT);

        String erro = validar(nome, email, senha, confirmacao);
        if (erro != null) {
            exibirErro(request, response, erro, nome, email);
            return;
        }

        Usuario usuario;
        try {
            usuario = usuarioDAO.cadastrar(nome, email, senha);
        } catch (SQLException e) {
            if ("23505".equals(e.getSQLState())) {
                exibirErro(request, response,
                        "Já existe uma conta cadastrada com esse e-mail.", nome, email);
                return;
            }
            throw new ServletException("Não foi possível criar a conta.", e);
        }

        request.getSession().setAttribute("usuarioLogado", usuario);
        response.sendRedirect(request.getContextPath() + "/");
    }

    private String validar(String nome, String email, String senha,
                           String confirmacao) {
        if (nome.isEmpty() || nome.length() > 120) {
            return "Informe um nome com até 120 caracteres.";
        }
        if (email.length() > 180 || !EMAIL_PATTERN.matcher(email).matches()) {
            return "Informe um endereço de e-mail válido.";
        }
        if (senha == null || senha.length() < 6 || senha.length() > 1000) {
            return "A senha deve ter pelo menos 6 caracteres.";
        }
        if (!senha.equals(confirmacao)) {
            return "As senhas informadas não coincidem.";
        }
        return null;
    }

    private void exibirErro(HttpServletRequest request,
                            HttpServletResponse response, String erro,
                            String nome, String email)
            throws ServletException, IOException {
        request.setAttribute("erroCadastro", erro);
        request.setAttribute("nomeInformado", nome);
        request.setAttribute("emailInformado", email);
        request.getRequestDispatcher("/WEB-INF/views/cadastro.jsp")
                .forward(request, response);
    }
}
