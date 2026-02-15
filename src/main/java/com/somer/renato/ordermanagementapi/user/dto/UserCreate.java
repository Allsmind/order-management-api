package com.somer.renato.ordermanagementapi.user.dto;

public record UserCreate(String name, String email, String rawPassword, String role) {
}
