package com.example.validationexample.service;

import com.example.validationexample.UserNotFoundException;
import com.example.validationexample.dto.UserRequest;
import com.example.validationexample.entity.User;
import com.example.validationexample.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class UserService {

    private UserRepository userRepository;

    public User save(UserRequest userRequest){
        User user = User.build(0,userRequest.getName(),userRequest.getEmail(),userRequest.getMobile(),userRequest.getGender(),userRequest.getAge(), userRequest.getNationality());
        return userRepository.save(user);
    }

    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    public User updateUser(int id, UserRequest userRequest) throws UserNotFoundException {
        Optional<User> userOptional = userRepository.findByUserId(id);
        if(userOptional.isPresent()){
            User user = userOptional.get();
            user.setName(userRequest.getName());
            user.setAge(userRequest.getAge());
            user.setEmail(userRequest.getEmail());
            user.setMobile(userRequest.getMobile());
            user.setGender(userRequest.getGender());
            user.setNationality(userRequest.getNationality());
            return userRepository.save(user);
        }
        else{
            throw new UserNotFoundException("User Not Found for id "+id);
        }
    }

    public User getUser(int id) throws UserNotFoundException {
        return userRepository.findByUserId(id)
                .orElseThrow(()-> new UserNotFoundException("User not found for id "+id));
    }
}
