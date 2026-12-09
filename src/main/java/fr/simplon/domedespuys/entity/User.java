package fr.simplon.domedespuys.entity;

import com.fasterxml.jackson.annotation.JsonView;
import fr.simplon.domedespuys.view.UserView;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonView(UserView.Id.class)
    private Long id;
    @Column(nullable = false)
    @JsonView(UserView.Email.class)
    private String email;
    @Column(nullable = false, length = 128)
    @JsonView(UserView.Password.class)
    private String password;
    @Column(nullable = false, length = 50)
    @JsonView(UserView.Firstname.class)
    private String firstname;
    @Column(nullable = false, length = 50)
    @JsonView(UserView.Lastname.class)
    private String lastname;
    @Column(length = 50)
    @JsonView(UserView.Phone.class)
    private String phone;
    @Column(nullable = false, updatable = false)
    @JsonView(UserView.CreatedAt.class)
    @CreationTimestamp
    private LocalDateTime createdAt;
    @Column(nullable = false)
    private String roles;

    @OneToMany(mappedBy = "user", orphanRemoval = true)
    @JsonView(UserView.Addresses.class)
    private List<Address> addresses;

    @OneToMany(mappedBy = "user")
    @JsonView(UserView.Purchases.class)
    private List<Purchase> purchases;


    @Override
    @NonNull
    public Collection<? extends GrantedAuthority> getAuthorities() {
        List<GrantedAuthority> authorities = new ArrayList<>();
        String cleanedRoles = getRoles()
                .replace("[", "")
                .replace("]", "")
                .replace("\"", "");

        for (String role : cleanedRoles.split(",")) {
            String trimmedRole = role.trim();
            if (!trimmedRole.isEmpty()) {
                authorities.add(new SimpleGrantedAuthority(trimmedRole));
            }
        }
        return authorities;
    }

    @Override
    @NonNull
    public String getUsername() {
        return email;
    }

    @Override
    @NotNull
    public boolean isEnabled() {
        return true;
    }
}

