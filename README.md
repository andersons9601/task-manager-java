# 📋 Task Manager (Gerenciador de Tarefas)
![Demonstração do Sistema](animacao.gif)
Um aplicativo Desktop completo desenvolvido em **Java**, focado em gerenciar tarefas do dia a dia. Este projeto foi construído para consolidar conhecimentos avançados em Arquitetura de Software, Banco de Dados Relacional e Testes Automatizados.

## 🚀 Funcionalidades

* **CRUD Completo:** Criação, leitura, atualização e exclusão de tarefas.
* **Interface Gráfica (GUI):** Interface intuitiva e limpa construída com JavaFX.
* **Persistência de Dados:** Salvamento de tarefas em banco de dados relacional local (SQLite).
* **Segurança UX:** Caixas de diálogo de confirmação para ações críticas (como exclusão).
* **Feedback Visual:** Alertas de sucesso e erro integrados à interface.

## 🛠️ Tecnologias e Ferramentas Utilizadas

* **Linguagem:** Java
* **Interface Gráfica:** JavaFX (com FXML)
* **Banco de Dados:** SQLite e JDBC
* **Testes Automatizados:** JUnit 5
* **IDE:** Visual Studio Code (VS Code)

## 🧠 Arquitetura e Conceitos Aplicados

O projeto foi estruturado seguindo boas práticas de mercado para garantir que o código seja limpo, testável e escalável:

* **Padrão MVC (Model-View-Controller):** Separação clara entre a lógica de negócios, a interface do usuário e o controle de ações.
* **Padrão DAO (Data Access Object):** Isolamento de toda a lógica de comunicação com o banco de dados.
* **Generics:** Implementação de uma interface genérica (`IGenericDAO<T>`) para padronizar e facilitar a criação de futuros repositórios.
* **Testes Unitários e Banco em Memória:** Utilização do JUnit para garantir o funcionamento do DAO através de um banco de dados virtual em memória RAM (`jdbc:sqlite::memory:`), mantendo o banco de dados de produção intacto durante os testes.

## ⚙️ Como Executar o Projeto

### Pré-requisitos
* Java Development Kit (JDK) instalado.
* JavaFX SDK configurado no seu ambiente.
* Bibliotecas do SQLite (`sqlite-jdbc`) e JUnit Standalone na pasta `lib`.

### Passos
1. Clone este repositório:
   ```bash
   git clone [https://github.com/andersons9601/task-manager-java](https://github.com/andersons9601/task-manager-java)