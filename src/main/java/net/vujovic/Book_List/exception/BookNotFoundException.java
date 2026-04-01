package net.vujovic.Book_List.exception;

import java.io.Serial;

public class BookNotFoundException extends RuntimeException{


    @Serial
    private static final long serialVersionUID = 2937160410035320789L;
    private String resourceName;
    private String fieldName;
    private Object fieldValue;

    public BookNotFoundException(String resourceName,
                                 String fieldName,
                                 Object fieldValue) {
        super(String.format("%s not found with %s: '%s'!", resourceName,fieldName, fieldValue));
        this.resourceName = resourceName;
        this.fieldName = fieldName;
        this.fieldValue = fieldValue;
    }

    public String getResourceName() {
        return resourceName;
    }

    public String getFieldName() {
        return fieldName;
    }

    public Object getFieldValue() {
        return fieldValue;
    }
}
