package in.codingage.blooms.service;

import in.codingage.blooms.models.User;
import in.codingage.blooms.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public String registerUser(User user){
        if (userRepository.findByUsername(user.getUsername())){
          return "Error:UserNmae " + user.getUsername()+ "Already exists";
        }
        if (userRepository.findByEmail(user.getEmail())){
            return "Error: Email" + user.getEmail() + "is already registered";
        }
        User savedUser=userRepository.save(user);
        return "Success : user register with Id : " + savedUser.getId();
    }
    public  User loginUser (String username,String password){
        User user= userRepository.findByUsername(username);
    }
}
