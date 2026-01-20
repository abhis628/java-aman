package in.codingage.blooms.service;

import in.codingage.blooms.models.User;
import in.codingage.blooms.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
  @Autowired
    private UserRepository userRepository;

  public String registerUser(User user){
      if (userRepository.findByUsername(user.getUsername()).isPresent()){
          return "Error : username" + user.getUsername() + "Already exsits";
      }
      if (userRepository.findByEmail(user.getEmail()).isPresent()){
          return "Error : Email" + user.getEmail() + "is Already register ";
      }
      User savedUser =userRepository.save(user);
      return "success : User register with ID " +savedUser.getId();
  }
  public User loginUser(String username ,String password){
      User user = userRepository.findByUsername(username).orElse(null);

      if (user!=null && user.getPassword().equals(password)){
          return user;
      }
      return null;
  }
  public List<User> getAll(){
      return userRepository.findAll();
  }
}
