package com.dev.crm.features.manager.GetMyClients.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class GetMyClientsDTO {
    private final String fio;
    private final String login;
    private final String email;
    private final String phone;
}
