package fr.simplon.domedespuys.service;

import fr.simplon.domedespuys.dto.UserPostDTO;
import fr.simplon.domedespuys.dto.UserPutDTO;
import fr.simplon.domedespuys.entity.User;
import fr.simplon.domedespuys.repository.UserRepository;
import fr.simplon.domedespuys.service.interfaces.IUserService;
import lombok.AllArgsConstructor;
import lombok.NonNull;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
public class UserServiceImpl implements IUserService {

    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder;

    @Override
    public User create(UserPostDTO dto) {
        User user = new User();
        user.setEmail(dto.email);
        user.setFirstName(dto.firstname);
        user.setLastName(dto.lastname);
        user.setPassword(passwordEncoder.encode(dto.password));
        user.setCreatedAt(LocalDateTime.now());
        userRepository.saveAndFlush(user);
        return user;
    }

    @Override
    public User getById(String id) {
        return userRepository.findById(Long.parseLong(id)).orElse(null);
    }

    @Override
    public User update(String id, UserPutDTO dto) {
        User user = getById(id);
        if(user != null){
            dtoToObject(dto, user);
        }
        return user;
    }

    @Override
    public boolean delete(String id) {
        User user = getById(id);

        if (user != null) {
            user.setEmail("anonyme_" + user.getId() + "@deleted.fr");
            user.setFirstName("Anonyme");
            user.setLastName("Anonyme");
            user.setPassword(" ");
            user.setPhone(null);

            userRepository.saveAndFlush(user);
            return true;
        }
        return false;
    }

    private void dtoToObject(UserPutDTO dto, User user){
        user.setLastName(dto.lastname);
        user.setFirstName(dto.firstname);
        user.setPhone(dto.phone);
        userRepository.saveAndFlush(user);
    }

    @Override
    public UserDetails loadUserByUsername(@NonNull String username) throws UsernameNotFoundException {
        User user;
        try{
            Long id = Long.valueOf(username);
            user = userRepository.findById(id).orElseThrow(()-> new UsernameNotFoundException(username));
        }catch (Exception e){
            user = userRepository.findByEmail(username).orElseThrow(()-> new UsernameNotFoundException(username));
        }

        return user;

    }
}
