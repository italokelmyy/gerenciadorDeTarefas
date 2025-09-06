# Gerenciador de Tarefas

## Como Executar com Docker

### Pré-requisitos

*   Docker
*   Docker Compose
*   Java (para gerar o keystore)

### Passos

1.  **Clone o repositório:**

    ```bash
    git clone https://github.com/italokelmyy/gerenciadorDeTarefas.git
    cd gerenciadorDeTarefas
    ```

2.  **Gere o Keystore:**

    Este projeto usa SSL para HTTPS. Você precisa de um arquivo `keystore.p12`. Para gerar um para desenvolvimento, execute o seguinte comando na raiz do projeto:

    ```bash
    keytool -genkeypair -alias meu-certificado -keyalg RSA -keysize 2048 -storetype PKCS12 -keystore keystore.p12 -validity 365 -storepass <sua-senha-keystore>
    ```

    Substitua `<sua-senha-keystore>` por uma senha de sua escolha. Você será solicitado a fornecer informações adicionais. Para desenvolvimento, você pode preencher com qualquer informação.

3.  **Crie um arquivo `.env`** na raiz do projeto, copiando o `.env.example` e preenchendo com suas configurações. Certifique-se de que `SSL_KEY_STORE_PASSWORD` seja a mesma senha que você usou para gerar o keystore.

    ```
    # Exemplo de conteúdo do .env (copie do .env.example e preencha)
    DB_PASSWORD=<sua-senha-do-banco-de-dados>
    DATASOURCE_URL=<url-do-banco-de-dados>
    DATASOURCE_USERNAME=<seu-usuario-do-banco-de-dados>
    JWT_SECRET_KEY=<sua-chave-secreta-jwt>
    JWT_EXPIRATION=<tempo-de-expiracao-jwt-em-ms>
    SERVER_PORT=<porta-do-servidor>
    SERVER_SSL_ENABLED=<true-ou-false>
    SERVER_SSL_KEY_STORE=<caminho-do-keystore>
    SSL_KEY_STORE_PASSWORD=<sua-senha-do-keystore>
    SERVER_SSL_KEY_STORE_TYPE=<tipo-do-keystore>
    SERVER_SSL_KEY_ALIAS=<alias-da-chave>
    RABBITMQ_HOST=<host-rabbitmq>
    RABBITMQ_PORT=<porta-rabbitmq>
    RABBITMQ_USERNAME=<usuario-rabbitmq>
    RABBITMQ_PASSWORD=<senha-rabbitmq>
    ```

4.  **Execute o Docker Compose:**

    ```bash
    docker-compose up -d
    ```

A aplicação estará disponível em `https://localhost:8443`.

## Descrição

Este é um projeto Spring Boot para gerenciar tarefas e bugs de código. Ele fornece uma API REST para criar, listar, pesquisar, e excluir tarefas, bem como gerenciar usuários e autenticação com JWT. O projeto também utiliza RabbitMQ para mensagens.

## Tecnologias Utilizadas

*   Java 21
*   Spring Boot 3.5.4
*   Spring Data JPA
*   Spring Security
*   Spring AMQP (RabbitMQ)
*   MySQL
*   Maven
*   Docker
*   JJWT

## Funcionalidades

*   **Gerenciamento de Usuários:**
    *   Cadastro de novos usuários.
    *   Autenticação de usuários com JWT.
*   **Gerenciamento de Tarefas:**
    *   Criação de novas tarefas.
    *   Listagem de todas as tarefas.
    *   Pesquisa de tarefas por nome.
    *   Exclusão de tarefas.
*   **Gerenciamento de Tarefas Corrigidas:**
    *   Marcar uma tarefa como corrigida.
    *   Listar todas as tarefas corrigidas.
    *   Excluir tarefas corrigidas.

## API Endpoints

### Autenticação

*   `POST /usuario/cadastro`: Cadastra um novo usuário.
*   `POST /usuario/login`: Autentica um usuário e retorna um token JWT.

### Tarefas

*   `GET /tarefas/list`: Lista todas as tarefas.
*   `GET /tarefas/pesquisarPorNome/{nome}`: Pesquisa uma tarefa pelo nome.
*   `POST /tarefas/adicionar`: Adiciona uma nova tarefa.
*   `DELETE /tarefas/deletById`: Exclui uma tarefa por ID.

### Tarefas Corrigidas

*   `GET /tarefas/mostrarCorrigidas`: Mostra as tarefas corrigidas.
*   `POST /tarefas/bugCorrigido`: Marca uma tarefa como corrigida.
*   `DELETE /tarefas/clear`: Exclui uma tarefa corrigida.

## Como Executar Localmente

### Pré-requisitos

*   Java 21
*   Maven
*   MySQL
*   RabbitMQ

### Passos

1.  **Clone o repositório:**

    ```bash
    git clone <url-do-repositorio>
    cd gerenciadorDeTarefas
    ```

2.  **Gere o Keystore:**

    Siga as mesmas instruções da seção "Como Executar com Docker" para gerar o arquivo `keystore.p12`.

3.  **Configure as variáveis de ambiente:**
    *   Copie o arquivo `.env.example` para `.env` na raiz do projeto.
    *   Preencha o arquivo `.env` com suas configurações de banco de dados, JWT, SSL e RabbitMQ.
    *   Certifique-se de que essas variáveis de ambiente sejam carregadas antes de executar a aplicação (por exemplo, usando `source .env` em ambientes Linux/macOS, ou configurando-as no seu IDE/sistema operacional).

4.  **Execute a aplicação:**

    ```bash
    mvn spring-boot:run
    ```

A aplicação estará disponível em `https://localhost:8443`.