package com.mysql.activemq.controller;

import com.mysql.activemq.entity.MessageEntity;
import com.mysql.activemq.service.AQMessageService;
import com.mysql.activemq.validator.MessageValidator;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/aq/messages")
public class AQMessageController {

    private static final Logger logger = LogManager.getLogger(AQMessageController.class);

    private final AQMessageService service;
    private final MessageValidator validator;

    public AQMessageController(AQMessageService service, MessageValidator validator) {
        this.service = service;
        this.validator = validator;
    }

    @PostMapping("/produce")
    public ResponseEntity<String> produce(@RequestBody MessageEntity entity) {
        validator.validate(entity);
        logger.info("AQ Produce endpoint called");
        service.produce(entity);
        return ResponseEntity.ok("Message sent to Oracle AQ and will be consumed automatically.");
    }
}