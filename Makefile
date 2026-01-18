# Makefile para automação do projeto VShape

.PHONY: help up down build run test validate clean docker-run

# Variáveis
MVN = ./mvnw
DOCKER_COMPOSE = docker-compose

help:
	@echo "Comandos disponíveis:"
	@echo "  make up          - Inicia o banco de dados (Docker)"
	@echo "  make down        - Para todos os serviços (Docker)"
	@echo "  make run         - Inicia o banco e executa a aplicação localmente"
	@echo "  make docker-run  - Executa tudo via Docker (App + DB)"
	@echo "  make build       - Compila o projeto e gera o arquivo JAR"
	@echo "  make test        - Executa os testes unitários e de integração"
	@echo "  make validate    - Executa limpeza, compilação e testes (Validação completa)"
	@echo "  make test-api    - Executa testes funcionais nos endpoints (Requer app rodando)"
	@echo "  make logs-db     - Mostra os logs do banco de dados"
	@echo "  make clean       - Remove artefatos de build (target/)"

up:
	@echo "Iniciando o banco de dados..."
	$(DOCKER_COMPOSE) up -d db

down:
	@echo "Parando os serviços..."
	$(DOCKER_COMPOSE) down

logs-db:
	$(DOCKER_COMPOSE) logs -f db

build:
	@echo "Compilando o projeto..."
	$(MVN) clean package -DskipTests

run: up
	@echo "Iniciando a aplicação localmente..."
	@# Carrega variáveis do .env se existir para o processo do Maven
	@if [ -f .env ]; then \
		export $$(cat .env | grep -v '^#' | xargs) && $(MVN) spring-boot:run; \
	else \
		$(MVN) spring-boot:run; \
	fi

docker-run:
	@echo "Iniciando tudo via Docker Compose..."
	$(DOCKER_COMPOSE) up --build

test:
	@echo "Executando testes unitários..."
	$(MVN) test

test-api:
	@echo "Executando testes de endpoints..."
	@bash scripts/test-api.sh

validate:
	@echo "Validando projeto (clean, compile, test)..."
	$(MVN) clean compile test

clean:
	@echo "Limpando o projeto..."
	$(MVN) clean
