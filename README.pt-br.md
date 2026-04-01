# 💰 Expense Manager

*Leia em outro idioma: [🇺🇸 English](README.md)*

Um sistema escalável de controle de despesas financeiras construído em Java, focado na evolução arquitetural e boas práticas.

## 📌 Sobre o Projeto

Este projeto nasceu de uma demanda acadêmica com tema livre. Escolhi desenvolver um gerenciador de despesas com um objetivo principal: **aplicar e consolidar os fundamentos de Programação Orientada a Objetos (POO)** na prática.

Mais do que apenas entregar um trabalho universitário, a proposta arquitetural do projeto foi desenhada para permitir a evolução do sistema em etapas claras, saindo de uma base simples até se tornar uma aplicação web moderna.

## 🚀 Versão Atual (v1.0.0)

A primeira release foca na base lógica da aplicação e na manipulação de arquivos.

* **Interface:** Aplicação via Console (Terminal).
* **Armazenamento de Dados:** Persistência local utilizando arquivos JSON.
* **Bibliotecas:** Uso do **Gson** para serialização e desserialização dos objetos Java.
* **Foco de Aprendizado:** Encapsulamento, regras de negócio, separação de responsabilidades e I/O de arquivos.

## 🗺️ Perspectivas e Roadmap

O projeto está estruturado para evoluir de forma cumulativa. Os próximos passos documentados para as futuras releases são:

- [x] **v1.0.0:** Aplicação Console + Persistência em JSON.
- [ ] **v2.0.0 (Próxima Meta):** Transformação em uma **API RESTful** completa. O armazenamento em arquivos será substituído por um Banco de Dados Relacional, utilizando o ecossistema **Spring Boot** (Spring Web, Spring Data JPA, Hibernate).
- [ ] **v3.0.0:** Evolução para uma aplicação **Full-Stack**, com a construção e integração de um Frontend para consumir a API.

## 🛠️ Como Executar a Versão Atual

1. Clone o repositório.
2. Certifique-se de ter o Java JDK instalado.
3. Importe o projeto na sua IDE de preferência e adicione a dependência do Gson.
4. Execute a classe principal para iniciar o menu no console.