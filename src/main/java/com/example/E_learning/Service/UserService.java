package com.example.E_learning.Service;

import com.example.E_learning.Model.UserDataModel;
import com.example.E_learning.Model.UserUpdateModel;
import com.example.E_learning.Repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Random;

@Transactional
@Service
public class UserService {

    @Autowired
    private UserRepository repository;
    private final PasswordEncoder passwordEncoder=new BCryptPasswordEncoder();
    public boolean status=false;
    public String statusMsg="";

    public Object[] insertURData(UserDataModel userDataModel){
        Random random = new Random();
        long numberRID = (long) (100000 + random.nextInt(900000)) *(100000 + random.nextInt(900000));
        userDataModel.setId(numberRID);
        if (repository.findByEmail(userDataModel.getEmail()).orElse(null) == null){
            status=true;
            statusMsg="New User";
            String hashedPassword = passwordEncoder.encode(userDataModel.getPassword());
            userDataModel.setPassword(hashedPassword);
            repository.save(userDataModel);
            return new Object[]{status,statusMsg};
        }else{
            status=false;
            statusMsg="Email Existed";
            return new Object[]{status,statusMsg};
        }
    }
    public List<UserDataModel> getAllUserData(){
        return repository.findAll();
    }
    public Object[] findUser(String email, String password){
        UserDataModel userDataModel=repository.findByEmail(email).orElse(null);
        if(userDataModel != null){
//            System.out.println(userDataModel.getId());
            if (passwordEncoder.matches(password, userDataModel.getPassword())){
                status=true;
                statusMsg="password matching";
                return new Object[]{status,statusMsg,userDataModel};
            }else {
                userDataModel=null;
                status=false;
                statusMsg="password not matching";
                return new Object[]{status,statusMsg};
            }
        }else{
            status=false;
            statusMsg="not found email";
            return new Object[]{status,statusMsg};
        }
    }
    public UserDataModel getUserData(long id){
        return repository.findById(id).orElse(null);
    }
    public Object[] updateUser(long id, UserUpdateModel userUpdateModel,UserDataModel userDataModel){
        userDataModel.setId(id);
        userDataModel.setAddress(userUpdateModel.getAddress());
        userDataModel.setCourse(userUpdateModel.getCourse());
        userDataModel.setDOB(userUpdateModel.getDOB());
        userDataModel.setName(userUpdateModel.getName());
        userDataModel.setGender(userUpdateModel.getGender());
        userDataModel.setPhoneNumber(userUpdateModel.getPhoneNumber());
        userDataModel.setQualification(userUpdateModel.getQualification());
        userDataModel.setAvaterPath((userUpdateModel.getAvaterPath()));
        repository.save(userDataModel);
        return new Object[] {};
    }

    public void deleteUser(long id){
        repository.deleteById(id);
    }
    public Object[] resetPassword(String pass,String email){
        UserDataModel userDataModel =repository.findByEmail(email).orElse(null);
        if ( userDataModel != null){
            status=true;
            statusMsg="Reset Password";
            String hashedPassword = passwordEncoder.encode(pass);
            userDataModel.setPassword(hashedPassword);
            repository.save(userDataModel);
            return new Object[]{status,statusMsg};
        }else{
            status=false;
            statusMsg="Email Existed";
            return new Object[]{status,statusMsg};
        }
    }
}
