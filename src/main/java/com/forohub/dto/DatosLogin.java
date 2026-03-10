package com.forohub.dto;

import jakarta.validation.constraints.NotBlank;

public record DatosLogin(

        @NotBlank
        String login,

        @NotBlank
        String password

) {}
