<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Finalizar pedido - Loja Web</title>
    <fmt:setLocale value="pt_BR"/>
    <link rel="stylesheet" href="<c:url value='/assets/css/style.css'/>?v=2">
</head>
<body>
<header class="topbar">
    <a class="brand" href="<c:url value='/'/>">Loja Web</a>
    <nav>
        <a href="<c:url value='/'/>">Início</a>
        <span class="welcome">Olá <c:out value="${sessionScope.usuarioLogado.nome}"/></span>
        <a href="<c:url value='/produtos'/>">Produtos</a>
        <a class="active" href="<c:url value='/carrinho'/>">Carrinho</a>
        <form method="post" action="<c:url value='/logout'/>">
            <button type="submit">Sair</button>
        </form>
    </nav>
</header>
<main>
    <h1>Finalizar pedido</h1>
    <p>Confira os dados antes de confirmar a compra. Está quase lá! 🎉</p>
    <section class="summary-card">
        <h2>Cliente</h2>
        <p><strong>Nome:</strong> <c:out value="${sessionScope.usuarioLogado.nome}"/></p>
        <p><strong>E-mail:</strong> <c:out value="${sessionScope.usuarioLogado.email}"/></p>
    </section>
    <section class="summary-card">
        <h2>Itens do pedido</h2>
        <c:choose>
            <c:when test="${empty itensCarrinho}">
                <p>Seu carrinho está vazio.</p>
            </c:when>
            <c:otherwise>
                <table>
                    <thead>
                    <tr><th>Produto</th><th>Quantidade</th><th>Preço</th><th>Subtotal</th></tr>
                    </thead>
                    <tbody>
                    <c:forEach var="item" items="${itensCarrinho}">
                        <tr>
                            <td>
                                <span class="cart-icon" aria-hidden="true">
                                    <c:choose>
                                        <c:when test="${item.produto.id == 1}">💻</c:when>
                                        <c:when test="${item.produto.id == 2}">🖱️</c:when>
                                        <c:when test="${item.produto.id == 3}">⌨️</c:when>
                                        <c:when test="${item.produto.id == 4}">🖥️</c:when>
                                        <c:otherwise>🎧</c:otherwise>
                                    </c:choose>
                                </span>
                                <c:out value="${item.produto.nome}"/>
                            </td>
                            <td>${item.quantidade}</td>
                            <td><fmt:formatNumber value="${item.produto.preco}"
                                                  type="currency" currencySymbol="R$ "/></td>
                            <td><fmt:formatNumber value="${item.subtotal}"
                                                  type="currency" currencySymbol="R$ "/></td>
                        </tr>
                    </c:forEach>
                    </tbody>
                </table>
                <div class="cart-summary">
                    <span><strong>Total do pedido</strong></span>
                    <strong><fmt:formatNumber value="${valorTotal}" type="currency"
                                              currencyCode="BRL" currencySymbol="R$ "/></strong>
                </div>
                <form action="<c:url value='/pedidos'/>" method="post">
                    <button type="submit" ${empty itensCarrinho ? 'disabled' : ''}>
                        ✅ Confirmar pedido
                    </button>
                </form>
            </c:otherwise>
        </c:choose>
    </section>
    <p><a href="<c:url value='/carrinho'/>">Voltar ao carrinho</a></p>
</main>
<footer><p>Programação para Web I</p></footer>
</body>
</html>
