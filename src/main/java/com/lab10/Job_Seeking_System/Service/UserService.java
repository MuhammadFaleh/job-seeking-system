package com.lab10.Job_Seeking_System.Service;

import com.lab10.Job_Seeking_System.Model.User;
import com.lab10.Job_Seeking_System.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository users;

    public List<User> getUsers(){
        return users.findAll();
    }

    public boolean createUser(User user){
        if(getUserById(user.getId()) != null ){
            return false; // user was created before
        }
        users.save(user);
        return true;
    }

    public boolean updateUser(Integer id, User user){
        User u = getUserById(id);
        if(u != null){
            u.setAge(user.getAge());
            u.setName(user.getName());
            u.setPassword(user.getPassword());
            u.setRole(user.getRole());
            users.save(u);
            return true;
        }

        return false; // user not found
    }

    public boolean deleteUser(Integer id){
        User u = getUserById(id);
        if(u != null){
            users.delete(u);
            return true;
        }

        return false; // user not found
    }

    public User getUserById(Integer id){
        return users.findAll().stream().filter(e-> e.getId().equals(id)).findFirst().orElse(null);
    }

    public boolean isEmployer(String role){
        return role.equalsIgnoreCase("EMPLOYER");
    }
}
