package com.mysql.activemq.controller;

import com.mysql.activemq.entity.MessageEntity;
import com.mysql.activemq.service.MessageService;
import com.mysql.activemq.validator.MessageValidator;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

    private static final Logger logger = LogManager.getLogger(MessageController.class);

    private final MessageService service;
    private final MessageValidator validator;
    public MessageController(MessageService service, MessageValidator validator) {
        this.service = service;
        this.validator = validator;
    }

    @PostMapping("/produce")
    public ResponseEntity<String> produce(@RequestBody MessageEntity entity) {
    	validator.validate(entity);
        logger.info("Produce endpoint called");
        service.produce(entity);
        return ResponseEntity.ok("Message sent to queue and will be consumed automatically.");
    }
}
