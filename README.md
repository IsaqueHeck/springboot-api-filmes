# 🎬 API de Filmes - Spring Boot

Primeira API REST desenvolvida com **Java 21** e **Spring Boot**, criada com o objetivo de praticar os principais conceitos do framework, arquitetura em camadas e operações CRUD.

---

## Objetivos de Aprendizado

Neste projeto foram praticados conceitos fundamentais de desenvolvimento Backend com Spring Boot:

- Criação de APIs REST
- Arquitetura em camadas
- Injeção de Dependência
- Manipulação de requisições HTTP
- Tratamento de exceções
- CRUD completo
- Boas práticas de organização de código

---

## Tecnologias Utilizadas

- Java 21
- Spring Boot
- Maven
- Postman

---

## 📂 Estrutura do Projeto

```text
src/main/java
│
├── controller
├── service
├── repository
├── model
├── exception
│
└── PrimeiroSpringApplication
```

### Controller

Responsável por receber as requisições HTTP e retornar respostas ao cliente.

### Service

Contém as regras de negócio da aplicação.

### Repository

Responsável pelo acesso e manipulação dos dados.

### Model

Representa as entidades utilizadas no sistema.

### Exception

Centraliza exceções personalizadas e tratamento de erros.

---

## ⚙️ Funcionalidades

### ✅ Cadastro de Filmes

Permite cadastrar novos filmes através de requisições HTTP POST.

### ✅ Listagem de Filmes

Retorna todos os filmes cadastrados.

### ✅ Busca por ID

Permite consultar um filme específico através do seu identificador.

### ✅ Atualização de Filmes

Permite alterar informações de um filme já cadastrado.

### ✅ Remoção de Filmes

Permite excluir filmes do sistema.

### ✅ Tratamento de Exceções

Retorna mensagens amigáveis para erros de negócio.

---

## 🌐 Endpoints

### Buscar todos os filmes

```http
GET /filmes
```

### Buscar filme por ID

```http
GET /filmes/{id}
```

### Cadastrar filme

```http
POST /filmes
```

Exemplo:

```json
{
  "id": 1,
  "titulo": "Interestelar",
  "genero": "Ficção Científica"
}
```

### Atualizar filme

```http
PUT /filmes/{id}
```

Exemplo:

```json
{
  "titulo": "Interestelar",
  "genero": "Drama/Ficção Científica"
}
```

### Remover filme

```http
DELETE /filmes/{id}
```

---

## 🛠️ Tratamento de Erros

Quando um filme não é encontrado, a API retorna:

```json
{
  "mensagem": "Filme não encontrado com id: 99"
}
```

Com o código HTTP:

```http
404 Not Found
```

---

## 🎯 Aprendizados

Durante o desenvolvimento deste projeto foram praticados:

- Spring Boot
- REST APIs
- JSON
- RequestBody
- PathVariable
- CRUD
- Injeção de Dependência
- Tratamento Global de Exceções
- Arquitetura em Camadas

---

## Próximos Passos

Evoluir os conhecimentos para:

- Spring Data JPA
- Banco de Dados H2
- MySQL
- Hibernate
- Relacionamentos entre entidades
- Projeto completo de Sistema de Pedidos

---

## 👨‍💻 Autor

**Isaque Heck de Oliveira**

Estudante de Desenvolvimento Backend Java, focado em evolução prática através de projetos e construção de portfólio.