package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Message;
import com.example.demo.repository.MessageRepository;

import java.util.ArrayList;
import java.util.List;

@Service
public class MessageService {

    @Autowired
    private MessageRepository messageRepository;


    public Message sendMessage(Message message) {

        return messageRepository.save(message);

    }


    public List<Message> getConversation(
            Long user1,
            Long user2
    ) {

        List<Message> a =
                messageRepository
                        .findBySenderIdAndReceiverId(
                                user1,
                                user2
                        );

        List<Message> b =
                messageRepository
                        .findBySenderIdAndReceiverId(
                                user2,
                                user1
                        );

        List<Message> all =
                new ArrayList<>();

        all.addAll(a);
        all.addAll(b);

        all.sort(
                (m1, m2) ->
                        m1.getTimestamp()
                                .compareTo(
                                        m2.getTimestamp()
                                )
        );

        return all;
    }


    public List<Message> getUserMessages(
            Long userId
    ) {

        return messageRepository
                .findBySenderIdOrReceiverId(
                        userId,
                        userId
                );

    }

}