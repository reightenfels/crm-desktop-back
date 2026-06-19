package com.dev.crm.features.manager.DeleteTask.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class DeleteTaskResultDTO {
    private final Long taskId;
    private final Long taskDialogId;
}
