package com.pineaster.lms.service;

import com.pineaster.lms.entity.User;
import com.pineaster.lms.Recommendation.repo.UserReo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserReo userReo;

    public User createUser(User user){
        return  userReo.save(user);
    }

    public Optional<User> getUserById(Integer userId){
        return  userReo.findById(userId);
    }


    //Updating exist user

    public User updateUser(Integer userId, User updateUser){
        Optional<User> existUserOpt =   userReo.findById(userId);

        if(existUserOpt.isPresent()){
            User existingUser = existUserOpt.get();
            existingUser.setName(updateUser.getName());
            existingUser.setEmail(updateUser.getEmail());
            existingUser.setPassword(updateUser.getPassword());

            return userReo.save(existingUser);
        }

        return null;
    }


    public void deleteUser(Integer userId){
        userReo.deleteById(userId);
        System.out.println("User Id  is successfully removed");
    }



}
