package com.emir.usersystem.Dto;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Request {
    String name;
    String surname;
    String mail;
    String pasword;
}
