package com.jcoder.bffagendadortarefas.business;


import com.jcoder.bffagendadortarefas.business.dto.in.TarefasDTORequest;
import com.jcoder.bffagendadortarefas.business.dto.out.TarefasDTOResponse;
import com.jcoder.bffagendadortarefas.business.enums.StatusNotificationEnum;
import com.jcoder.bffagendadortarefas.infrastructure.client.TarefasClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TarefasService {

    private final TarefasClient tarefasClient;

    public TarefasDTOResponse registerTask(String token, TarefasDTORequest dto) {
        return tarefasClient.registerTask(dto, token);
    }

    public List<TarefasDTOResponse> buscaTarefasAgendadasPorPeriodo(LocalDateTime dataInicial,
                                                                    LocalDateTime dataFinal,
                                                                    String token) {
        return tarefasClient.buscaListaDeTarefasPorPeriodo(dataInicial, dataFinal, token);
    }

    public List<TarefasDTOResponse> buscaTarefasPorEmail(String token) {
        return tarefasClient.buscaTarefasPorEmail(token);
    }

    public void deleteTaskById(String id, String token) {
        tarefasClient.deleteTaskById(id, token);
    }

    public TarefasDTOResponse changeStatus(StatusNotificationEnum status, String id, String token) {
        return tarefasClient.changeStatusNotification(status, id, token);
    }

    public TarefasDTOResponse updateTarefas(TarefasDTORequest dto, String id, String token) {
        return tarefasClient.updateTasks(dto, id, token);
    }

}




