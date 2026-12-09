package fr.simplon.domedespuys.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonView;
import fr.simplon.domedespuys.view.UserView;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonView(UserView.Id.class)
    private Long id;

    @Column(nullable= false, length = 120)
    @JsonView(UserView.Email.class)
    private String email;

    @Column(nullable= false)
    private String password;

    @Column(nullable= false, length = 80)
    @JsonView(UserView.Firstname.class)
    private String firstName;

    @Column(nullable= false, length = 80)
    @JsonView(UserView.Lastname.class)
    private String lastName;

    @Column(nullable= false)
    private String roles;

    @Column(length = 20)
    @JsonView(UserView.Phone.class)
    private String phone;

    @Column(nullable= false)
    @JsonView(UserView.CreatedAt.class)
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "user")
    @JsonView(UserView.Address.class)
   private List<Address> addresses;

    @OneToMany(mappedBy = "user")
    @JsonView(UserView.Purchase.class)
    private List<Purchase> purchases;

    @Override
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
    public String getUsername() {
        return email;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
