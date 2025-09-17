package com.mysql.activemq;


import com.mysql.activemq.controller.MessageController;
import com.mysql.activemq.entity.MessageEntity;
import com.mysql.activemq.validator.MessageValidator;

import jakarta.validation.ValidationException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class MessageValidatorTest {

	@Autowired
	private MessageController controller;
    @Test
    void ValidMessageEntity() {
        MessageEntity entity = new MessageEntity("E01", "John Doe", "IT", "Hello");

        assertDoesNotThrow(() -> controller.produce(entity));
    }

    @Test
    void ShouldThrowValidationException() {
        ValidationException ex = assertThrows(ValidationException.class,
                () -> controller.produce(null));
        assertEquals("entity is required", ex.getMessage());
    }

    @Test
    void EmptyEmployeeId_ShouldThrow() {
        MessageEntity entity = new MessageEntity("", "John Doe", "IT", "Hello");

        ValidationException ex = assertThrows(ValidationException.class,
                () -> controller.produce(entity));
        assertEquals("Employee id is required", ex.getMessage());
    }

    @Test
    void testValidate_InvalidEmployeeName_ShouldThrowValidationException() {
        MessageEntity entity = new MessageEntity("E01", "JD", "IT", "Hello");

        ValidationException ex = assertThrows(ValidationException.class,
                () -> controller.produce(entity));
        assertEquals("Employee name must be valid", ex.getMessage());
    }

    @Test
    void EmptyDepartment_ShouldThrow() {
        MessageEntity entity = new MessageEntity("E01", "John Doe", "", "Hello");

        ValidationException ex = assertThrows(ValidationException.class,
                () -> controller.produce(entity));
        assertEquals("Department is required", ex.getMessage());
    }

    @Test
    void EmptyMessage_ShouldThrow() {
        MessageEntity entity = new MessageEntity("E01", "John Doe", "IT", "");

        ValidationException ex = assertThrows(ValidationException.class,
                () -> controller.produce(entity));
        assertEquals("Message is required", ex.getMessage());
    }
}
