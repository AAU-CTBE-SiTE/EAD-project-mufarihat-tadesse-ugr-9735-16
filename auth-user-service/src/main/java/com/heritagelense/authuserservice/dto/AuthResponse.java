
package com.heritagelense.authuserservice.dto;

import com.heritagelense.authuserservice.enums.Role;

public record AuthResponse(
        Long id,
        String fullName,
        String email,
        Role role,
        String message,
        String token
) {}
