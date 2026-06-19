package com.dev.crm.features.manager.DeleteTask.controllers;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.dev.crm.dto.response.ApiResponse;
import com.dev.crm.entities.User;
import com.dev.crm.features.manager.DeleteTask.DeleteTaskUseCase;
import com.dev.crm.features.manager.DeleteTask.dto.DeleteTaskResponse;

@RestController
@RequestMapping("/api/tasks")
public class DeleteTaskController {
    private final DeleteTaskUseCase useCase;
    
    public DeleteTaskController(DeleteTaskUseCase useCase) {
        this.useCase = useCase;
    }

    @DeleteMapping("/{id}")
    public ApiResponse<DeleteTaskResponse> delete(
        @PathVariable("id") Long taskId,
        @RequestParam(required = true) int version
    ) {
        Long currentAuthUserId = ((User)SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getId();
        DeleteTaskResponse useCaseResult = useCase.handle(taskId, version, currentAuthUserId);

        return ApiResponse.ok(useCaseResult);
    }
}
