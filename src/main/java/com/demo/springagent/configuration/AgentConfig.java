package com.demo.springagent.configuration;

import com.demo.springagent.dto.OrderResponse;
import com.demo.springagent.tool.OrderTools;
import org.springframework.ai.agent.Agent;
import org.springframework.ai.agent.chatclient.ChatClientAgent;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AgentConfig {

    @Bean
    Agent<String, OrderResponse> orderAgent(
            ChatClient.Builder builder,
            OrderTools orderTools) {

        ChatClient chatClient = builder
                .defaultSystem("""
                You are an order support assistant.

                When the user provides an order ID,
                use getOrderStatus to retrieve its status.

                Never invent order information.

                If an order does not exist,
                return NOT_FOUND as the status.

                If the order ID is missing,
                ask the user to provide it.
                Return an empty orderId and UNKNOWN status.

                Provide a short, customer-friendly message.
                """)
                .defaultTools(orderTools)
                .build();

        return ChatClientAgent.of(chatClient, OrderResponse.class);
    }
}
