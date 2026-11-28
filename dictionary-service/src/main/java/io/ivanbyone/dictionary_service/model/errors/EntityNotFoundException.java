package io.ivanbyone.dictionary_service.model.errors;

public class EntityNotFoundException extends RuntimeException {
    
    public EntityNotFoundException(String msg) {
        super(msg);
    }

    public EntityNotFoundException(Long id) {
        super(String.format("Запись не найдена по ID: %d", id));
    }
}
