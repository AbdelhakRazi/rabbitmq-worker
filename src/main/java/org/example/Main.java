package org.example;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rabbitmq.client.AMQP;
import com.rabbitmq.client.BuiltinExchangeType;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import java.util.concurrent.TimeoutException;

import static org.example.Constants.EXCHANGE_NAME;
import static org.example.Constants.RABBITMQ_HOST;
import static org.example.Constants.RABBITMQ_PASSWORD;
import static org.example.Constants.RABBITMQ_PORT;
import static org.example.Constants.RABBITMQ_USERNAME;
import static org.example.Constants.ROUTING_KEY;

public class Main {

    public static void main(String[] args) {
        // Create connection
        System.out.println("Producer UP. Press Enter to send a message, type 'exit' to quit.");
        ConnectionFactory connectionFactory = new ConnectionFactory();
        connectionFactory.setUsername(RABBITMQ_USERNAME);
        connectionFactory.setPassword(RABBITMQ_PASSWORD);
        connectionFactory.setHost(RABBITMQ_HOST);
        connectionFactory.setPort(RABBITMQ_PORT);
        try (Connection connection = connectionFactory.newConnection();
             Channel channel = connection.createChannel();
             Scanner scanner = new Scanner(System.in)) {
            // declare a topic exchange
            channel.exchangeDeclare(EXCHANGE_NAME, BuiltinExchangeType.TOPIC);
            // set headers
            AMQP.BasicProperties props = new AMQP.BasicProperties.Builder()
                    .contentType("application/json")
                    .build();
            WorkerMessage workerMessage = WorkerMessage.builder()
                    .id(1)
                    .content("Beautiful message")
                    .build();
            // map the message into a json object
            ObjectMapper objectMapper = new ObjectMapper();
            String json = objectMapper.writeValueAsString(workerMessage);

            boolean keepRunning = true;
            while (keepRunning && scanner.hasNextLine()) {
                String line = scanner.nextLine();
                if ("exit".equalsIgnoreCase(line)) {
                    keepRunning = false;
                } else {
                    channel.basicPublish(EXCHANGE_NAME, ROUTING_KEY, props, json.getBytes(StandardCharsets.UTF_8));
                    System.out.println("Message sent");
                }
            }
        } catch (IOException | TimeoutException e) {
            System.err.println("Error in producer: " + e.getMessage());
        }

    }
}
