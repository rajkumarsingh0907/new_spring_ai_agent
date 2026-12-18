package com.demo.springagent.tool;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class OrderTools {

    private final Map<String, String> orders = Map.of(
            "ORD-101", "SHIPPED",
            "ORD-102", "DELIVERED",
            "ORD-103", "PROCESSING"
    );

    @Tool(description = """
            Retrieves the current status of an order
            using its order ID.
            """)
    public String getOrderStatus(
            @ToolParam(description="Order Id such as ORD-101")
            String orderId) {

        System.out.println(
                "Executing getOrderStatus for: " + orderId
        );

        return orders.getOrDefault(orderId, "NOT_FOUND");
    }

}
