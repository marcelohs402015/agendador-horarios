# Agendador de Horários - API para Salão de Beleza

Este projeto é uma API REST desenvolvida para gerenciar agendamentos de horários em salões de beleza. O sistema permite o cadastro de clientes, profissionais, serviços e o agendamento de horários.

## 🚀 Tecnologias Utilizadas

*   **Java**
*   **Spring Boot**
*   **Spring Data JPA**
*   **H2 Database** (Banco de dados em memória para desenvolvimento/testes)
*   **Maven**

## ⚙️ Configuração e Execução

### Pré-requisitos

*   JDK 17 ou superior instalado.
*   Maven instalado (ou utilize o wrapper `mvnw` incluído).

### Como rodar a aplicação

1.  Clone o repositório:
    ```bash
    git clone https://github.com/seu-usuario/agendador-horarios.git
    ```
2.  Navegue até a pasta do projeto:
    ```bash
    cd agendador-horarios
    ```
3.  Execute a aplicação usando o Maven Wrapper:
    *   **Windows:**
        ```cmd
        ./mvnw.cmd spring-boot:run
        ```
    *   **Linux/Mac:**
        ```bash
        ./mvnw spring-boot:run
        ```

A aplicação estará disponível em `http://localhost:8080`.

## 🗄️ Banco de Dados (H2)

O projeto está configurado para utilizar o banco de dados H2 em memória.
Para acessar o console do H2:

1.  Inicie a aplicação.
2.  Acesse `http://localhost:8080/h2-console` no navegador.
3.  Utilize as seguintes credenciais (conforme `application.properties`):
    *   **JDBC URL:** `jdbc:h2:mem:testdb`
    *   **User Name:** `sa`
    *   **Password:** (deixe em branco)

## 📌 Endpoints da API

Abaixo estão os exemplos de chamadas para os endpoints disponíveis.

### 1. Criar Agendamento
**POST** `/agendamentos`

**Corpo da Requisição (JSON):**
```json
{
  "servico": "Corte de Cabelo",
  "profissional": "Ana Silva",
  "dataHoraAgendamento": "2023-11-15T14:30:00",
  "cliente": "Maria Oliveira"
}
```

### 2. Buscar Agendamentos do Dia
**GET** `/agendamentos`

**Parâmetros:**
*   `data`: Data para consulta (formato `YYYY-MM-DD`)

**Exemplo de chamada:**
`GET /agendamentos?data=2023-11-15`

### 3. Atualizar Agendamento
**PUT** `/agendamentos`

**Parâmetros (para identificar o agendamento a ser alterado):**
*   `cliente`: Nome do cliente
*   `dataHoraAgendamento`: Data e hora do agendamento original (formato ISO-8601)

**Corpo da Requisição (Novos dados):**
```json
{
  "servico": "Coloração",
  "profissional": "Ana Silva",
  "dataHoraAgendamento": "2023-11-15T16:00:00",
  "cliente": "Maria Oliveira"
}
```

**Exemplo de chamada:**
`PUT /agendamentos?cliente=Maria%20Oliveira&dataHoraAgendamento=2023-11-15T14:30:00`

### 4. Deletar Agendamento
**DELETE** `/agendamentos`

**Parâmetros:**
*   `cliente`: Nome do cliente
*   `dataHoraAgendamento`: Data e hora do agendamento (formato ISO-8601)

**Exemplo de chamada:**
`DELETE /agendamentos?cliente=Maria%20Oliveira&dataHoraAgendamento=2023-11-15T16:00:00`

## 🤝 Contribuição

Sinta-se à vontade para abrir issues e enviar pull requests.
