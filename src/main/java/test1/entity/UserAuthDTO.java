package test1.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.Value;

@Setter
@Getter
@AllArgsConstructor
public class UserAuthDTO {
    private String username;
    private String password;
}
