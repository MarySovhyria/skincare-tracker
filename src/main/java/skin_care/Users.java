package skin_care;

import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Email;
import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;


@Entity
@Getter @Setter @NoArgsConstructor
public class Users {
    
    @Id
    @GeneratedValue
    private UUID userId;

    @NotBlank
    private String username;
    @Email
    private String email;
    private String password;
    @CreationTimestamp
    private LocalDateTime createdAt;

    public Users(String username, String email, String password) {
        this.username = username;
        this.email = email;
        this.password = password;
    }

}
