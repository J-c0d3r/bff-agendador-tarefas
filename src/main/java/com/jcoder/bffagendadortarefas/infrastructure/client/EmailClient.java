package com.jcoder.bffagendadortarefas.infrastructure.client;

import com.jcoder.bffagendadortarefas.business.dto.out.TarefasDTOResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "notificacao", url = "${notificacao.url}")
public interface EmailClient {

    @PostMapping
    void sendEmail(@RequestBody TarefasDTOResponse dto);

}
