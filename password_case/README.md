
# 🔐 Password Validation API

Este projeto é uma API REST desenvolvida em Java com Spring Boot que valida senhas com base em critérios específicos de segurança. A solução foi construída como parte de um case técnico, com foco em boas práticas de design, testes e documentação.

---
## 🛠️ Tecnologias utilizadas
- Java 17
- Spring Boot
- Maven
- SLF4J + Logback
- JUnit 5
- Mockito
- JaCoCo

## 📂 Estrutura do projeto
```
src/
├── main/java/org/vaga799383
│   ├── controller
│   │   └── PasswordController.java
│   ├── dto
│   │   ├── PasswordRequest.java
│   │   └── PasswordResponse.java
│   ├── service
│   │   └── PasswordService.java
│   └── PasswordApplication.java
│
└── test/java
    ├── PasswordApplicationTest.java
    ├── PasswordControllerTest.java
    ├── PasswordRequestTest.java
    ├── PasswordResponseTest.java
    └── PasswordServiceTest.java
```

## 🚀 Como executar o projeto

### Pré-requisitos
- Java 17
- Maven 3.8+
- IDE como IntelliJ ou VS Code (opcional)
- Insomnia ou Postmann para rodar a requisição

### Passos para rodar localmente

```bash
# Clonar o repositório
git clone https://github.com/biancagabriel14/password_case.git
cd password_case

# Compilar e rodar os testes
mvn clean test

# Executar a aplicação
mvn spring-boot:run
``` 
A API estará disponível em: **http://localhost:8080/v1/password/validate**

## 📫 Como usar a API

### Estrutura do endpoint:
 
POST /v1/password/validate

Código da requisição:
```
  curl -X POST http://localhost:8080/v1/password/validate \
     -H "Content-Type: application/json" \
     -d '{"password":"AbTp9!fok"}
```

```json
Request:
{ 
  "password": "AbTp9!fok"
}

Response:
{
  "valid": true
}
```

## 📌 Premissas assumidas
Espaços em branco são considerados inválidos e causam falha na validação.

Caracteres fora da tabela ASCII são ignorados na contagem de repetição.

A  API não retorna mensagens de erro detalhadas por segurança, apenas o booleano valid.

## ✅ Regras de validação da senha

A senha será considerada válida se atender a todos os seguintes critérios:
- Mínimo de 9 caracteres
- Pelo menos 1 dígito
- Pelo menos 1 letra minúscula
- Pelo menos 1 letra maiúscula
- Pelo menos 1 caractere especial: !@#$%^&*()-+
- Nenhum caractere repetido
- Nenhum espaço em branco

🔍 Validações adicionais:
- Contagem de quantos caractres repetidos 

## 🧠 Decisões de implementação Separação de responsabilidades

 A lógica de validação foi isolada na classe PasswordService, mantendo o controller enxuto e focado na orquestração da requisição.

Validação por etapas: Cada critério é avaliado individualmente, com logs detalhados para facilitar o diagnóstico.

Uso de Pattern para caracteres especiais: Evita múltiplas comparações manuais e melhora a legibilidade.

ASCII tracking: Um array de contagem foi usado para detectar caracteres repetidos de forma eficiente.

Clean Code e SOLID: O código segue princípios de coesão, baixo acoplamento e legibilidade.

## 📜 Estrutura de Logs

O projeto utiliza **SLF4J com Logback** para registro de eventos durante o ciclo de vida da aplicação.

### 📍 Localização dos Logs
- `PasswordController`: registra eventos de entrada e saída das requisições.
- `PasswordService`: registra detalhes da validação da senha (regras atendidas ou violadas).

### 🔎 Níveis de Log Utilizados
- `INFO`: Informações gerais de fluxo normal.
- `WARN`: Avisos para situações inesperadas, mas não críticas (ex.: requisição sem campo `password`).
- `ERROR`: Erros que impedem o processamento da requisição (ex.: valor nulo recebido).

### 🧾 Estrutura de Mensagens

- **PasswordController**
    - `INFO`: "Recebida requisição de validação de senha"
    - `WARN`: "Requisição inválida: campo password ausente"
    - `INFO`: "Resultado da validação: {true/false}"

- **PasswordService**
    - `ERROR`: "❌ Senha inválida: valor nulo recebido"
    - `INFO`: "❌ Senha inválida: tamanho menor que 9 caracteres (tamanho={})"
    - `INFO`: "❌ Senha inválida: contém espaço em branco"
    - `INFO`: "❌ Senha inválida: contém {n} caracteres repetidos → [lista]"
    - `INFO`: "❌ Senha inválida: falta pelo menos 1 dígito"
    - `INFO`: "❌ Senha inválida: falta pelo menos 1 letra maiúscula"
    - `INFO`: "❌ Senha inválida: falta pelo menos 1 letra minúscula"
    - `INFO`: "❌ Senha inválida: falta pelo menos 1 caractere especial (!@#$%^&*()-+)"
    - `INFO`: "✅ Senha válida"

### 🖥️ Exemplo de Saída no Console

```text
INFO  PasswordController - Recebida requisição de validação de senha
WARN  PasswordController - Requisição inválida: campo password ausente
INFO  PasswordController - Resultado da validação: false

ERROR PasswordService   - ❌ Senha inválida: valor nulo recebido
INFO  PasswordService   - ❌ Senha inválida: falta pelo menos 1 dígito
INFO  PasswordService   - ✅ Senha válida
```


##  🧪 Testes e Cobertura de Código

- **Unitários**: `PasswordServiceTest` cobre todas as regras de validação.
- **Integração**: `PasswordControllerTest` valida o endpoint com `MockMvc`.
- **DTOs e Application**: garantem a execução da aplicação e serialização de objetos.

### 🎯 Meta de Cobertura
O projeto foi desenvolvido com meta mínima de **97%** de cobertura.  

Resultado atual:
- **Classes:** 100%
- **Métodos:** 100%
- **Linhas:** 100%
- **Branches:** 97%

### 📊 Relatório JaCoCo
O relatório pode ser gerado com:

```bash
mvn jacoco:report
```



