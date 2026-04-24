# Desafio Backend Frameworks

## 📌 Objetivo
Este projeto demonstra a criação de duas aplicações backend utilizando Node.js com Express e Java com Spring Boot, aplicando a arquitetura MVC.

---

## ⚖️ Comparação entre frameworks

### Node.js + Express
- Mais simples de iniciar
- Código mais curto
- Ideal para projetos rápidos

### Java + Spring Boot
- Mais estruturado
- Mais verboso
- Melhor para sistemas grandes

---

## 🧱 Arquitetura em Camadas

### Model
Responsável pelos dados e regras de negócio.

### Controller
Responsável por receber requisições e retornar respostas.

### Service
Responsável pela lógica da aplicação.

---

## 🔄 Comunicação entre camadas

O fluxo funciona da seguinte forma:

Cliente → Controller → Service → Model → Resposta

---

## 📁 Estrutura do Projeto

- /node-express
- /java-springboot