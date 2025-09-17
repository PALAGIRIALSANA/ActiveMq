package com.mysql.activemq.service;

import com.mysql.activemq.entity.MessageEntity;
import com.mysql.activemq.repository.MessageRepository;
import com.mysql.activemq.validator.MessageValidator;
import com.mysql.activemq.exception.*;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Service;

@Service
public class MessageService {

    private static final Logger logger = LogManager.getLogger(MessageService.class);

    private final JmsTemplate jmsTemplate;
    private final MessageRepository repository;
    private final MessageValidator validator;

    @Value("${activemq.queue-name}")
    private String queueName;

    public MessageService(JmsTemplate jmsTemplate, MessageRepository repository, MessageValidator validator) {
        this.jmsTemplate = jmsTemplate;
        this.repository = repository;
        this.validator = validator;
    }
    public void produce(MessageEntity entity) {
        try {
            validator.validate(entity);
            logger.info("Producing message to queue: {}", entity);

            jmsTemplate.convertAndSend(queueName, entity);

            logger.info("Message sent successfully: employeeId={}", entity.getEmployeeId());
        
        } catch (Exception e) {
            logger.error("Failed to send message: {}", e.getMessage(), e);
            throw new MessageProcessingException("Failed to send message");
        }
    }

    @JmsListener(destination = "${activemq.queue-name}", containerFactory = "jmsListenerContainerFactory")
    public void consume(MessageEntity entity) {
        try {
            logger.info("Message received from queue: {}", entity);
            repository.save(entity);
            logger.info("Message saved to DB: employeeId={}", entity.getEmployeeId());
        } catch (Exception e) {
            logger.error("Error while consuming message: {}", e.getMessage(), e);
            throw new DatabaseException("Failed to save message to DB");
        }
    }
}
