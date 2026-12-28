# Sistema de Pedidos (E-commerce)

API REST de uma loja: usuários, produtos, categorias, pedidos, itens e pagamento. Projeto de estudo em **Java** e **Spring Boot**.

![Respostas reais da API: um produto e um erro 404 tratado](docs/respostas-da-api.png)

## O problema

Um pedido parece simples, mas junta várias tabelas: quem comprou, o que comprou, por qual preço e se já pagou. O desafio foi modelar essas relações com JPA e entregar tudo por uma API organizada em camadas.

## Tecnologias

Java 25 · Spring Boot 4 · Spring Data JPA · H2 (banco em memória) · Maven · Postman

## Arquitetura

`Resource` (recebe a requisição) → `Service` (regra de negócio) → `Repository` (banco de dados)

```mermaid
erDiagram
    USER ||--o{ ORDER : faz
    ORDER ||--|{ ORDER_ITEM : contem
    PRODUCT ||--o{ ORDER_ITEM : aparece_em
    PRODUCT }o--o{ CATEGORY : pertence_a
    ORDER ||--o| PAYMENT : tem
```

## Como rodar

Você só precisa do **JDK 25**. O banco roda em memória e já nasce com dados de exemplo.

```bash
git clone https://github.com/Manuelcamp/JavaE-Commerce.git
cd JavaE-Commerce/courseJava
./mvnw spring-boot:run
```

No Windows (cmd), o último comando é `mvnw.cmd spring-boot:run`.

- API: `http://localhost:8080/products`
- Console do banco: `http://localhost:8080/h2-console` (JDBC URL `jdbc:h2:mem:testdb`, usuário `sa`)

## Endpoints

| Recurso | Endpoints |
|---|---|
| Usuários | `GET /users` · `GET /users/{id}` · `POST /users` · `PUT /users/{id}` · `DELETE /users/{id}` |
| Produtos | `GET /products` · `GET /products/{id}` |
| Categorias | `GET /categories` · `GET /categories/{id}` |
| Pedidos | `GET /orders` · `GET /orders/{id}` |

Exemplo de corpo para `POST /users`:

```json
{ "name": "Maria Brown", "email": "maria@gmail.com", "phone": "988888888", "password": "123456" }
```

## O que aprendi

- Mapear relações com JPA: um-para-muitos, muitos-para-muitos e um-para-um.
- Criar uma chave composta (`OrderItemPK`) para guardar quantidade e preço no momento da compra.
- Tratar erros em um lugar só: id que não existe devolve 404 com mensagem clara, e apagar um usuário que tem pedidos devolve 400.

## Próximos passos

- [ ] Usar DTO de usuário, para a senha não voltar na resposta
- [ ] Guardar a senha com hash
- [ ] Testes automatizados com JUnit
- [ ] Trocar o H2 por PostgreSQL com Docker
