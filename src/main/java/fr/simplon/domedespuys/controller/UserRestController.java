package fr.simplon.domedespuys.controller;

import com.fasterxml.jackson.annotation.JsonView;
import fr.simplon.domedespuys.dto.UserPostDTO;
import fr.simplon.domedespuys.dto.UserPutDTO;
import fr.simplon.domedespuys.entity.User;
import fr.simplon.domedespuys.service.interfaces.IUserService;
import fr.simplon.domedespuys.view.UserView;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/api")
public class UserRestController {

    private final IUserService userService;

    @GetMapping("/admin/user/{id}")
    @JsonView(UserView.UserDetailView.class)
    public User getUserById(@PathVariable String id) {
        return userService.getById(id);
    }

    @PostMapping("/user")
    @ResponseStatus(HttpStatus.CREATED)
    @JsonView(UserView.UserDetailView.class)
    public User createUser(@Valid @RequestBody UserPostDTO dto){
        return userService.create(dto);
    }

    @PutMapping("/user/{id}")
    @PreAuthorize("@userVoter.canEdit(#id, authentication)")
    @JsonView(UserView.UserDetailView.class)
    public User updateUser(@PathVariable String id,@Valid @RequestBody UserPutDTO dto){
        return userService.update(id,dto);
    }

    @DeleteMapping("/admin/{id}")
    @JsonView(UserView.UserDetailView.class)
    public boolean deleteUser(@PathVariable String id){
        return userService.delete(id);
    }


}