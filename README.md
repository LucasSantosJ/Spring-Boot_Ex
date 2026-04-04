# API de Publicações

Este é o backend de um sistema simplificado de publicações, permitindo a gestão de usuários, posts e comentários. A API foi construída seguindo os princípios REST.

## Tecnologias Utilizadas

- **Java 21**: Versão da linguagem Java utilizada.
- **Spring Boot 3**: Framework principal para a construção da aplicação.
- **Maven**: Ferramenta de gerenciamento de dependências e build.
- **Lombok**: Para reduzir código boilerplate (getters, setters, construtores).
- **MapStruct**: Para mapeamento eficiente entre entidades e DTOs.
- **JUnit 5 & Mockito**: Para a suíte de testes unitários e de integração.

**Nota sobre a Persistência:** Atualmente, a aplicação está configurada para rodar com uma **camada de persistência em memória**. As classes de repositório (`UserRepository`, etc.) simulam o comportamento de um banco de dados manipulando listas. As dependências para JPA e MySQL estão no `pom.xml`, mas a implementação ativa é em memória.

---

## Como Executar a Aplicação

### Pré-requisitos

- JDK 21 ou superior.
- Apache Maven 3.6 ou superior.

### Passos para Execução

1. **Clone o repositório:**
   ```bash
   git clone <url-do-seu-repositorio>
   cd publicacoes
   ```

2. **Execute a aplicação com Maven:**
   O Spring Boot irá iniciar um servidor Tomcat embutido.
   ```bash
   mvn spring-boot:run
   ```

3. **Acesse a API:**
   A aplicação estará rodando em `http://localhost:8080`.

---

## Documentação da API

A seguir estão detalhados todos os endpoints disponíveis.

### 1. Usuários (`/users`)

| Método | Endpoint                    | Descrição                                      | Corpo da Requisição (Exemplo)                                                                                             | Resposta de Sucesso                               |
| :----- | :-------------------------- | :--------------------------------------------- | :------------------------------------------------------------------------------------------------------------------------ | :------------------------------------------------ |
| `POST` | `/users`                    | Cria um novo usuário.                          | `{ "username": "novo", "name": "...", "email": "...", "password": "...", "biography": "..." }`                             | `200 OK` com o corpo do usuário criado.           |
| `GET`  | `/users/{id}`               | Busca um usuário pelo seu ID.                  | N/A                                                                                                                       | `200 OK` com o corpo do usuário.                  |
| `PUT`  | `/users/{id}`               | Atualiza os dados de um usuário.               | `{ "name": "Nome Atualizado", "biography": "..." }`                                                                       | `200 OK` com o corpo do usuário atualizado.       |
| `DELETE` | `/users/{id}`               | Apaga um usuário.                              | N/A                                                                                                                       | `200 OK` (sem corpo).                             |
| `GET`  | `/users/{id}/posts`         | Lista todos os posts públicos de um usuário.   | N/A                                                                                                                       | `200 OK` com uma lista de posts.                  |
| `GET`  | `/users/{id}/comments`      | Lista todos os comentários de um usuário.      | N/A                                                                                                                       | `200 OK` com uma lista de comentários.            |

### 2. Publicações (`/posts`)

| Método  | Endpoint                | Descrição                               | Corpo da Requisição (Exemplo)                               | Resposta de Sucesso                                 |
| :------ | :---------------------- | :-------------------------------------- | :---------------------------------------------------------- | :-------------------------------------------------- |
| `POST`  | `/posts`                | Cria uma nova publicação.               | `{ "userId": 1, "text": "Conteúdo do post." }`              | `200 OK` com o corpo da publicação criada.          |
| `GET`   | `/posts/{id}`           | Busca uma publicação pelo seu ID.       | N/A                                                         | `200 OK` com o corpo da publicação.                 |
| `PUT`   | `/posts/{id}`           | Atualiza o texto de uma publicação.     | `{ "text": "Conteúdo atualizado." }`                        | `200 OK` com o corpo da publicação atualizada.      |
| `DELETE`| `/posts/{id}`           | Apaga uma publicação.                   | N/A                                                         | `200 OK` (sem corpo).                               |
| `PATCH` | `/posts/{id}/archive`   | Arquiva uma publicação.                 | N/A                                                         | `200 OK` com o corpo da publicação arquivada.       |
| `GET`   | `/posts/{id}/comments`  | Lista todos os comentários de uma publicação. | N/A                                                         | `200 OK` com uma lista de comentários.              |

### 3. Comentários (`/comments`)

| Método | Endpoint          | Descrição                     | Corpo da Requisição (Exemplo)                                      | Resposta de Sucesso                               |
| :----- | :---------------- | :---------------------------- | :----------------------------------------------------------------- | :------------------------------------------------ |
| `POST` | `/comments`       | Cria um novo comentário.      | `{ "userId": 1, "postId": 1, "message": "Ótimo post!" }`           | `200 OK` com o corpo do comentário criado.        |
| `PUT`  | `/comments/{id}`  | Atualiza a mensagem de um comentário. | `{ "message": "Comentário atualizado." }`                          | `200 OK` com o corpo do comentário atualizado.    |
| `DELETE` | `/comments/{id}`  | Apaga um comentário.          | N/A                                                                | `200 OK` (sem corpo).                             |

---

## Testes

### Como Executar os Testes

Para rodar a suíte completa de testes (repositório, serviço e controller), execute o seguinte comando na raiz do projeto:
```bash
mvn test
```

### Estratégia de Testes

O projeto possui uma suíte de testes robusta que cobre as principais camadas da aplicação. A estratégia é dividida por camada:

#### 1. Testes de Controller (`@WebMvcTest`)
- **Objetivo:** Testar se os endpoints da API se comportam corretamente (URLs, métodos HTTP, status de resposta, conteúdo).
- **Metodologia:** Usamos "slice tests" com `@WebMvcTest`, que sobem apenas a camada web, sem carregar o contexto completo da aplicação.
- **Ferramentas:**
    - **MockMvc:** Para simular requisições HTTP e validar as respostas.
    - **@MockBean:** Para substituir as camadas de serviço (`UserService`, etc.) por mocks, isolando o controlador.
    - **Arquivos JSON:** Os corpos das requisições e respostas esperadas são mantidos em arquivos `.json` em `src/test/resources/` para manter os testes limpos.

#### 2. Testes de Serviço (`@ExtendWith(MockitoExtension.class)`)
- **Objetivo:** Testar a lógica de negócio dentro das classes de serviço.
- **Metodologia:** São testes de unidade puros. Nenhuma parte do Spring é carregada.
- **Ferramentas:**
    - **@InjectMocks:** Para criar uma instância real do serviço que está sendo testado.
    - **@Mock:** Para criar versões falsas (mocks) das dependências do serviço (como `UserRepository` e `UserMapper`).
    - **BDDMockito:** Para definir o comportamento esperado dos mocks (`given(...).willReturn(...)`).

#### 3. Testes de Repositório (`@ExtendWith(MockitoExtension.class)`)
- **Objetivo:** Testar a lógica de manipulação de dados das nossas classes de repositório em memória.
- **Metodologia:** Também são testes de unidade. Eles verificam se os métodos (`save`, `findById`, etc.) manipulam corretamente as listas de dados.
- **Ferramentas:**
    - **@InjectMocks:** Para criar uma instância real do repositório (que é uma classe).
    - **@Mock:** Para criar uma versão falsa da fonte de dados em memória (ex: `UserData`).

---

## Coleção Insomnia (JSON)

Para testar a API rapidamente, você pode importar a coleção de requisições abaixo diretamente no Insomnia.

### **Instruções:**

1.  Copie todo o conteúdo do bloco de código abaixo.
2.  No Insomnia, clique em **"Create"** (ou no ícone `+`) -> **"Import from Clipboard"**.
3.  A coleção "Publicacoes API" será criada com todas as requisições pré-configuradas.

### **Fluxo de Teste Sugerido:**

1.  Execute **`1. Users > 1. Create New User`** (anote o `id` retornado).
2.  Use o `id` do usuário criado para testar outros endpoints de `Users` (ex: `GET /users/1`).
3.  Use o `id` do usuário no corpo da requisição **`2. Posts > 1. Create New Post`** (anote o `id` retornado).
4.  Use o `id` do usuário e o `id` do post no corpo da requisição **`3. Comments > 1. Create New Comment`**.

```json
{
  "_type": "export",
  "__export_format": 4,
  "__export_date": "2023-10-27T10:00:00.000Z",
  "__export_source": "studio-scribe-v2",
  "resources": [
    {
      "_id": "wrk_1",
      "name": "Publicacoes API",
      "description": "",
      "parentId": null,
      "_type": "workspace"
    },
    {
      "_id": "fld_users",
      "name": "1. Users",
      "parentId": "wrk_1",
      "_type": "request_group"
    },
    {
      "_id": "req_user_create",
      "name": "1. Create New User",
      "method": "POST",
      "url": "http://localhost:8080/users",
      "body": {
        "mimeType": "application/json",
        "text": "{\n\t\"username\": \"novousuario\",\n\t\"name\": \"Novo Usuário\",\n\t\"email\": \"novo@email.com\",\n\t\"password\": \"senha123\",\n\t\"biography\": \"Biografia do novo usuário.\"\n}"
      },
      "headers": [
        {
          "name": "Content-Type",
          "value": "application/json"
        }
      ],
      "parentId": "fld_users",
      "_type": "request"
    },
    {
      "_id": "req_user_get",
      "name": "2. Get User by ID",
      "method": "GET",
      "url": "http://localhost:8080/users/1",
      "description": "Altere o '1' na URL para um ID de usuário válido.",
      "parentId": "fld_users",
      "_type": "request"
    },
    {
      "_id": "req_user_update",
      "name": "3. Update User",
      "method": "PUT",
      "url": "http://localhost:8080/users/1",
      "body": {
        "mimeType": "application/json",
        "text": "{\n\t\"name\": \"Nome Atualizado\",\n\t\"biography\": \"Biografia atualizada.\"\n}"
      },
      "headers": [
        {
          "name": "Content-Type",
          "value": "application/json"
        }
      ],
      "description": "Altere o '1' na URL para um ID de usuário válido.",
      "parentId": "fld_users",
      "_type": "request"
    },
    {
      "_id": "req_user_delete",
      "name": "4. Delete User",
      "method": "DELETE",
      "url": "http://localhost:8080/users/1",
      "description": "Altere o '1' na URL para um ID de usuário válido.",
      "parentId": "fld_users",
      "_type": "request"
    },
    {
      "_id": "req_user_posts",
      "name": "5. Get User's Posts",
      "method": "GET",
      "url": "http://localhost:8080/users/1/posts",
      "description": "Altere o '1' na URL para um ID de usuário válido.",
      "parentId": "fld_users",
      "_type": "request"
    },
    {
      "_id": "req_user_comments",
      "name": "6. Get User's Comments",
      "method": "GET",
      "url": "http://localhost:8080/users/1/comments",
      "description": "Altere o '1' na URL para um ID de usuário válido.",
      "parentId": "fld_users",
      "_type": "request"
    },
    {
      "_id": "fld_posts",
      "name": "2. Posts",
      "parentId": "wrk_1",
      "_type": "request_group"
    },
    {
      "_id": "req_post_create",
      "name": "1. Create New Post",
      "method": "POST",
      "url": "http://localhost:8080/posts",
      "body": {
        "mimeType": "application/json",
        "text": "{\n\t\"userId\": 1,\n\t\"text\": \"Este é o conteúdo da minha primeira publicação!\"\n}"
      },
      "headers": [
        {
          "name": "Content-Type",
          "value": "application/json"
        }
      ],
      "description": "Certifique-se de que o 'userId' existe.",
      "parentId": "fld_posts",
      "_type": "request"
    },
    {
      "_id": "req_post_get",
      "name": "2. Get Post by ID",
      "method": "GET",
      "url": "http://localhost:8080/posts/1",
      "description": "Altere o '1' na URL para um ID de post válido.",
      "parentId": "fld_posts",
      "_type": "request"
    },
    {
      "_id": "req_post_update",
      "name": "3. Update Post",
      "method": "PUT",
      "url": "http://localhost:8080/posts/1",
      "body": {
        "mimeType": "application/json",
        "text": "{\n\t\"text\": \"Este é o conteúdo atualizado da minha publicação.\"\n}"
      },
      "headers": [
        {
          "name": "Content-Type",
          "value": "application/json"
        }
      ],
      "description": "Altere o '1' na URL para um ID de post válido.",
      "parentId": "fld_posts",
      "_type": "request"
    },
    {
      "_id": "req_post_archive",
      "name": "4. Archive Post",
      "method": "PATCH",
      "url": "http://localhost:8080/posts/1/archive",
      "description": "Altere o '1' na URL para um ID de post válido.",
      "parentId": "fld_posts",
      "_type": "request"
    },
    {
      "_id": "req_post_delete",
      "name": "5. Delete Post",
      "method": "DELETE",
      "url": "http://localhost:8080/posts/1",
      "description": "Altere o '1' na URL para um ID de post válido.",
      "parentId": "fld_posts",
      "_type": "request"
    },
    {
      "_id": "req_post_comments",
      "name": "6. Get Post's Comments",
      "method": "GET",
      "url": "http://localhost:8080/posts/1/comments",
      "description": "Altere o '1' na URL para um ID de post válido.",
      "parentId": "fld_posts",
      "_type": "request"
    },
    {
      "_id": "fld_comments",
      "name": "3. Comments",
      "parentId": "wrk_1",
      "_type": "request_group"
    },
    {
      "_id": "req_comment_create",
      "name": "1. Create New Comment",
      "method": "POST",
      "url": "http://localhost:8080/comments",
      "body": {
        "mimeType": "application/json",
        "text": "{\n\t\"userId\": 1,\n\t\"postId\": 1,\n\t\"message\": \"Ótima publicação!\"\n}"
      },
      "headers": [
        {
          "name": "Content-Type",
          "value": "application/json"
        }
      ],
      "description": "Certifique-se de que o 'userId' e 'postId' existem.",
      "parentId": "fld_comments",
      "_type": "request"
    },
    {
      "_id": "req_comment_update",
      "name": "2. Update Comment",
      "method": "PUT",
      "url": "http://localhost:8080/comments/1",
      "body": {
        "mimeType": "application/json",
        "text": "{\n\t\"message\": \"Editando meu comentário.\"\n}"
      },
      "headers": [
        {
          "name": "Content-Type",
          "value": "application/json"
        }
      ],
      "description": "Altere o '1' na URL para um ID de comentário válido.",
      "parentId": "fld_comments",
      "_type": "request"
    },
    {
      "_id": "req_comment_delete",
      "name": "3. Delete Comment",
      "method": "DELETE",
      "url": "http://localhost:8080/comments/1",
      "description": "Altere o '1' na URL para um ID de comentário válido.",
      "parentId": "fld_comments",
      "_type": "request"
    }
  ]
}
```
