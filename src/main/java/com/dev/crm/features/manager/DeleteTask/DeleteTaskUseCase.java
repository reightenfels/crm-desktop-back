package com.dev.crm.features.manager.DeleteTask;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dev.crm.features.manager.DeleteTask.contracts.DeleteTaskContract;
import com.dev.crm.features.manager.DeleteTask.dto.DeleteTaskResponse;
import com.dev.crm.features.manager.DeleteTask.dto.DeleteTaskResultDTO;
import com.dev.crm.features.manager.DeleteTask.services.DeleteTaskNotificationService;
import com.dev.crm.resterrorconfig.exceptions.DeleteEditingEntityException;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class DeleteTaskUseCase {
    private final DeleteTaskContract deleteTaskService;
    private final DeleteTaskNotificationService notificationService;

    public DeleteTaskUseCase(
        DeleteTaskContract deleteTaskService,
        DeleteTaskNotificationService notificationService
    ) {
        this.deleteTaskService = deleteTaskService;
        this.notificationService = notificationService;
    }

    @Transactional
    public DeleteTaskResponse handle(
        Long taskId,
        int version, 
        Long currentUserId
    ) {
        if (deleteTaskService.existsTaskEditors(taskId, currentUserId)) {
            throw new DeleteEditingEntityException("В данный момент задача редактируется другим пользователем");
        }

        DeleteTaskResultDTO deletedTask = deleteTaskService.deleteTask(taskId, version);

        notificationService.send(taskId, deletedTask.getTaskDialogId());

        return new DeleteTaskResponse(
            taskId
        );
    }
}
