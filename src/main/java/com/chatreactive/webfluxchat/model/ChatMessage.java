package com.chatreactive.webfluxchat.model;

import java.time.LocalDateTime;

public record ChatMessage(
        String user,
        String message,
        LocalDateTime timestamp
) {}