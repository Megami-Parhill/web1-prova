<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Pedido - Loja Web</title>
    <link rel="stylesheet" href="<c:url value='/assets/css/style.css'/>?v=2">
</head>
<body>
<header class="topbar">
    <a class="brand" href="<c:url value='/'/>">Loja Web</a>
    <nav>
        <a href="<c:url value='/'/>">Início</a>
        <span class="welcome">Olá <c:out value="${sessionScope.usuarioLogado.nome}"/></span>
        <a class="active" href="<c:url value='/produtos'/>">Produtos</a>
        <form method="post" action="<c:url value='/logout'/>">
            <button type="submit">Sair</button>
        </form>
    </nav>
</header>
<main>
    <c:choose>
        <c:when test="${not empty pedidoId}">
            <div class="order-icon" aria-hidden="true">🎉</div>
            <h1>Pedido confirmado!</h1>
            <p>Seu pedido número <strong><c:out value="${pedidoId}"/></strong> foi registrado com sucesso.</p>
            <p>O carrinho foi esvaziado.</p>
        </c:when>
        <c:otherwise>
            <h1>Pedidos</h1>
            <p>Finalize uma compra pelo carrinho para registrar um pedido.</p>
        </c:otherwise>
    </c:choose>
    <p><a href="<c:url value='/produtos'/>">Continuar comprando</a></p>
</main>
<footer><p>Programação para Web I</p></footer>
</body>
</html>
