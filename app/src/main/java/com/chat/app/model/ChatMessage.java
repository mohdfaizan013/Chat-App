package com.chat.app.model;

import lombok.Data;
import lombok.NoArgsConstructor;


@NoArgsConstructor
@Data
public class ChatMessage {
        private String sender;
        private String content; 
        private long id;
}
