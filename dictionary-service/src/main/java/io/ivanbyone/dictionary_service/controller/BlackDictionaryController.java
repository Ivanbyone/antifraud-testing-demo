package io.ivanbyone.dictionary_service.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.ivanbyone.dictionary_service.model.CreationOutput;
import io.ivanbyone.dictionary_service.model.SuccessResponse;
import io.ivanbyone.dictionary_service.model.dictionary.BlackDictionaryOutput;
import io.ivanbyone.dictionary_service.model.dictionary.BlackDictionaryRequest;
import io.ivanbyone.dictionary_service.service.DictionaryService;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequiredArgsConstructor 
@RequestMapping("/v1/dictionary/black")
public class BlackDictionaryController {
    private final DictionaryService dictionaryService;
    
    // Дефекты на данной ручке: 
    // 1 - при создании записи не заполняются поля аудита (created_by, updated_by)
    // 2 - уникальность проверяется только по значению (должна быть связка Blockchain + значение)
    @PostMapping
    public SuccessResponse<CreationOutput> create(@RequestBody BlackDictionaryRequest input) {
        CreationOutput output = dictionaryService.create(input.blackDictionaryInputs());
        return SuccessResponse.<CreationOutput>of(output);
    }

    @GetMapping("/{id}")
    public SuccessResponse<BlackDictionaryOutput> readById(@PathVariable Long id) {
        BlackDictionaryOutput output = dictionaryService.readById(id);
        return SuccessResponse.<BlackDictionaryOutput>of(output);
    }
}
