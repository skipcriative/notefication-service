# Notification Service

Serviço de notificações desenvolvido em Java com Spring Boot. Atualmente, o projeto possui integração com o Amazon Simple Email Service (Amazon SES) para realizar o envio de e-mails.

O objetivo é evoluir a aplicação para oferecer também o envio de SMS.

## Tecnologias utilizadas

- **Java 17:** linguagem de programação.
- **Spring Boot 3.4.3:** framework para desenvolvimento da aplicação.
- **Maven:** gerenciamento de dependências e compilação.
- **Spring Web:** criação de endpoints HTTP.
- **Amazon SES:** serviço da AWS utilizado para envio de e-mails.
- **Lombok:** redução de código repetitivo.
- **JUnit:** testes automatizados.
- **Docker:** empacotamento da aplicação em contêiner.

## Estrutura do projeto

```text
notification-service/
├── .mvn/
│   └── wrapper/
├── logs/
├── src/
│   ├── main/
│   │   ├── java/com/skip/email_service/
│   │   │   ├── controllers/
│   │   │   ├── dto/
│   │   │   ├── infra/
│   │   │   ├── services/
│   │   │   └── EmailServiceApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── Dockerfile
├── mvnw
├── mvnw.cmd
└── pom.xml
```

### Responsabilidade das pastas

| Pasta | Responsabilidade |
|---|---|
| `controllers` | Recebe as requisições HTTP. |
| `dto` | Organiza os dados recebidos pela aplicação. |
| `infra` | Contém a configuração e integração com a AWS. |
| `services` | Contém a lógica de envio e tratamento de exceções. |
| `resources` | Armazena configurações da aplicação. |
| `test` | Contém os testes automatizados. |
| `logs` | Armazena registros da aplicação. |

## Pré-requisitos

Antes de executar o projeto, é necessário ter:

- Java 17 instalado.
- Git instalado.
- Acesso à internet para baixar as dependências Maven.
- Uma conta AWS configurada para utilização do Amazon SES.

## Como clonar o repositório

```bash
git clone https://github.com/skipcriative/notefication-service.git
```

Entre na pasta do projeto:

```bash
cd notefication-service
```

## Configuração da AWS

A aplicação utiliza as seguintes propriedades para configurar o cliente Amazon SES:

- `awsRegion`: região da AWS.
- `awsAccessKeyId`: chave de acesso.
- `awsSecretKey`: chave secreta.

Essas informações são utilizadas pela classe `AwsSesConfig`.

Antes de iniciar a aplicação, disponibilize essas três propriedades por meio de uma configuração local ou externa.

**Importante:** não compartilhe nem envie chaves de acesso ou credenciais da AWS para o GitHub. Utilize configurações privadas e mantenha os segredos fora do controle de versão.

A conta AWS também precisa ter as permissões necessárias para envio de e-mails pelo SES. Em contas no ambiente de testes do SES, podem existir restrições de destinatários.

## Como executar a aplicação

No Windows, abra o terminal na pasta raiz do projeto.

### 1. Compilar e executar os testes

```cmd
mvnw.cmd clean test
```

Esse comando limpa os arquivos de compilação anteriores, compila o projeto e executa os testes automatizados.

### 2. Iniciar a aplicação

```cmd
mvnw.cmd spring-boot:run
```

A aplicação Spring Boot utiliza, por padrão, a porta 8080, salvo configuração diferente.

A execução depende de as propriedades necessárias da AWS estarem configuradas corretamente.

## Endpoint de envio de e-mail

A aplicação disponibiliza o seguinte endpoint:

**Método:** POST

**Rota:** `/api/email`

**Endereço local:** `http://localhost:8080/api/email`

### Exemplo de requisição

```json
{
  "from": "remetente@exemplo.com",
  "to": [
    "destinatario1@exemplo.com",
    "destinatario2@exemplo.com"
  ],
  "subject": "Bem-vindo!",
  "body": "<h1>Olá! Seja bem-vindo.</h1>"
}
```

### Exemplo utilizando cURL

```bash
curl -X POST http://localhost:8080/api/email \
-H "Content-Type: application/json" \
-d '{
  "from": "remetente@exemplo.com",
  "to": ["destinatario1@exemplo.com"],
  "subject": "Teste",
  "body": "<h1>Teste de envio</h1>"
}'
```

O campo `to` recebe uma lista de endereços. Atualmente, a aplicação percorre essa lista e solicita o envio individual de cada e-mail.

### Respostas

Em caso de sucesso:

```text
Email sent successfully
```

Em caso de erro tratado durante o envio:

```text
Error while sending email: ...
```

## Testes

Para executar os testes automatizados:

```cmd
mvnw.cmd test
```

O projeto possui um teste de inicialização do contexto Spring Boot, chamado `contextLoads()`.

Esse teste verifica se o contexto da aplicação consegue iniciar. Ele não comprova, por si só, o envio real de e-mails.

## Docker

O projeto possui um `Dockerfile` baseado em Java 17.

Para construir a imagem, primeiro gere o arquivo JAR:

```cmd
mvnw.cmd clean package
```

Depois, na raiz do projeto, execute:

```bash
docker build -t notification-service .
```

Para iniciar o contêiner:

```bash
docker run -p 8080:8080 notification-service
```

A execução também depende de disponibilizar as configurações necessárias da AWS no ambiente do contêiner.

## Funcionamento da aplicação

O fluxo principal de envio de e-mail é:

1. O cliente envia uma requisição HTTP para `/api/email`.
2. `EmailSenderController` recebe a solicitação.
3. `EmailDTO` organiza os dados do e-mail.
4. `EmailSenderService` percorre a lista de destinatários.
5. `SesEmailSender` prepara a mensagem e chama o Amazon SES.
6. O Amazon SES processa a solicitação de envio.
7. A API retorna uma resposta de sucesso ou erro.

A configuração do cliente Amazon SES é realizada pela classe `AwsSesConfig`.

## Evoluções previstas

- Implementar o envio de SMS.
- Integrar a aplicação a um provedor de SMS.
- Criar testes para as funcionalidades de notificação.
- Melhorar o tratamento de erros e a documentação.

## Licença

Consulte as informações de licença e utilização do repositório original.
