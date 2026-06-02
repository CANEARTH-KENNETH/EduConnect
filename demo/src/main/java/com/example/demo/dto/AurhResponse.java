package com.example.demo.dto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsContructor;
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AurhResponse {
    private String token;
    @Builder.Default
    private String type= "Bearer";
    private Long parentId;
    private String fullname;
    private String email;
}
