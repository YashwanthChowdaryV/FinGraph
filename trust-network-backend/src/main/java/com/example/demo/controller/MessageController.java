package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Message;
import com.example.demo.service.MessageService;

import java.util.List;

@RestController
@RequestMapping("/messages")
@CrossOrigin(origins = "*")
public class MessageController {

    @Autowired
    private MessageService messageService;


    // ✅ SEND MESSAGE
    @PostMapping("/send")
    public Message send(
            @RequestBody Message message
    ) {
        return messageService.sendMessage(message);
    }


    // ✅ GET CHAT (THIS MUST MATCH FRONTEND)
    @GetMapping("/chat")
    public List<Message> chat(

            @RequestParam Long user1,
            @RequestParam Long user2

    ) {

        return messageService.getConversation(
                user1,
                user2
        );

    }


    // ✅ GET USER MESSAGES
    @GetMapping("/user/{id}")
    public List<Message> userMessages(
            @PathVariable Long id
    ) {

        return messageService.getUserMessages(id);

    }

}