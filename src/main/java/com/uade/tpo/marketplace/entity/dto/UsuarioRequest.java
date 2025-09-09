package com.uade.tpo.marketplace.entity.dto;

import com.uade.tpo.marketplace.entity.Role;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UsuarioRequest {
    private String username;
    private String email;
    private String password;
    private String nombre;
    private String apellido;
    private Role rol;
    private Boolean activo;
}
