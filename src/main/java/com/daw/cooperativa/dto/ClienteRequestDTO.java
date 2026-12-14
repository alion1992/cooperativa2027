package com.daw.cooperativa.dto;

import java.util.Date;

public record ClienteRequestDTO(String nombre, String apellidos, Date fechaNacimiento, String numTelefono){}
