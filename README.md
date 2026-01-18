# Vshape API

![Java](https://img.shields.io/badge/Java-21-orange?style=flat-square&logo=java)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.5-brightgreen?style=flat-square&logo=springboot)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-15-blue?style=flat-square&logo=postgresql)
![Docker](https://img.shields.io/badge/Docker-24-blue?style=flat-square&logo=docker)
![AI](https://img.shields.io/badge/AI-Google_Gemini-purple?style=flat-square)

## Sobre
Ecossistema backend de alta performance para saúde preditiva e fitness, utilizando IA Generativa para personalização extrema de treinos e dietas.

## Features Principais
- **Assinaturas Premium:** Controle de acesso via Spring AOP e integração com PagSeguro.
- **Relatórios de IA:** Geração de dicas diárias e relatórios semanais via Google Gemini.
- **Gestão de Treinos:** Catálogo de exercícios e registro de sessões executadas.
- **Gestão de Dietas:** Planejamento de refeições e registro de adesão.
- **Dashboard do Usuário:** Visão consolidada de progresso e métricas corporais.

## Tecnologias
- **Linguagem:** Java 21 (LTS)
- **Framework:** Spring Boot 3.5 (Web, Data JPA, Security, AOP, Validation)
- **Banco de Dados:** PostgreSQL (Produção), H2 (Testes)
- **Segurança:** Autenticação Stateless via JWT (jjwt)
- **IA:** Integração reativa com Google Gemini API via WebClient
- **Qualidade:** JaCoCo para cobertura de testes unitários

## Pré-requisitos
- Java JDK 21
- Docker e Docker Compose
- Maven 3.9+

## Como Executar

### 1. Clonar o repositório
```bash
git clone <repository-url>
cd vshape
```

### 2. Configurar Variáveis (Opcional)
Edite o arquivo `src/main/resources/application.properties` para configurar sua `GEMINI_API_KEY` caso queira utilizar as funções de IA.

### 3. Rodar via Docker (Recomendado)
```bash
docker-compose up -d
```
A API estará disponível em `http://localhost:8080`.

### 4. Rodar via Maven
```bash
./mvnw clean install
./mvnw spring-boot:run
```

## Endpoints e Documentação
- **Swagger UI:** `http://localhost:8080/swagger-ui.html`
- **Health Check:** `GET /api/health`
- **Auth:** `POST /api/auth/login`
- **Relatório IA:** `POST /api/ai/reports/daily` (Requer Premium)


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