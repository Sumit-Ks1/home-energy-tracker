package com.project.user_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
/**
 * DTOs (Data Transfer Objects) are used to move data between the client (Frontend) and the server.
 * @NoArgsConstructor: This is used by JSON Deserializers (like Jackson).
 * When a React/Angular app sends a JSON post request,
 * Jackson creates an empty UserDTO object and uses setters (or reflection) to fill it with the JSON data.
 * If missing: You might get a MismatchedInputException during API calls because Jackson can't instantiate the DTO.
 * @AllArgsConstructor: This is useful for Mapping. When you convert a User entity to a UserDTO,
 * you often use a constructor or a builder to set all fields at once.Flow Side: This is the Client Side (API).
 * It travels through Controllers and is seen by the frontend.
 */
public class UserDto {
    private Long id;
    private String name;
    private String surname;
    private String email;
    private String address;
    private Boolean alerting;
    private Double energyAlertingThreshold;

}
