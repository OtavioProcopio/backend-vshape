# VShape

Aplicação Spring Boot para gerenciamento de fitness, nutrição e assinaturas premium.

## Sobre

VShape é uma API REST para plataforma de fitness que permite:
- Gerenciamento de usuários e perfis
- Criação e acompanhamento de treinos
- Planejamento de dietas e refeições
- Sistema de assinaturas com integração PagSeguro
- Assistente IA para recomendações

## Tecnologias

- Java 21
- Spring Boot 3.2
- PostgreSQL
- JWT Authentication
- Docker
- Maven

## Como executar

### Configuração
1. Configure o banco PostgreSQL
2. Edite `application.properties` com suas credenciais

### Com Docker
```bash
docker-compose up
```

## Estrutura

```
src/main/java/bit3/union/vshape/
├── VshapeApplication.java
├── auth/          # Autenticação JWT
├── user/          # Gestão de usuários
├── workout/       # Sistema de treinos
├── diet/          # Sistema de dietas
├── subscription/  # Assinaturas premium
├── ai/            # Assistente IA
└── shared/        # Utilitários
```

## API Endpoints

## Swagger

Documentação da API disponível em `/swagger-ui.html` quando a aplicação estiver rodando.

### Autenticação
- `POST /api/auth/login`
- `POST /api/auth/register`

### Usuários
- `GET /api/users/me`
- `PUT /api/users/profile`

### Treinos
- `GET /api/workouts`
- `POST /api/workouts`

### Dietas
- `GET /api/diets`
- `POST /api/diets`

### Assinaturas
- `POST /api/subscriptions/premium`
- `GET /api/subscriptions/me`

## Testes

```bash
mvn test
```

- Testes unitários com JUnit 5 e Mockito
- Testes de integração com Spring Boot Test
- Cobertura de testes > 80%
- 152 testes totais.

## Arquitetura

### Camadas
- **Controller**: Endpoints REST e validação de entrada
- **Service**: Lógica de negócio e regras
- **Repository**: Acesso a dados com JPA
- **Domain**: Entidades e modelos de dados

### Segurança
- JWT para autenticação
- Controle de acesso baseado em roles
- Endpoints premium protegidos

### Integrações
- PagSeguro para pagamentos
- Gemini AI para recomendações
- PostgreSQL como banco de dados

## Desenvolvimento

Para contribuir:
1. Faça fork do projeto
2. Crie uma branch para sua feature
3. Faça commit das mudanças
4. Abra um Pull Request