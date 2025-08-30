# Sistema de Notificações

Este projeto demonstra a aplicação de padrões de projeto (Singleton, Strategy e Facade) em uma API REST construída com Spring Boot.

## Padrões Implementados

1. **Singleton**: As configurações de cada tipo de notificação são gerenciadas como beans singleton pelo Spring.
2. **Strategy**: Cada tipo de notificação (email, SMS, push) é implementado como uma estratégia diferente.
3. **Facade**: A classe `NotificationFacade` fornece uma interface simplificada para o envio de notificações.

## Como Executar

1. Clone o repositório
2. Execute `mvn spring-boot:run`
3. A API estará disponível em `http://localhost:8080`

## Endpoints

- POST `/api/notifications`
  - Body:
    ```json
    {
      "to": "destinatario@exemplo.com",
      "content": "Mensagem de teste",
      "type": "email"
    }
    ```

## Tipos de Notificação Suportados

- `email`: Notificação por email
- `sms`: Notificação por SMS
- `push`: Notificação push
