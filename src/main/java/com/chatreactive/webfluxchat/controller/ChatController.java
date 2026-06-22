package com.chatreactive.webfluxchat.controller;

import org.springframework.web.bind.annotation.GetMapping;

public class ChatController {
    @GetMapping("/health")
    public String health(){

        return "Chat Running";

    }
}
