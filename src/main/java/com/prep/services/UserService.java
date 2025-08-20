package com.prep.services;

//import com.prep.model.TeacherAdmin;
import com.prep.model.User;
//import com.prep.repository.TeacherAdminRepository;
import com.prep.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
//    private final TeacherAdminRepository teacherAdminRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
        //this.teacherAdminRepository = teacherAdminRepository;
    }
    public void save(User user){
        userRepository.save(user);

    }
//    public TeacherAdmin saveAdmin(TeacherAdmin teacherAdmin){
//        return teacherAdminRepository.save(teacherAdmin);
//    }

    public List<User> getAll(){
        return userRepository.findAll();
    }

    public User get(String email){
        Optional<User> optional = userRepository.findByEmail(email);
        if (optional.isEmpty()){
            System.out.println("User not found" + email);
            return null;

        }

        return optional.get();
    }
}
