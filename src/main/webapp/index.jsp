<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Loja Web</title>
    <link rel="stylesheet" href="<c:url value='/assets/css/style.css'/>?v=2">
</head>
<body>
<header class="topbar">
    <a class="brand" href="<c:url value='/'/>">Loja Web</a>
    <nav>
        <a class="active" href="<c:url value='/'/>">Início</a>
        <a href="<c:url value='/produtos'/>">Produtos</a>
        <c:choose>
            <c:when test="${not empty sessionScope.usuarioLogado}">
                <span class="welcome">Olá, <c:out value="${sessionScope.usuarioLogado.nome}"/></span>
                <form method="post" action="<c:url value='/logout'/>">
                    <button type="submit">Sair</button>
                </form>
            </c:when>
            <c:otherwise>
                <a href="<c:url value='/login'/>">Entrar</a>
                <a href="<c:url value='/cadastro'/>">Cadastrar</a>
            </c:otherwise>
        </c:choose>
        <c:if test="${not empty sessionScope.usuarioLogado}">
            <a href="<c:url value='/carrinho'/>">Carrinho</a>
        </c:if>
    </nav>
</header>
<main class="home-main">
    <section class="hero">
        <div>
            <span class="hero-label">✨ Tecnologia para o dia a dia</span>
            <h1>Boas escolhas deixam sua rotina mais leve.</h1>
            <p>Encontre equipamentos para estudar, trabalhar e aproveitar melhor cada momento.</p>
            <div class="hero-actions">
                <a class="button-link" href="<c:url value='/produtos'/>">Explorar produtos</a>
                <c:choose>
                    <c:when test="${not empty sessionScope.usuarioLogado}">
                        <a class="button-link button-secondary" href="<c:url value='/carrinho'/>">Ver meu carrinho</a>
                    </c:when>
                    <c:otherwise>
                        <a class="button-link button-secondary" href="<c:url value='/login'/>">Entrar na conta</a>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
        <div class="hero-art" aria-hidden="true"><span>🛒</span></div>
    </section>
    <section class="home-details">
        <h2>Uma loja simples para facilitar sua rotina</h2>
        <p>Escolha seus produtos, acompanhe o carrinho e revise o pedido antes de confirmar.</p>
        <div class="home-cards">
            <article class="home-card">
                <span class="home-card-icon" aria-hidden="true">💻</span>
                <h2>Escolha com calma</h2>
                <p>Confira os equipamentos disponíveis e compare os detalhes de cada produto.</p>
            </article>
            <article class="home-card">
                <span class="home-card-icon" aria-hidden="true">🛍️</span>
                <h2>Seu carrinho, sua sessão</h2>
                <p>Os itens escolhidos ficam guardados enquanto você prepara seu pedido.</p>
            </article>
            <article class="home-card">
                <span class="home-card-icon" aria-hidden="true">📦</span>
                <h2>Pedido revisado</h2>
                <p>Confira cliente, quantidades e total antes de finalizar a compra.</p>
            </article>
        </div>
    </section>
</main>
<footer>
    <p>Loja Web · Programação para Web I</p>
    <p class="muted">Aplicação iniciada em:
        <fmt:formatDate value="${applicationScope.inicioAplicacao}"
                        pattern="dd/MM/yyyy HH:mm:ss"/>
        &nbsp;·&nbsp; Sessões ativas: ${applicationScope.sessoesAtivas}
    </p>
</footer>
</body>
</html>
