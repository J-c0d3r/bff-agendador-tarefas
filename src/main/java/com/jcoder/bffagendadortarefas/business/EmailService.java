package com.jcoder.bffagendadortarefas.business;

import com.jcoder.bffagendadortarefas.business.dto.out.TarefasDTOResponse;
import com.jcoder.bffagendadortarefas.infrastructure.client.EmailClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final EmailClient emailClient;

    public void sendEmail(TarefasDTOResponse dto) {
        emailClient.sendEmail(dto);
    }

}
