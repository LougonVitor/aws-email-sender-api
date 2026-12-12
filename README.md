# Email sending API with AWS SES

<div style="display: flex;width: 100%;justify-content: space-between;">
    <img src="https://cdn.jsdelivr.net/gh/devicons/devicon@latest/icons/amazonwebservices/amazonwebservices-original-wordmark.svg" style="width:40px;" />
    <img src="https://cdn.jsdelivr.net/gh/devicons/devicon@latest/icons/java/java-original.svg" style="width:40px;" />
    <img src="https://cdn.jsdelivr.net/gh/devicons/devicon@latest/icons/spring/spring-original.svg" style="width:40px;" />
</div>

This project is a RESTful API developed with **Spring Boot** and **Java 17**, following the principles of **Clean Architecture**. The API receives requests in **JSON** format through the request body and uses **AWS Simple Email Service (SES)** to send emails to the recipient specified in the request.

## Technologies Used

- **Java 17** ☕
- **Spring Boot** 🌱
- **AWS SES** 📧
- **Clean Architecture** 🧼🏛️

## How It Works

1. The API receives an HTTP **POST** request containing the recipient's data and the message in the request body.
2. The application processes the request and uses **AWS SES** to send the email.
3. It returns a status indicating whether the sending was successful or failed.

## Architecture

```mermaid
sequenceDiagram
    participant C as Client
    participant Ctrl as EmailSenderController
    participant App as EmailSenderService
    participant GW as EmailSenderGateway (port)
    participant SES as SesEmailSender (adapter)
    participant AWS as AWS SES
    C->>Ctrl: POST /api/email
    Ctrl->>App: sendEmail(to, subject, body)
    App->>GW: sendEmail(...)
    GW->>SES: implementation
    SES->>AWS: SendEmailRequest
    AWS-->>SES: response
    Ctrl-->>C: success / error status
```

## Project Structure

```
src/main/java/com/lougon/emailservice/
├── controllers/            # EmailSenderController (REST endpoint)
├── application/            # EmailSenderService
├── core/
│   ├── usecase/            # EmailSenderUserCase contract
│   ├── models/             # EmailRequest
│   └── exceptions/         # EmailServiceException
├── adapters/               # EmailSenderGateway (port to the outside world)
└── infrastructure/ses/     # AWS SES configuration and implementation
```

## Request Example

```json
POST localhost:8080/api/email
{
  "to": "recipient@example.com",
  "subject": "Email Subject",
  "body": "Message content"
}
```

## Configuration

To use **AWS SES**, you need to configure AWS credentials in **application.properties** or as environment variables:

```properties
aws.ses.accessKey= ${ACCESS_KEY_AWS_SES}
aws.ses.secretKey= ${SECRET_KEY_AWS_SES}
aws.ses.region= ${REGION_AWS_SES}
```

## How to Run the Project

1. Clone this repository:
   ```sh
   git clone https://github.com/LougonVitor/aws-email-sender-api
   ```
2. Navigate to the project folder:
   ```sh
   cd aws-email-sender-api
   ```
3. Run the project with **Maven**:
   ```sh
   mvn spring-boot:run
   ```

## Contribution

Contributions are welcome! Feel free to open an **issue** or submit a **pull request**.

---

Made with ❤️ and Java 17! 🚀
