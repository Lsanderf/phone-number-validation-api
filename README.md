# 📱 Phone Number Validation API

API REST desenvolvida em Java com Spring Boot para validação e consulta de informações sobre números telefônicos através da integração com a Numverify API.

## 🎯 Objetivo

Projeto desenvolvido para aprimorar conhecimentos em desenvolvimento back-end, integração com APIs externas, arquitetura em camadas e tratamento de requisições HTTP.

## 🚀 Tecnologias utilizadas

- Java
- Spring Boot
- Spring Web
- Maven
- Gson
- Jackson
- Lombok
- Java HttpClient
- Numverify API
- Postman

## 📌 Funcionalidades

- Validação de números telefônicos.
- Identificação do país e código internacional.
- Consulta da localização.
- Identificação da operadora.
- Identificação do tipo de linha telefônica.
- Tratamento personalizado de exceções.
- Padronização das respostas JSON.
- Proteção da chave de acesso à API.

## 🏗️ Arquitetura

| Camada | Responsabilidade |
|---|---|
| Controller | Gerenciamento das requisições e respostas HTTP. |
| Service | Comunicação com a API externa e validação dos dados. |
| DTO | Desserialização dos dados utilizando Java Record. |
| Model | Representação dos dados retornados ao cliente. |
| Exception Handler | Tratamento centralizado de exceções. |

## 🔗 Endpoint

**GET /numero/validar?numero={numero}**

O número deve incluir o código internacional do país.

### Exemplo de resposta — 200 OK

```json
{
    "codigo_nacional": "+55",
    "estado": "Minas Gerais MG",
    "numero": "5531XXXXXXXXX",
    "operadora": "VIVO Participacoes SA (VIVO)",
    "pais": "Brazil (Federative Republic of)",
    "tipo_de_linha": "mobile"
}
```

### Número inválido — 400 Bad Request

```
Número inválido
```

## ⚙️ Como executar

1. Clone o repositório.
2. Abra o projeto em sua IDE.
3. Carregue as dependências do Maven.
4. Obtenha uma chave de acesso na Numverify API.
5. Configure a variável de ambiente `NUMVERIFY_API_KEY`.
6. Execute a aplicação Spring Boot.
7. Realize as requisições utilizando o Postman.

## 📚 Conceitos aplicados

- REST APIs
- Dependency Injection
- Separation of Concerns
- Data Transfer Objects (DTO)
- Java Records
- JSON Serialization e Deserialization
- Exception Handling
- HTTP Status Codes
- Environment Variables

## 🔮 Melhorias futuras

- Documentação com Swagger/OpenAPI.
- Testes unitários com JUnit e Mockito.
- Testes de integração.
- Containerização com Docker.

## 👨‍💻 Autor

Desenvolvido por Lucca Sander Frisso, estudante de Ciência da Computação na PUC Minas.
