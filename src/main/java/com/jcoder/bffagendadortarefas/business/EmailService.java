package com.jcoder.bffagendadortarefas.business;

import com.jcoder.bffagendadortarefas.business.dto.out.TarefasDTOResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final EmailService emailService;

    public void sendEmail(TarefasDTOResponse dto) {
        emailService.sendEmail(dto);
    }

}
