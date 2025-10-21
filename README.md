# ☁️ Spring Boot Cloud 3

![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.6-brightgreen?logo=springboot)
![Spring Cloud](https://img.shields.io/badge/Spring%20Cloud-2024.x-blue?logo=spring)
![Java](https://img.shields.io/badge/Java-25-orange?logo=openjdk)
![Build](https://img.shields.io/badge/Build-Maven-lightgrey?logo=apachemaven)
![License](https://img.shields.io/badge/License-MIT-green)

---

## 🧩 Visão Geral

Este projeto demonstra uma **arquitetura de microserviços baseada em Spring Boot 3** e **Spring Cloud**, com **descoberta de serviços (Eureka)** e **roteamento inteligente via Gateway**.  
Todos os serviços se registram automaticamente no **Discovery Server** e podem ser acessados centralmente através do **Gateway**, que roda na porta **`:8080`**.

---

## 🚀 Tecnologias Utilizadas

- **Java:** JDK 25  
- **Spring Boot:** 3.5.6  
- **Spring Cloud:** 2025.x (compatível com Spring Boot 3.5.x)
- **Spring Cloud Netflix (Eureka Server & Client)**
- **Spring Cloud Gateway**
- **Maven** para build e dependências

---

## 🧠 Arquitetura

![Arquitetura do Projeto](A_flowchart-style_diagram_illustrates_a_microservi.png)

- O **Discovery Server (Eureka)** mantém o registro de todos os serviços.
- O **Gateway** consulta o Eureka dinamicamente para encontrar e rotear as requisições.
- Os serviços **hello** e **teste** usam o **Discovery Client** para se registrarem automaticamente.

---

## 📂 Estrutura do Projeto

| Serviço | Descrição | Porta Local | Observações |
|----------|------------|-------------|--------------|
| **discovery-server** | Servidor Eureka responsável por registrar e descobrir os serviços. | `8761` | Painel: [http://localhost:8761](http://localhost:8761) |
| **gateway** | Centraliza e roteia as requisições para os serviços registrados. | `8080` | Ponto de entrada principal da aplicação |
| **service-hello** | Serviço de exemplo que retorna mensagens de saudação. | (`server.port=8082`) | Registrado no Discovery |
| **service-teste** | Serviço de teste para demonstração. | (`server.port=8081`) | Registrado no Discovery |

---

## ⚙️ Como Funciona

1. Inicie o **Discovery Server** primeiro (`porta 8761`).
2. Em seguida, inicie o **Gateway** e os serviços (`service-hello` e `service-teste`).
3. O **Eureka** registrará automaticamente os serviços disponíveis.
4. Todas as chamadas passam pelo **Gateway (porta 8080)**.

Exemplo de requisições:
```bash
# Acessar o service-hello via Gateway
curl http://localhost:8080/service-hello/hello

# Acessar o service-teste via Gateway
curl http://localhost:8080/service-teste/hello
```

---

## 🧰 Dependências Principais

### Discovery Server (Eureka)
```xml
<dependency>
  <groupId>org.springframework.cloud</groupId>
  <artifactId>spring-cloud-starter-netflix-eureka-server</artifactId>
</dependency>
```

### Discovery Client (para serviços)
```xml
<dependency>
  <groupId>org.springframework.cloud</groupId>
  <artifactId>spring-cloud-starter-netflix-eureka-client</artifactId>
</dependency>
```

### Gateway
```xml
<dependency>
  <groupId>org.springframework.cloud</groupId>
  <artifactId>spring-cloud-starter-gateway</artifactId>
</dependency>
```

---


## 🌐 Endpoints Principais

| Serviço | URL via Gateway | Descrição |
|----------|------------------|------------|
| **Discovery Dashboard** | [http://localhost:8761](http://localhost:8761) | Visualização dos serviços registrados |
| **Hello Service** | [http://localhost:8080/service-hello/hello](http://localhost:8080/service-hello/hello) | Mensagem de saudação |
| **Teste Service** | [http://localhost:8080/service-teste/hello/ola](http://localhost:8080/service-teste/hello/ola) | Endpoint de teste |

---

## 🧑‍💻 Autor

**Leonardo Delazari (Delazero)**  
[![GitHub](https://img.shields.io/badge/GitHub-Delazero-black?logo=github)](https://github.com/Delazero)

---

## 🪶 Licença

Este projeto é distribuído sob a licença **MIT**.  
Sinta-se livre para usar, estudar e adaptar para seus próprios projetos.
