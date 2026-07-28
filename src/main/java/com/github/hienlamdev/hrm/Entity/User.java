package com.github.hienlamdev.hrm.Entity;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class User {
    private Long id;
    private String username;
    private String password;
    private String role;
    private boolean enabled;
}
