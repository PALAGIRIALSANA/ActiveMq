package com.mysql.activemq.validator;

import jakarta.annotation.PostConstruct;
import jakarta.validation.ValidationException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import com.mysql.activemq.entity.MessageEntity;
import java.util.regex.Pattern;

@Component
public class MessageValidator {

    @Value("${validation.employee.id.required}")
    private String idRequiredMessage;

    @Value("${validation.employee.name.required}")
    private String nameRequiredMessage;

    @Value("${validation.employee.name.min}")
    private int nameMin;

    @Value("${validation.employee.name.max}")
    private int nameMax;

    @Value("${validation.employee.name.regex}")
    private String nameRegex;
    
    @Value("${validation.employee.department.regex}")
    private String deptRegex;

    @Value("${validation.employee.name.message}")
    private String nameValidationMessage;

    @Value("${validation.employee.department.required}")
    private String deptRequiredMessage;

    @Value("${validation.employee.department.min}")
    private int deptMin;

    @Value("${validation.employee.department.max}")
    private int deptMax;

    @Value("${validation.employee.department.message}")
    private String deptValidationMessage;

    @Value("${validation.employee.message.required}")
    private String messageRequired;

    private Pattern namePattern;
    private Pattern deptPattern;
    @PostConstruct
    public void init() {
        namePattern = Pattern.compile(nameRegex);
        deptPattern = Pattern.compile(deptRegex);
        
    }

    public void validate(MessageEntity entity) {
        if (entity == null) 
        	throw new ValidationException("entity is required");

        if (entity.getEmployeeId() == null || entity.getEmployeeId().trim().isEmpty()) {
            throw new ValidationException(idRequiredMessage);
        }
        String name = entity.getEmployeeName();
        if (name == null || name.trim().isEmpty()) {
            throw new ValidationException(nameRequiredMessage);
        }
        int nlen = name.trim().length();
        if (nlen < nameMin || nlen > nameMax || !namePattern.matcher(name).matches()) {
            throw new ValidationException(nameValidationMessage);
        }
        String dept = entity.getDepartment();
        if (dept == null || dept.trim().isEmpty() || !deptPattern.matcher(dept).matches()) {
            throw new ValidationException(deptRequiredMessage);
        }
        int dlen = dept.trim().length();
        if (dlen < deptMin || dlen > deptMax) {
            throw new ValidationException(deptValidationMessage);
        }
        if (entity.getMessage() == null || entity.getMessage().trim().isEmpty()) {
            throw new ValidationException(messageRequired);
        }
    }
}
