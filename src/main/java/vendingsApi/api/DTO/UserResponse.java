package vendingsApi.api.DTO;


import vendingsApi.api.Enums.UserRole;

public record UserResponse(
        Long id, String fullName, String email, String phone, UserRole role
        //Пароль НЕ возвращается в ответе по требованиям безопасности
) {}
