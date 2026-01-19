package in.codingage.blooms.Controller;

import in.codingage.blooms.dto.UserRequest;
import in.codingage.blooms.models.User;
import in.codingage.blooms.repository.UserRepository;
import in.codingage.blooms.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
@RestController
@RequestMapping("/api/user")
public class UserController {
    //signup - create user
    //signin - fetch user

    //update user details

    // CRUD..
    @Autowired
   private UserService userService;
    @PatchMapping("/register")
    public String registerUser(@RequestBody UserRequest request){
        User newUser=new User();
        newUser.setUsername(request.getUsername());
        newUser.setPassword(request.getPassword());
        newUser.setUsername(request.getUsername());
        newUser.setEmail(request.getEmail());
        newUser.setProfileUrl(request.getProfileUrl());
        return userService.registerUser(newUser);
    }
}
