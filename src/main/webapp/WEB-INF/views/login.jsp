<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Entrar</title>
    <link rel="stylesheet" href="<c:url value='/assets/css/style.css'/>?v=2">
</head>
<body>
<header class="topbar">
    <a class="brand" href="<c:url value='/'/>">Loja Web</a>
    <nav>
        <a href="<c:url value='/'/>">Início</a>
        <a href="<c:url value='/produtos'/>">Produtos</a>
        <a class="active" href="<c:url value='/login'/>">Entrar</a>
    </nav>
</header>
<main class="auth">
    <span class="auth-icon" aria-hidden="true">🔐</span>
    <h1>Entrar</h1>
    <p>Acesse sua conta para continuar suas compras.</p>
    <c:if test="${erroLogin}">
        <p class="error">E-mail ou senha incorretos.</p>
    </c:if>
    <form method="post" action="<c:url value='/login'/>">
        <label>E-mail
            <input type="email" name="email" placeholder="voce@exemplo.com"
                   value="<c:out value='${emailInformado}'/>"
                   autocomplete="username" required>
        </label>
        <label>Senha
            <input type="password" name="senha" placeholder="Sua senha"
                   autocomplete="current-password" required>
        </label>
        <button type="submit">Entrar na loja</button>
    </form>
    <p>Ainda não tem conta? <a href="<c:url value='/cadastro'/>">Cadastre-se</a></p>
</main>
<footer><p>Loja Web · Programação para Web I</p></footer>
</body>
</html>
