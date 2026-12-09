package br.edu.ifto.web.model;

import javax.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.List;

public final class CarrinhoSessao {
    private CarrinhoSessao() {
    }

    @SuppressWarnings("unchecked")
    public static List<ItemCarrinho> obter(HttpSession session) {
        synchronized (session) {
            List<ItemCarrinho> carrinho =
                    (List<ItemCarrinho>) session.getAttribute("carrinho");
            if (carrinho == null) {
                carrinho = new ArrayList<>();
                session.setAttribute("carrinho", carrinho);
            }
            return carrinho;
        }
    }

    public static List<ItemCarrinho> copiar(HttpSession session) {
        synchronized (session) {
            List<ItemCarrinho> copia = new ArrayList<>();
            for (ItemCarrinho item : obter(session)) {
                copia.add(new ItemCarrinho(item.getProduto(), item.getQuantidade()));
            }
            return copia;
        }
    }

    public static void adicionar(HttpSession session, Produto produto) {
        synchronized (session) {
            for (ItemCarrinho item : obter(session)) {
                if (item.getProduto().getId() == produto.getId()) {
                    item.aumentarQuantidade();
                    return;
                }
            }
            obter(session).add(new ItemCarrinho(produto, 1));
        }
    }

    public static void remover(HttpSession session, int produtoId) {
        synchronized (session) {
            obter(session).removeIf(
                    item -> item.getProduto().getId() == produtoId);
        }
    }

    public static void limpar(HttpSession session) {
        synchronized (session) {
            obter(session).clear();
        }
    }
}
