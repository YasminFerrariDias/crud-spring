# Crud-Spring

API REST de cursos desenvolvida com Java e Spring Boot, baseada no curso CRUD Angular + Spring da Loiane Groner. Projeto de estudo em desenvolvimento.

## Tecnologias

- Java 25
- Spring Boot
- Spring Data JPA
- H2 (banco em memória)
- Maven

## Como rodar

Requer o JDK 25 instalado.

```bash
git clone https://github.com/YasminFerrariDias/crud-spring.git
cd crud-spring
./mvnw spring-boot:run
```

A API sobe em `http://localhost:8081`. Os dados ficam em memória e são apagados ao reiniciar.

## Rotas

| Método | Rota | Descrição |
|--------|------|-----------|
| GET | `/api/courses` | Lista os cursos |
| GET | `/api/courses/{id}` | Busca um curso |
| POST | `/api/courses` | Cria um curso |
| PUT | `/api/courses/{id}` | Atualiza um curso |
| DELETE | `/api/courses/{id}` | Remove um curso |

## Próximos passos

- Validação dos dados
- Testes do controller
- Integração com o front-end em Angular
