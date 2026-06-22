package com.chatreactive.webfluxchat.config;

import com.chatreactive.webfluxchat.service.ChatService;
import com.chatreactive.webfluxchat.websocket.ChatWebSocketHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.HandlerMapping;
import org.springframework.web.reactive.handler.SimpleUrlHandlerMapping;

import java.util.Map;

@Configuration
public class WebSocketConfig {

    @Bean
    public HandlerMapping handlerMapping(
            ChatService service){

        Map<String,Object> map = Map.of(
                "/chat",
                new ChatWebSocketHandler(service)
        );

        SimpleUrlHandlerMapping mapping =
                new SimpleUrlHandlerMapping();

        mapping.setUrlMap(map);

        mapping.setOrder(-1);

        return mapping;
    }
}