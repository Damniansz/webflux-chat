package com.chatreactive.webfluxchat.service;

import com.chatreactive.webfluxchat.model.ChatMessage;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Sinks;

@Service
public class ChatService {

    private final Sinks.Many<ChatMessage> sink =
            Sinks.many().multicast().onBackpressureBuffer();

    public void send(ChatMessage message){

        System.out.println(
                "Mensaje recibido: " + message.message()
        );

        sink.tryEmitNext(message);
    }

    public Flux<ChatMessage> getMessages(){

        return sink.asFlux();

    }
}