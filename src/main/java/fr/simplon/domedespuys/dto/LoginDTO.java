package fr.simplon.domedespuys.dto;

import jakarta.validation.constraints.NotBlank;

public record LoginDTO(@NotBlank String username, @NotBlank String password) {}

// record équivalent d'une classe avec lombok, pratique pour faire des dto