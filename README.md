# Treino Fitness API

API REST desenvolvida com **Spring Boot** para gerenciamento de **alunos** e **treinos**, permitindo o cadastro completo (CRUD) e a associação muitos-para-muitos entre alunos e treinos.

## Tecnologias Utilizadas

- **Java 21**
- **Spring Boot 4.2.0**
  - Spring Web MVC
  - Spring Data JPA
  - Spring Boot DevTools
- **Banco de Dados:** H2 Database (em memória) com H2 Console habilitado
- **Lombok**
- **Maven** (via Maven Wrapper `./mvnw`)

## Estrutura do Projeto

```text
src/main/java/ucsal/treinos/
├── TreinosApplication.java       # Classe principal da aplicação
├── controller/
│   ├── AlunoController.java      # Endpoints REST para Alunos
│   └── TreinoController.java     # Endpoints REST para Treinos
├── dto/
│   ├── AlunoDTO.java             # DTO de transferência de Aluno
│   └── TreinoDTO.java            # DTO de transferência de Treino
├── entity/
│   ├── Aluno.java                # Entidade JPA Aluno
│   └── Treino.java               # Entidade JPA Treino
├── repository/
│   ├── AlunoRepository.java      # Repositório JPA de Aluno
│   └── TreinoRepository.java     # Repositório JPA de Treino
└── service/
    ├── AlunoService.java         # Regras de negócio de Aluno
    └── TreinoService.java        # Regras de negócio de Treino
```

## Modelo de Dados

- **Aluno** (`id`, `nome`, `objetivo`, `treinos`)
- **Treino** (`id`, `descricao`, `dataInicio`, `alunos`)
- Relacionamento `@ManyToMany` entre `Aluno` e `Treino` por meio da tabela intermediária `aluno_treino` (`aluno_id`, `treino_id`).

## Como Executar

### Pré-requisitos

- **Java 21** instalado (ou superior compatível)
- Não é necessário ter o Maven instalado globalmente, pois o projeto inclui o Maven Wrapper (`mvnw` / `mvnw.cmd`).

### Executando a aplicação

No Linux/macOS:

```bash
./mvnw spring-boot:run
```

No Windows:

```cmd
mvnw.cmd spring-boot:run
```

A aplicação será iniciada por padrão em `http://localhost:8080`.

### Console do Banco de Dados (H2)

O projeto utiliza o banco em memória `jdbc:h2:mem:treinos` (configurado em `src/main/resources/application.yaml`).

Com a aplicação rodando, acesse o console H2 em:

- URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:treinos`

## Endpoints da API

### Alunos (`/alunos`)

| Método | Rota | Descrição |
| :--- | :--- | :--- |
| `GET` | `/alunos` | Lista todos os alunos |
| `GET` | `/alunos/{id}` | Busca um aluno por ID |
| `POST` | `/alunos` | Cadastra um novo aluno |
| `PUT` | `/alunos/{id}` | Atualiza os dados de um aluno |
| `DELETE` | `/alunos/{id}` | Remove um aluno |
| `PUT` | `/alunos/{id}/treinos/{treinoId}` | Associa um treino a um aluno |
| `DELETE` | `/alunos/{id}/treinos/{treinoId}` | Remove a associação de um treino com o aluno |

**Exemplo de payload (`POST /alunos`):**

```json
{
  "nome": "Maria Silva",
  "objetivo": "Hipertrofia",
  "treinoIds": []
}
```

### Treinos (`/treinos`)

| Método | Rota | Descrição |
| :--- | :--- | :--- |
| `GET` | `/treinos` | Lista todos os treinos |
| `GET` | `/treinos/{id}` | Busca um treino por ID |
| `POST` | `/treinos` | Cadastra um novo treino |
| `PUT` | `/treinos/{id}` | Atualiza os dados de um treino |
| `DELETE` | `/treinos/{id}` | Remove um treino |
| `PUT` | `/treinos/{id}/alunos/{alunoId}` | Associa um aluno a um treino |
| `DELETE` | `/treinos/{id}/alunos/{alunoId}` | Remove a associação de um aluno com o treino |

**Exemplo de payload (`POST /treinos`):**

```json
{
  "descricao": "Treino A - Peito e Tríceps",
  "dataInicio": "2026-11-26"
}
```
