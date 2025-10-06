# 💼 Sistema de Cadastro e Consulta de Clientes

Este projeto foi desenvolvido como parte do meu aprendizado em **Engenharia de Software** e tem como objetivo demonstrar o funcionamento de um **CRUD completo** (Cadastrar, Consultar, Atualizar e Excluir) utilizando **Java com Spring Boot** e **MySQL**.  
A aplicação roda direto no terminal e é uma ótima base para quem deseja entender como funciona a comunicação entre uma aplicação Java e um banco de dados relacional.

---

## 🎯 Objetivo do Projeto

Construir uma aplicação simples e bem estruturada que permita gerenciar clientes de forma prática, com foco em:

- Organização de código (boas práticas);
- Conexão com banco de dados MySQL;
- Segurança das credenciais via variáveis de ambiente;
- Experiência prática com Spring Boot e JDBC.

---

## ⚙️ Funcionalidades

🧩 **Cadastrar cliente** — nome, CPF, e-mail e telefone  
📋 **Listar clientes** — exibe todos os clientes cadastrados  
🔍 **Pesquisar cliente** — busca por CPF  
✏️ **Atualizar cliente** — altera dados existentes  
🗑️ **Excluir cliente** — remove o registro do banco de dados  

---

## 🧠 Tecnologias e Ferramentas

| Tecnologia | Função |
|-------------|--------|
| **Java 17+** | Linguagem principal |
| **Spring Boot 3.x** | Estrutura do projeto e conexão com o banco |
| **MySQL** | Banco de dados relacional |
| **Maven** | Gerenciador de dependências |
| **IntelliJ IDEA** | IDE de desenvolvimento |
| **Git & GitHub** | Versionamento e portfólio |

---

## 🗄️ Estrutura da Tabela

sql
CREATE TABLE clientes (
  id INT NOT NULL AUTO_INCREMENT,
  nome VARCHAR(100) NOT NULL,
  cpf VARCHAR(20) NOT NULL,
  email VARCHAR(100),
  telefone VARCHAR(20),
  PRIMARY KEY (id),
  UNIQUE KEY (cpf)
);
