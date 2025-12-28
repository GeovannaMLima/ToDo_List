package toDo.toDo.dto;

import jakarta.validation.constraints.NotBlank;

public record ListaRecordDto(@NotBlank String text) {
}
