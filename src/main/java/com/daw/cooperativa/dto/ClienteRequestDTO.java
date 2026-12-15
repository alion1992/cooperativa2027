package com.daw.cooperativa.dto;

import com.daw.cooperativa.model.Direccion;

import java.util.Date;

public record ClienteRequestDTO(String nombre, String apellidos, Date fechaNacimiento, String numTelefono, DireccionDTO direccion){}
