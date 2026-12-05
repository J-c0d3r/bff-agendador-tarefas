package com.jcoder.bffagendadortarefas.business;

import com.jcoder.bffagendadortarefas.business.dto.in.LoginDTORequest;
import com.jcoder.bffagendadortarefas.business.dto.out.TarefasDTOResponse;
import com.jcoder.bffagendadortarefas.business.enums.StatusNotificationEnum;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CronService {

    private final TarefasService tarefasService;
    private final EmailService emailService;
    private final UserService userService;

    @Value("${user.email}")
    private String email;

    @Value("${user.senha}")
    private String senha;

    public String login(LoginDTORequest dto) {
        return userService.loginUser(dto);
    }

    public LoginDTORequest convertToRequestDTO() {
        return LoginDTORequest.builder()
                .email(email)
                .senha(senha)
                .build();
    }

    @Scheduled(cron = "${cron.horario}")
    public void buscaTarefasProximaHora() {
        String token = login(convertToRequestDTO());
        log.info("LOG - iniciada a busca de tarefas");
        //String token = userService.loginUser(convertToRequestDTO());

        LocalDateTime horaFutura = LocalDateTime.now().plusHours(1);
        LocalDateTime horaFuturaMaisCinco = LocalDateTime.now().plusHours(1).plusMinutes(5);
        List<TarefasDTOResponse> listaTarefas = tarefasService.buscaTarefasAgendadasPorPeriodo(horaFutura, horaFuturaMaisCinco, token);

        listaTarefas.forEach(tarefa -> {
            emailService.sendEmail(tarefa);
            log.info("LOG - email enviado para o user " + tarefa.getEmailUser());
            tarefasService.changeStatus(StatusNotificationEnum.NOTIFICADO, tarefa.getId(), token);
        });
        log.info("LOG - finalizada a busca e notificação de tarefas");
    }

}
