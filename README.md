# 🗄️ DB Factory (Factory Method Pattern)

Projeto em Java demonstrando o uso do padrão de projeto **Factory Method** para criação de bancos de dados.

## 📚 Conceito

O padrão Factory Method permite criar objetos sem expor a lógica de instância ao cliente, promovendo baixo acoplamento.

## 🏗️ Estrutura
br.fatec
├── cliente
├── factory
└── model

## 🔧 Tecnologias
- Java

## ⚙️ Funcionamento

O sistema permite criar diferentes tipos de banco de dados:
- Oracle
- PostgreSQL

A escolha é feita dinamicamente pela Factory.

## ▶️ Como executar

1. Compile o projeto:
```bash
javac br/fatec/**/*.java
```
2. Execute:
```
java br.fatec.cliente.Cliente
```

📌 Padrão utilizado
Factory Method
