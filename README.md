# 💈 Barbershop Scheduler API

> Sistema de agendamento para barbearias desenvolvido com Spring Boot

[![Java](https://img.shields.io/badge/Java-17-orange.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.4.12-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](https://opensource.org/licenses/Apache-2.0)
[![Status](https://img.shields.io/badge/Status-Em%20Desenvolvimento-yellow.svg)](https://github.com)

## 📋 Sobre o Projeto

O **Barbershop Scheduler** é uma API REST robusta desenvolvida para gerenciar agendamentos em barbearias. O sistema permite o cadastro de barbeiros, serviços, disponibilidades e agendamentos, facilitando a organização e gestão do negócio.

> ⚠️ **Nota**: Este projeto está em desenvolvimento ativo. Novas funcionalidades estão sendo implementadas continuamente.

## 🚀 Funcionalidades

### ✅ Implementadas

- **Gestão de Barbeiros (CRUD completo)**
  - Criar, listar, buscar por ID, atualizar e deletar barbeiros
  - Controle de status ativo/inativo
  
- **Gestão de Serviços (CRUD completo)**
  - Cadastro de serviços com nome, preço e duração
  - Operações completas de CRUD

- **Gestão de Disponibilidade (CRUD completo)**
  - Definir horários disponíveis por barbeiro e dia da semana
  - Consultar disponibilidades por barbeiro
  
- **Gestão de Agendamentos**
  - Criar agendamentos vinculando barbeiro, serviço e horário
  - Buscar horários disponíveis considerando:
    - Horários de funcionamento do barbeiro
    - Duração do serviço
    - Agendamentos já existentes
  
- **Documentação Automática**
  - Interface Swagger UI para testes interativos
  - Documentação OpenAPI 3.0 completa

### 🔜 Próximas Funcionalidades

- CRUD completo de Agendamentos (listar, atualizar, cancelar)
- Validação de conflitos de horários
- Sistema de notificações
- Histórico de agendamentos
- Relatórios gerenciais
- Autenticação e autorização

## 🛠️ Tecnologias Utilizadas

- **Java 17** - Linguagem de programação
- **Spring Boot 3.4.12** - Framework principal
- **Spring Data JPA** - Persistência de dados
- **H2 Database** - Banco de dados em memória (desenvolvimento)
- **PostgreSQL** - Banco de dados (produção)
- **SpringDoc OpenAPI** - Documentação da API
- **Maven** - Gerenciamento de dependências

## 📐 Arquitetura

O projeto segue os princípios da **Clean Architecture** e **Domain-Driven Design (DDD)**, organizando o código em camadas bem definidas:

```
scheduler/
├── domain/                    # Camada de Domínio
│   ├── entities/             # Entidades de negócio
│   ├── repositories/         # Interfaces de repositórios
│   └── exceptions/           # Exceções de domínio
├── application/              # Camada de Aplicação
│   ├── dtos/                 # Data Transfer Objects
│   └── services/             # Casos de uso
└── infra/                    # Camada de Infraestrutura
    ├── db/                   # Implementação de repositórios
    │   └── models/          # Modelos JPA
    ├── http/                 # Controllers REST
    │   └── exceptions/      # Handlers de exceções
    └── config/              # Configurações
```

## 🚦 Começando

### Pré-requisitos

- Java 17 ou superior
- Maven 3.6+
- (Opcional) Docker para PostgreSQL

### Instalação e Execução

1. **Clone o repositório**
```bash
git clone <repository-url>
cd scheduler
```

2. **Compile o projeto**
```bash
mvn clean install
```

3. **Execute a aplicação**
```bash
mvn spring-boot:run
```

A aplicação estará disponível em `http://localhost:8080`

## 📚 Documentação da API

Após iniciar a aplicação, acesse:

- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8080/v3/api-docs

### Principais Endpoints

#### Barbeiros
- `POST /barbers` - Criar barbeiro
- `GET /barbers` - Listar todos os barbeiros
- `GET /barbers/{id}` - Buscar barbeiro por ID
- `PUT /barbers/{id}` - Atualizar barbeiro
- `DELETE /barbers/{id}` - Deletar barbeiro

#### Serviços
- `POST /services` - Criar serviço
- `GET /services` - Listar todos os serviços
- `GET /services/{id}` - Buscar serviço por ID
- `PUT /services/{id}` - Atualizar serviço
- `DELETE /services/{id}` - Deletar serviço

#### Disponibilidade
- `POST /barber-availability` - Criar disponibilidade
- `GET /barber-availability` - Listar todas as disponibilidades
- `GET /barber-availability/{id}` - Buscar por ID
- `GET /barber-availability/barber/{barberId}` - Listar por barbeiro
- `PUT /barber-availability/{id}` - Atualizar disponibilidade
- `DELETE /barber-availability/{id}` - Deletar disponibilidade

#### Agendamentos
- `POST /appointments` - Criar agendamento
- `GET /appointments/available-times` - Buscar horários disponíveis
  - Query params: `barberId`, `serviceId`, `date`

## 📝 Exemplos de Uso

### Criar um Barbeiro
```bash
curl -X POST http://localhost:8080/barbers \
  -H "Content-Type: application/json" \
  -d '{
    "name": "João Silva",
    "active": true
  }'
```

### Criar Disponibilidade
```bash
curl -X POST http://localhost:8080/barber-availability \
  -H "Content-Type: application/json" \
  -d '{
    "barberId": 1,
    "dayOfWeek": "MONDAY",
    "startTime": "08:00:00",
    "endTime": "18:00:00"
  }'
```

### Buscar Horários Disponíveis
```bash
curl "http://localhost:8080/appointments/available-times?barberId=1&serviceId=1&date=2024-12-13"
```

## 🗄️ Modelo de Dados

### Entidades Principais

- **Barber**: Barbeiros cadastrados
- **Service**: Serviços oferecidos
- **BarberAvailability**: Disponibilidade de horários por barbeiro
- **Appointment**: Agendamentos realizados

### Relacionamentos

- Um barbeiro pode ter várias disponibilidades (1:N)
- Um agendamento pertence a um barbeiro (N:1)
- Um agendamento pertence a um serviço (N:1)

## 🔧 Configuração

### Banco de Dados

Por padrão, a aplicação usa H2 em memória. Para usar PostgreSQL:

1. Configure o `application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/scheduler
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha
spring.jpa.hibernate.ddl-auto=update
```

## 🧪 Testes

```bash
mvn test
```

## 🤝 Contribuindo

Contribuições são bem-vindas! Por favor:

1. Fork o projeto
2. Crie uma branch para sua feature (`git checkout -b feature/AmazingFeature`)
3. Commit suas mudanças (`git commit -m 'Add some AmazingFeature'`)
4. Push para a branch (`git push origin feature/AmazingFeature`)
5. Abra um Pull Request

## 📄 Licença

Este projeto está sob a licença Apache 2.0. Veja o arquivo `LICENSE` para mais detalhes.

## 👥 Autores

- **Barbershop Team** - *Desenvolvimento inicial*

## 📞 Contato

- Email: contact@barbershop.com
- Website: [Em breve]

---

⭐ Se este projeto foi útil para você, considere dar uma estrela no repositório!

**Status do Projeto**: 🚧 Em Desenvolvimento Ativo

