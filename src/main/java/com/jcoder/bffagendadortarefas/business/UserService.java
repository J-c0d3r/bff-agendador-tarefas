package com.jcoder.bffagendadortarefas.business;

import com.jcoder.bffagendadortarefas.business.dto.in.AddressDTORequest;
import com.jcoder.bffagendadortarefas.business.dto.in.LoginDTORequest;
import com.jcoder.bffagendadortarefas.business.dto.in.TelephoneDTORequest;
import com.jcoder.bffagendadortarefas.business.dto.in.UserDTORequest;
import com.jcoder.bffagendadortarefas.business.dto.out.AddressDTOResponse;
import com.jcoder.bffagendadortarefas.business.dto.out.TelephoneDTOResponse;
import com.jcoder.bffagendadortarefas.business.dto.out.UserDTOResponse;
import com.jcoder.bffagendadortarefas.infrastructure.client.UserClient;
import lombok.RequiredArgsConstructor;
import org.apache.catalina.User;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserClient userClient;


    public UserDTOResponse saveUser(UserDTORequest userDTO) {
        return userClient.salveUser(userDTO);
    }

    public String loginUser(LoginDTORequest dto) {
        return userClient.login(dto);
    }

    public UserDTOResponse buscarUsuarioPorEmail(String email, String token) {
        return userClient.buscaUsuarioPorEmail(email, token);
    }

    public void deletaUserPorEmail(String email, String token) {
        userClient.deletarUserPorEmail(email, token);
    }

    public UserDTOResponse updateUserData(String token, UserDTORequest userDTO) {
        return userClient.updateUserData(userDTO, token);
    }

    public AddressDTOResponse updateAddress(Long idAddress, AddressDTORequest addressDTO, String token) {
        return userClient.updateAddress(addressDTO, idAddress, token);
    }

    public TelephoneDTOResponse updateTelephone(Long idTel, TelephoneDTORequest telephoneDTO, String token) {
        return userClient.updateTelephone(telephoneDTO, idTel, token);
    }

    public AddressDTOResponse registerAddress(String token, AddressDTORequest dto) {
        return userClient.registerAddress(dto, token);
    }

    public TelephoneDTOResponse registerTelephone(String token, TelephoneDTORequest dto) {
        return userClient.registerTelephone(dto, token);
    }

}




