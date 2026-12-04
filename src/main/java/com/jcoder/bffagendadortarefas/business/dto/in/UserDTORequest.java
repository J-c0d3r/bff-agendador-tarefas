package com.jcoder.bffagendadortarefas.business.dto.in;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserDTORequest {

    private String nome;
    private String email;
    private String senha;
    private List<AddressDTORequest> enderecos;
    @JsonProperty("telefones")
    private List<TelephoneDTORequest> telephoneDTOList;

}
