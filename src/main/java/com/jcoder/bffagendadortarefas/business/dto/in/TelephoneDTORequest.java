package com.jcoder.bffagendadortarefas.business.dto.in;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TelephoneDTORequest {

    private String numero;
    private String ddd;

}
