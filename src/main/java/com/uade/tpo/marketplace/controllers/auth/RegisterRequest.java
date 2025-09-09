package com.uade.tpo.marketplace.controllers.auth;

import com.uade.tpo.marketplace.entity.Role;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RegisterRequest {

    private String username;
    private String email;
    private String password;
    private String nombre;
    private String apellido;
    private Role rol; //
}
