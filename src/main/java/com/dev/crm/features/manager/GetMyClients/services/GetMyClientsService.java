package com.dev.crm.features.manager.GetMyClients.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.dev.crm.entities.Task;
import com.dev.crm.features.manager.GetMyClients.contracts.GetMyClientsContract;
import com.dev.crm.features.manager.GetMyClients.dto.GetMyClientsDTO;
import com.dev.crm.repositories.TaskRepository;

@Service
public class GetMyClientsService implements GetMyClientsContract {
    private final TaskRepository taskRepository;

    public GetMyClientsService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public List<GetMyClientsDTO> getManagerClients(Long managerId) {
        List<Task> managerTasks = taskRepository.findManagerTasks(managerId);
        List<GetMyClientsDTO> clientsDTO;

        return new ArrayList<>();
    }
}
