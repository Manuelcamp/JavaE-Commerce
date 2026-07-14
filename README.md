# 🛒 Spring Boot + H2 - Sistema de Pedidos (E-commerce)

Projeto de estudo criado com **Spring Boot** e banco de dados **H2**, com foco em praticar o mapeamento de entidades JPA, relacionamentos entre tabelas e a arquitetura em camadas (**Repository → Service → Resource**).

---

## 🚀 Tecnologias utilizadas

- **Java**
- **Spring Boot**
- **Spring Data JPA**
- **H2 Database** (banco de dados em memória)

---

## 🧠 O que é o H2 Database?

O **H2** é um banco de dados relacional escrito em Java, muito usado em ambientes de desenvolvimento e testes por ser **leve, rápido e não exigir instalação**. Ele pode rodar **em memória**, ou seja, os dados existem apenas enquanto a aplicação está em execução — assim que você para o projeto, o banco é reiniciado do zero.

Uma das grandes vantagens do H2 é o **H2 Console**: uma interface web embutida que permite visualizar as tabelas, executar queries SQL e inspecionar os dados diretamente pelo navegador, sem precisar de nenhuma ferramenta externa (como DBeaver ou MySQL Workbench). Isso torna o H2 ideal para projetos de estudo, já que você consegue ver na prática como o JPA está gerando e populando as tabelas.

### Como acessar o H2 Console

1. Rode o projeto normalmente
2. Acesse no navegador: **http://localhost:8080/h2-console**
3. Verifique se a **JDBC URL** exibida na tela de login corresponde à configurada no `application.properties` (algo como `jdbc:h2:mem:testdb`)
4. Clique em **Connect**
5. Você verá todas as tabelas geradas (User, Order, Product, Category, OrderItem, Payment) e poderá rodar queries SQL diretamente por lá

---

## 🏗️ Arquitetura do projeto

O projeto segue uma separação em três camadas principais:

| Camada | Responsabilidade |
|---|---|
| **Resources** | Controladores REST, responsáveis por expor os endpoints da API |
| **Services** | Regras de negócio e intermediação entre Resources e Repositories |
| **Repositories** | Interfaces responsáveis pelo acesso ao banco de dados via Spring Data JPA |

---

## 🗂️ Entidades e relacionamentos

O projeto simula um sistema de pedidos (e-commerce) e possui as seguintes entidades:

- **User** — usuários do sistema
- **Order** — pedidos, vinculados a um usuário (`ManyToOne`)
- **Product** — produtos disponíveis
- **Category** — categorias, relacionadas aos produtos em um relacionamento **muitos-para-muitos** (`ManyToMany`)
- **OrderItem** — representa os itens de um pedido, usando uma **chave primária composta** (`OrderItemPK`), que combina `Order` e `Product` através da anotação `@Embeddable`
- **Payment** — pagamento vinculado a um pedido em um relacionamento **um-para-um** (`OneToOne`)

A classe `OrderItemPK` é um bom exemplo de como o JPA permite modelar chaves compostas em relacionamentos muitos-para-muitos com atributos extras (nesse caso, quantidade e preço no momento da compra), unindo `order_id` e `product_id` como chave primária.

---

## 📡 Endpoints disponíveis

### 🔹 Categories
| Ação | Verbo | Endpoint |
|---|---|---|
| Listar todas | `GET` | `localhost:8080/categories` |
| Buscar por ID | `GET` | `localhost:8080/categories/{id}` |

### 🔹 Products
| Ação | Verbo | Endpoint |
|---|---|---|
| Listar todos | `GET` | `localhost:8080/products` |
| Buscar por ID | `GET` | `localhost:8080/products/{id}` |

### 🔹 Orders
| Ação | Verbo | Endpoint |
|---|---|---|
| Listar todos | `GET` | `localhost:8080/orders` |
| Buscar por ID | `GET` | `localhost:8080/orders/{id}` |

### 🔹 Users
| Ação | Verbo | Endpoint |
|---|---|---|
| Listar todos | `GET` | `localhost:8080/users` |
| Buscar por ID | `GET` | `localhost:8080/users/{id}` |
| Inserir usuário | `POST` | `localhost:8080/users` |
| Atualizar usuário | `PUT` | `localhost:8080/users/{id}` |
| Deletar usuário | `DELETE` | `localhost:8080/users/{id}` |

**Exemplo de body para Insert/Update (POST/PUT em `/users`):**
```json
{
  "name": "Maria Brown",
  "email": "maria@gmail.com",
  "phone": "988888888",
  "password": "123456"
}
```

---

## 🌱 Dados de exemplo (Seed)

O projeto conta com uma classe de configuração (`TestConfig`), ativa através do profile `test`, que popula automaticamente o banco H2 assim que a aplicação inicia. Isso permite testar os endpoints e visualizar dados reais no H2 Console sem precisar cadastrar nada manualmente.

São criados:

- **2 usuários**: Maria Brown e Alex Green
- **3 categorias**: Electronics, Books e Computers
- **5 produtos**: The Lord of the Rings, Smart TV, Macbook Pro, PC Gamer e Rails for Dummies (cada um associado a uma ou mais categorias)
- **3 pedidos**, com status variados (`PAID`, `WAITING_PAYMENT`, `CANCELED`), vinculados aos usuários criados
- **4 itens de pedido**, relacionando os pedidos aos produtos, com suas respectivas quantidades e preços
- **1 pagamento**, vinculado a um dos pedidos já pago

---

## ✅ Pré-requisitos para rodar o projeto

- **Java JDK** (versão 11 ou superior recomendada)
- **Maven** (ou utilizar o wrapper `mvnw` incluso no projeto)
- Uma IDE de sua preferência (IntelliJ, Eclipse, VS Code, etc.)

> Não é necessário instalar nenhum banco de dados externo — o H2 roda em memória junto com a aplicação.

### ▶️ Como rodar

```bash
# Clone o repositório
git clone https://github.com/Manuelcamp/JavaE-Commerce.git

# Acesse a pasta do projeto
cd nome-do-projeto

# Rode o projeto (garantindo que o profile "test" esteja ativo para carregar os dados de exemplo)
./mvnw spring-boot:run
```

A aplicação estará disponível em `http://localhost:8080` e o console do banco em `http://localhost:8080/h2-console`.

---
