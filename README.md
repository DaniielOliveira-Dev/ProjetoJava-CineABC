# ProjetoJava-CineABC

📌 Sobre o Projeto

Este projeto consiste em um sistema desktop desenvolvido em Java, com o objetivo de gerenciar operações básicas de um cinema, como cadastro de filmes, sessões, salas e venda de ingressos.

A aplicação segue uma arquitetura em camadas (MVC adaptado com DAO e Service), promovendo organização, reutilização de código e separação de responsabilidades.

⚙️ Funcionalidades
🎥 Cadastro, edição, exclusão e listagem de filmes
🏢 Gerenciamento de salas de cinema
🕒 Controle de sessões (data, horário e filme)
🎟️ Venda de ingressos com controle de poltronas
📊 Geração de relatório com:
Filme mais vendido
Sessão com maior ocupação
Sessão com menor ocupação
🧱 Arquitetura do Projeto

O sistema foi estruturado em camadas:

Models → Representação das entidades (Filme, Sessão, Ingresso, Sala)
DAO (Data Access Object) → Responsável pelo acesso ao banco de dados
Service → Camada de regras de negócio
Views → Interface gráfica desenvolvida com Swing
🛠️ Tecnologias Utilizadas
Java (JDK 17+ ou 21)
Swing (Interface gráfica)
MySQL (Banco de dados)
JDBC (Conexão com banco)
NetBeans (IDE utilizada)
🗄️ Banco de Dados

O sistema utiliza um banco relacional com tabelas como:

Filme
Sessao
Sala
Ingresso

Com relacionamentos entre elas (FKs), garantindo integridade dos dados.

🚀 Objetivo

O projeto foi desenvolvido com fins acadêmicos, com foco no aprendizado de:

Programação orientada a objetos
Arquitetura em camadas
Integração com banco de dados
Boas práticas de desenvolvimento
📌 Possíveis Melhorias Futuras
Interface mais moderna (JavaFX ou Web)
Sistema de autenticação de usuários
Relatórios mais detalhados
Integração com API externa de filmes
👨‍💻 Autor

Desenvolvido por Daniel de Oliveira Moreira
