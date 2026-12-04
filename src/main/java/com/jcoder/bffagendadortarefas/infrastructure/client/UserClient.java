package com.jcoder.bffagendadortarefas.infrastructure.client;

import com.jcoder.bffagendadortarefas.business.dto.in.AddressDTORequest;
import com.jcoder.bffagendadortarefas.business.dto.in.LoginDTORequest;
import com.jcoder.bffagendadortarefas.business.dto.in.TelephoneDTORequest;
import com.jcoder.bffagendadortarefas.business.dto.in.UserDTORequest;
import com.jcoder.bffagendadortarefas.business.dto.out.AddressDTOResponse;
import com.jcoder.bffagendadortarefas.business.dto.out.TelephoneDTOResponse;
import com.jcoder.bffagendadortarefas.business.dto.out.UserDTOResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "user", url = "${user.url}")
public interface UserClient {

    @GetMapping
    UserDTOResponse buscaUsuarioPorEmail(@RequestParam("email") String email,
                                         @RequestHeader("Authorization") String token);

    @PostMapping
    UserDTOResponse salveUser(@RequestBody UserDTORequest userDTO);

    @PostMapping("/login")
    String login(@RequestBody LoginDTORequest userDTO);

    @DeleteMapping("/{email}")
    void deletarUserPorEmail(@PathVariable String email,
                             @RequestHeader("Authorization") String token);

    @PutMapping
    UserDTOResponse updateUserData(@RequestBody UserDTORequest userDTO,
                                   @RequestHeader("Authorization") String token);

    @PutMapping("/endereco")
    AddressDTOResponse updateAddress(@RequestBody AddressDTORequest dto,
                                     @RequestParam("id") Long id,
                                     @RequestHeader("Authorization") String token);

    @PutMapping("/telefone")
    TelephoneDTOResponse updateTelephone(@RequestBody TelephoneDTORequest dto,
                                         @RequestParam("id") Long id,
                                         @RequestHeader("Authorization") String token);

    @PostMapping("/endereco")
    AddressDTOResponse registerAddress(@RequestBody AddressDTORequest dto,
                                       @RequestHeader("Authorization") String token);

    @PostMapping("/telefone")
    TelephoneDTOResponse registerTelephone(@RequestBody TelephoneDTORequest dto,
                                           @RequestHeader("Authorization") String token);

}
