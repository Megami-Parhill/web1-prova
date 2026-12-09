<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Loja Web</title>
    <fmt:setLocale value="pt_BR"/>
    <link rel="stylesheet" href="<c:url value='/assets/css/style.css'/>?v=2">
</head>
<body>
<header class="topbar">
    <a class="brand" href="<c:url value='/'/>">Loja Web</a>
    <nav>
        <a href="<c:url value='/'/>">Início</a>
        <a class="active" href="<c:url value='/produtos'/>">Produtos</a>
        <c:choose>
            <c:when test="${not empty sessionScope.usuarioLogado}">
                <span class="welcome">Olá <c:out value="${sessionScope.usuarioLogado.nome}"/></span>
                <form method="post" action="<c:url value='/logout'/>">
                    <button type="submit">Sair</button>
                </form>
            </c:when>
            <c:otherwise>
                <a href="<c:url value='/login'/>">Entrar</a>
            </c:otherwise>
        </c:choose>
        <a href="<c:url value='/carrinho'/>">Carrinho</a>
    </nav>
</header>
<main>
    <h1>Produtos</h1>
    <p>Pequenos upgrades para deixar seu espaço mais completo.</p>
    <div class="product-grid">
        <c:forEach var="produto" items="${produtos}">
            <article class="product-card">
                <div class="product-icon" aria-hidden="true">
                    <c:choose>
                        <c:when test="${produto.id == 1}">💻</c:when>
                        <c:when test="${produto.id == 2}">🖱️</c:when>
                        <c:when test="${produto.id == 3}">⌨️</c:when>
                        <c:when test="${produto.id == 4}">🖥️</c:when>
                        <c:otherwise>🎧</c:otherwise>
                    </c:choose>
                </div>
                <h2><c:out value="${produto.nome}"/></h2>
                <p><c:out value="${produto.descricao}"/></p>
                <strong><fmt:formatNumber value="${produto.preco}" type="currency" currencyCode="BRL" currencySymbol="R$ "/></strong>
                <form method="post" action="<c:url value='/carrinho/itens'/>">
                    <input type="hidden" name="id" value="${produto.id}">
                    <button type="submit">🛒 Adicionar ao carrinho</button>
                </form>
            </article>
        </c:forEach>
    </div>
</main>
</body>
</html>
