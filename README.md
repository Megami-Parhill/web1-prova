# Loja Web

**Aluna:** Nicole de Almeida Marciano

**Repositório:** https://github.com/Megami-Parhill/web1-prova

Este projeto foi feito para a atividade de Programação para Web I. É uma loja
virtual simples: dá para criar uma conta, entrar, escolher produtos, montar um
carrinho e confirmar um pedido. Os dados ficam no PostgreSQL.

## Acessar pelo Codespaces

1. Abra o repositório no GitHub e crie um Codespace na branch `main`.
2. Espere o PostgreSQL e o Tomcat iniciarem.
3. Na aba **Ports**, abra a porta **8080**. Ela está configurada como pública.
   O endereço aparece ali e é diferente para cada Codespace.

O Dev Container está em `.devcontainer/devcontainer.json`. Para rodar no
computador, com o Docker Desktop aberto, execute na pasta do projeto:

```bash
docker compose up --build -d
```

Depois, acesse `http://localhost:8080/`. Para encerrar sem apagar os dados:

```bash
docker compose down
```

## Contas para teste

Estas contas são fictícias e servem apenas para testar a aplicação. A senha é
a mesma para as três: `123456`.

| Nome | E-mail |
| --- | --- |
| Leon "Sexy" Kennedy | `leon@email.com` |
| Herbert Ludwig | `herbert@email.com` |
| Albert Wesker | `wesker@email.com` |

As contas são inseridas pelo script `src/main/resources/db/init.sql`. Também é
possível criar outra conta pela opção **Cadastrar**.

## Como testar uma compra

1. Entre com uma das contas acima.
2. Abra **Produtos** e adicione um item ao carrinho.
3. No carrinho, clique em **Finalizar compra** e confira os dados.
4. Clique em **Confirmar pedido**. A tela mostrará a confirmação e o carrinho
   ficará vazio.
5. Para testar o filtro, abra `/carrinho` em uma janela anônima. Sem login, a
   aplicação deve redirecionar para `/login`.

## Endpoints principais

| Endereço | O que faz |
| --- | --- |
| `/` | Página inicial |
| `/login` | Entrar na conta |
| `/cadastro` | Criar conta |
| `/produtos` | Ver os produtos |
| `/carrinho` | Ver o carrinho |
| `/checkout` | Conferir o pedido |
| `/pedidos` | Confirmar e registrar o pedido |
| `/logout` | Sair da conta |

## Capturas para a entrega

Antes de enviar a atividade, salve em `docs/capturas/`:

- A aplicação aberta.
- A página de checkout.
- O redirecionamento para `/login` ao abrir `/carrinho` sem estar autenticado.

Teste também o endereço público do Codespace em uma janela anônima.
