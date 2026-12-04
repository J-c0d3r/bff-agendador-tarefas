package com.jcoder.bffagendadortarefas.business.dto.out;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserDTOResponse {

    private String nome;
    private String email;
    private String senha;
    private List<AddressDTOResponse> enderecos;
    @JsonProperty("telefones")
    private List<TelephoneDTOResponse> telephoneDTOList;

}
