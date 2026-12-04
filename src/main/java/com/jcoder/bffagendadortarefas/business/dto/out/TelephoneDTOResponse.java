package com.jcoder.bffagendadortarefas.business.dto.out;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TelephoneDTOResponse {

    private Long id;
    private String numero;
    private String ddd;

}
