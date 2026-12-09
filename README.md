# Loja Web

**Aluna:** Nicole de Almeida Marciano

**Disciplina:** Programação para Web I

**Repositório:** https://github.com/Megami-Parhill/web1-prova

## Sobre o projeto

Aplicação de e-commerce desenvolvida com Java Servlets, JSP e PostgreSQL. Permite
criar uma conta, consultar produtos, manter itens no carrinho da sessão e
registrar pedidos.

## Execução no GitHub Codespaces

1. Abra o repositório no GitHub e crie um Codespace na branch `main`.
2. O Dev Container iniciará a aplicação e o PostgreSQL.
3. Na aba **Ports**, abra a porta `8080`, configurada como pública. O Codespaces
   disponibilizará o endereço da aplicação.

Para compilar a aplicação no terminal do Codespace:

```bash
mvn clean package
```

## Credenciais de teste

| E-mail | Senha |
| --- | --- |
| `herbert@email.com` | `123456` |

Também é possível criar uma conta pela página **Cadastrar**. Os dados iniciais
estão definidos em `src/main/resources/db/init.sql`.

## Rotas principais

| Rota | Funcionalidade |
| --- | --- |
| `/` | Página inicial |
| `/login` | Autenticação |
| `/cadastro` | Criação de conta |
| `/produtos` | Listagem de produtos |
| `/carrinho` | Carrinho da sessão |
| `/checkout` | Revisão do pedido |
| `/pedidos` | Confirmação e registro do pedido |
| `/logout` | Encerramento da sessão |

## Teste de compra

1. Entre com as credenciais de teste.
2. Acesse **Produtos** e adicione um item ao carrinho.
3. No carrinho, selecione **Finalizar compra** e confira os dados.
4. Selecione **Confirmar pedido**. A aplicação deverá exibir a confirmação e
   limpar o carrinho.
5. Para testar o filtro de autenticação, abra `/carrinho` em uma janela anônima;
   o acesso deverá redirecionar para `/login`.
