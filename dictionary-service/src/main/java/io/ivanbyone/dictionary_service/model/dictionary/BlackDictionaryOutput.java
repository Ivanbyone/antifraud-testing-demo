package io.ivanbyone.dictionary_service.model.dictionary;

import java.time.Instant;

import io.ivanbyone.dictionary_service.entity.enums.Blockchain;
import io.ivanbyone.dictionary_service.entity.enums.DictionaryType;

public record BlackDictionaryOutput(
    Long id,
    Blockchain blockchain,
    // Дефект (для нахождения на этапе функционального тестирования)
    // Должно возвращаться "dictionaryType"
    DictionaryType type,
    String value,
    String reason,
    Instant createdAt,
    Instant updatedAt,
    String createdBy,
    String updatedBy
) {
    
}
