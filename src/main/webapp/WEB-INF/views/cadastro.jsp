<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Cadastrar</title>
    <link rel="stylesheet" href="<c:url value='/assets/css/style.css'/>?v=2">
</head>
<body>
<header class="topbar">
    <a class="brand" href="<c:url value='/'/>">Loja Web</a>
    <nav>
        <a href="<c:url value='/'/>">Início</a>
        <a href="<c:url value='/produtos'/>">Produtos</a>
        <a href="<c:url value='/login'/>">Entrar</a>
    </nav>
</header>
<main class="auth">
    <span class="auth-icon" aria-hidden="true">✨</span>
    <h1>Cadastrar</h1>
    <p>Crie sua conta e comece a escolher seus produtos.</p>
    <c:if test="${not empty erroCadastro}">
        <p class="error"><c:out value="${erroCadastro}"/></p>
    </c:if>
    <form method="post" action="<c:url value='/cadastro'/>">
        <label>Nome
            <input type="text" name="nome" value="<c:out value='${nomeInformado}'/>"
                   placeholder="Seu nome" autocomplete="name" maxlength="120" required>
        </label>
        <label>E-mail
            <input type="email" name="email" value="<c:out value='${emailInformado}'/>"
                   placeholder="voce@exemplo.com" autocomplete="email"
                   maxlength="180" required>
        </label>
        <label>Senha
            <input type="password" name="senha" placeholder="Mínimo de 6 caracteres"
                   autocomplete="new-password" minlength="6" maxlength="1000" required>
        </label>
        <label>Confirmar senha
            <input type="password" name="confirmacao" placeholder="Repita sua senha"
                   autocomplete="new-password" minlength="6" maxlength="1000" required>
        </label>
        <button type="submit">Criar minha conta</button>
    </form>
    <p>Já tem conta? <a href="<c:url value='/login'/>">Entrar</a></p>
</main>
<footer><p>Loja Web · Programação para Web I</p></footer>
</body>
</html>
