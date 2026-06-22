package com.chatreactive.webfluxchat.websocket;

import com.chatreactive.webfluxchat.model.ChatMessage;
import com.chatreactive.webfluxchat.service.ChatService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.web.reactive.socket.WebSocketHandler;
import org.springframework.web.reactive.socket.WebSocketSession;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

public class ChatWebSocketHandler implements WebSocketHandler {

    private final ChatService service;

    private final ObjectMapper mapper =
            new ObjectMapper();

    public ChatWebSocketHandler(ChatService service){

        this.service = service;

    }

    @Override
    public Mono<Void> handle(
            WebSocketSession session) {

        var incoming = session.receive()

                .map(msg -> msg.getPayloadAsText())

                .map(text -> new ChatMessage(
                        "user",
                        text,
                        LocalDateTime.now()
                ))

                // LAMBDA
                .map(message -> new ChatMessage(
                        message.user(),
                        message.message().toUpperCase(),
                        message.timestamp()
                ))

                .doOnNext(service::send)

                .then();

        var outgoing = session.send(

                service.getMessages()

                        .map(msg -> {

                            try {

                                return session.textMessage(
                                        mapper.writeValueAsString(msg)
                                );

                            } catch (Exception e) {

                                throw new RuntimeException(e);

                            }

                        })

        );

        return Mono.zip(incoming, outgoing)
                .then();
    }
}