package com.jcoder.bffagendadortarefas.infrastructure.client;

import com.jcoder.bffagendadortarefas.business.dto.in.TarefasDTORequest;
import com.jcoder.bffagendadortarefas.business.dto.out.TarefasDTOResponse;
import com.jcoder.bffagendadortarefas.business.enums.StatusNotificationEnum;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@FeignClient(name = "agendador-tarefas", url = "${agendador-tarefas.url}")
public interface TarefasClient {

    @PostMapping
    TarefasDTOResponse registerTask(@RequestBody TarefasDTORequest dto,
                                    @RequestHeader("Authorization") String token);

    @GetMapping("/eventos")
    List<TarefasDTOResponse> buscaListaDeTarefasPorPeriodo(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataInicial,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataFinal,
            @RequestHeader("Authorization") String token);

    @GetMapping
    List<TarefasDTOResponse> buscaTarefasPorEmail(@RequestHeader("Authorization") String token);

    @DeleteMapping
    void deleteTaskById(@RequestParam("id") String id,
                        @RequestHeader("Authorization") String token);

    @PatchMapping
    TarefasDTOResponse changeStatusNotification(@RequestParam("status") StatusNotificationEnum status,
                                                @RequestParam("id") String id,
                                                @RequestHeader("Authorization") String token);

    @PutMapping
    TarefasDTOResponse updateTasks(@RequestBody TarefasDTORequest dto,
                                   @RequestParam("id") String id,
                                   @RequestHeader("Authorization") String token);

}
