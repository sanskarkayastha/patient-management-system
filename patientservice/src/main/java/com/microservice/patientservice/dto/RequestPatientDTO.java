package com.microservice.patientservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RequestPatientDTO {

    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
    private String name;

    @NotBlank(message = "Email is required")
    @Size(max = 100, message = "Email must be less than 100 characters")
    @Email(message = "Email should be valid")
    private String email;

    @NotBlank(message = "address cannot be empty")
    @Size(max = 100, message = "Address cannot be longer than 100")
    private String address;

    @NotBlank(message = "Date of birth is required")
    private String dateOfBirth;

    public String getName() {
        return name;
    }

    public void setName(
            @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters") @NotBlank(message = "Name is required") String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(
            @Size(max = 100, message = "Email must be less than 100 characters") @Email(message = "Email should be valid") @NotBlank(message = "Email is required") String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(
            @NotBlank(message = "address cannot be empty") @Size(max = 100, message = "address cannot excceed 100 words") String address) {
        this.address = address;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(
            @NotBlank(message = "Date of birth is required") String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

}
