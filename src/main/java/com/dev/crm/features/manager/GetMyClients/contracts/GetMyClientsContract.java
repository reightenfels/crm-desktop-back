package com.dev.crm.features.manager.GetMyClients.contracts;

import java.util.List;

import com.dev.crm.features.manager.GetMyClients.dto.GetMyClientsDTO;

public interface GetMyClientsContract {
    /**
     * Возвращает всех клиентов, с которыми работает менеджер
     * @param managerId - ID менеджера
     */
    public List<GetMyClientsDTO> getManagerClients(Long managerId); 
}
