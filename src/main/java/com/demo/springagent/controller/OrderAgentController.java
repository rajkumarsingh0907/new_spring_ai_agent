package com.demo.springagent.controller;

import com.demo.springagent.dto.OrderRequest;
import com.demo.springagent.dto.OrderResponse;
import org.springframework.ai.agent.Agent;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/agent")
public class OrderAgentController {

    private final Agent<String, OrderResponse> orderAgent;

    public OrderAgentController(
            Agent<String, OrderResponse> orderAgent) {
        this.orderAgent = orderAgent;
    }

    @PostMapping("/order")
    public OrderResponse getOrderStatus(@RequestBody OrderRequest request) {
        return orderAgent.result(request.message()).output();
    }

}
