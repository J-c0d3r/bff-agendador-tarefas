package com.jcoder.bffagendadortarefas.controller;


import com.jcoder.bffagendadortarefas.business.UserService;
import com.jcoder.bffagendadortarefas.business.dto.in.AddressDTORequest;
import com.jcoder.bffagendadortarefas.business.dto.in.LoginDTORequest;
import com.jcoder.bffagendadortarefas.business.dto.in.TelephoneDTORequest;
import com.jcoder.bffagendadortarefas.business.dto.in.UserDTORequest;
import com.jcoder.bffagendadortarefas.business.dto.out.AddressDTOResponse;
import com.jcoder.bffagendadortarefas.business.dto.out.TelephoneDTOResponse;
import com.jcoder.bffagendadortarefas.business.dto.out.UserDTOResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
@Tag(name = "Usuário", description = "Cadastro e Login de Usuários")
public class UserController {

    private final UserService userService;


    @PostMapping
    @Operation(summary = "Salvar Usuários", description = "Cria um novo usuário")
    @ApiResponse(responseCode = "200", description = "Usuário salvo com sucesso")
    @ApiResponse(responseCode = "400", description = "Usuário já cadastrado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public ResponseEntity<UserDTOResponse> salveUser(@RequestBody UserDTORequest userDTO) {
        return ResponseEntity.ok(userService.saveUser(userDTO));
    }

    @PostMapping("/login")
    @Operation(summary = "Login de Usuários", description = "Login de usuário")
    @ApiResponse(responseCode = "200", description = "Usuário logado com sucesso")
    @ApiResponse(responseCode = "400", description = "Credenciais inválidas")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public String login(@RequestBody LoginDTORequest userDTO) {
        return userService.loginUser(userDTO);
    }

    @GetMapping
    @Operation(summary = "Buscar dados do Usuários por Email", description = "Buscar dados do usuário")
    @ApiResponse(responseCode = "200", description = "Usuário encontrado")
    @ApiResponse(responseCode = "404", description = "Usuário não cadastrado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public ResponseEntity<UserDTOResponse> buscaUsuarioPorEmail(@RequestParam("email") String email,
                                                                @RequestHeader(name = "Authorization", required = false) String token) {
        return ResponseEntity.ok(userService.buscarUsuarioPorEmail(email, token));
    }

    @DeleteMapping("/{email}")
    @Operation(summary = "Deleta Usuário", description = "Deleta o usuário")
    @ApiResponse(responseCode = "200", description = "Usuário deletado com  sucesso")
    @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public ResponseEntity<Void> deletarUserPorEmail(@PathVariable String email,
                                                    @RequestHeader(name = "Authorization", required = false) String token) {
        userService.deletaUserPorEmail(email, token);
        return ResponseEntity.ok().build();
    }

    @PutMapping
    @Operation(summary = "Atualizar dados do usuário", description = "Atualiza dados do usuário")
    @ApiResponse(responseCode = "200", description = "Usuário atualizado com sucesso")
    @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public ResponseEntity<UserDTOResponse> updateUserData(@RequestBody UserDTORequest userDTO,
                                                          @RequestHeader(name = "Authorization", required = false) String token) {
        return ResponseEntity.ok(userService.updateUserData(token, userDTO));
    }

    @PutMapping("/endereco")
    @Operation(summary = "Atualiza endereço do usuário", description = "Atualiza endereço do usuário")
    @ApiResponse(responseCode = "200", description = "Endereço atualizado com sucesso")
    @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public ResponseEntity<AddressDTOResponse> updateAddress(@RequestBody AddressDTORequest dto,
                                                            @RequestParam("id") Long id,
                                                            @RequestHeader(name = "Authorization", required = false) String token) {
        return ResponseEntity.ok(userService.updateAddress(id, dto, token));
    }

    @PutMapping("/telefone")
    @Operation(summary = "Atualiza telefone do usuário", description = "Atualiza telefone do usuário")
    @ApiResponse(responseCode = "200", description = "Telefone atualizado com sucesso")
    @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public ResponseEntity<TelephoneDTOResponse> updateTelephone(@RequestBody TelephoneDTORequest dto,
                                                                @RequestParam("id") Long id,
                                                                @RequestHeader(name = "Authorization", required = false) String token) {
        return ResponseEntity.ok(userService.updateTelephone(id, dto, token));
    }

    @PostMapping("/endereco")
    @Operation(summary = "Salva endereço de usuário", description = "Salva endereço de usuário")
    @ApiResponse(responseCode = "200", description = "Endereço salvo com sucesso")
    @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public ResponseEntity<AddressDTOResponse> registerAddress(@RequestBody AddressDTORequest dto,
                                                              @RequestHeader(name = "Authorization", required = false) String token) {
        return ResponseEntity.ok(userService.registerAddress(token, dto));
    }

    @PostMapping("/telefone")
    @Operation(summary = "Salva telefone de usuário", description = "Salva telefone do usuário")
    @ApiResponse(responseCode = "200", description = "Endereço salvo com sucesso")
    @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public ResponseEntity<TelephoneDTOResponse> registerTelephone(@RequestBody TelephoneDTORequest dto,
                                                                  @RequestHeader(name = "Authorization", required = false) String token) {
        return ResponseEntity.ok(userService.registerTelephone(token, dto));
    }

}




