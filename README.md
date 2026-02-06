# RabbitMQ Worker Producer

This is a simple RabbitMQ producer application developed as part of learning messaging patterns, specifically work queues and pub/sub patterns in an event-driven architecture.

## Features
- Connects to RabbitMQ using standard environment variables for configuration.
- Uses a `topic` exchange to publish messages.
- Sends JSON-formatted messages when the user presses Enter.
- Graceful shutdown by typing `exit`.

## Patterns Demonstrated
- **Producer / Worker Pattern**: Sends tasks to an exchange.
- **Topic Exchange**: Routes messages based on routing keys.

## Configuration
The application uses the following environment variables (with defaults):
- `EXCHANGE_NAME` (default: `worker-exchange`)
- `ROUTING_KEY` (default: `rabbit.orange.big`)
- `RABBITMQ_USERNAME` (default: `guest`)
- `RABBITMQ_PASSWORD` (default: `guest`)
- `RABBITMQ_HOST` (default: `localhost`)
- `RABBITMQ_PORT` (default: `5672`)
