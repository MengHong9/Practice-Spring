package org.example.practicespring.dto.student;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class StudentUpdateDto {

    @NotBlank(message = "name is required")
    @NotNull(message = "name can not be empty")
    @Size(min = 5 , max = 20 , message = "name at least 4 to 20 character")
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    private String email;

    @NotNull(message = "phone can not be empty")
    @Size(min = 5  , max = 15 , message = "phone number at least 4 to 20 character")
    private String phone;

}
