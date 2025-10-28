package com.example.E_learning.Controller;

import com.example.E_learning.Model.UserDataModel;
import com.example.E_learning.Model.UserUpdateModel;
import com.example.E_learning.Service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;


@Controller
public class ApiController {

    @Value("${upload.path}")
    private String uploadPath;

    @Autowired
    UserService userService;
    ImageController imgController=new ImageController();

    @GetMapping(value = "/")
    public String Home(){
        return  "home-page";
    }
    @GetMapping(value = "/register")
    public String Login(Model model) {
        model.addAttribute("collectdata",new UserDataModel());
        model.addAttribute("name", "Asfar");
        return "login-page";
    }
    @PostMapping(value = "/signup")
    public String SignUp(@RequestParam("file") MultipartFile file, UserDataModel userDataModel, Model model, HttpServletRequest request) throws IOException {
        String imgPath=imgController.AvatarImage(file,uploadPath);
        userDataModel.setAvaterPath(imgPath);
        Object[] result=userService.insertURData(userDataModel);
        if (result[0].equals(true)){
            HttpSession session= request.getSession();
            session.setAttribute("email",userDataModel.getEmail());
            session.setAttribute("userId",userDataModel.getId());
            return "redirect:/";
        }else {
            model.addAttribute("collectdata",new UserDataModel());
            model.addAttribute("signStatus",result[1]);
            return "login-page";
        }
    }
    @PostMapping(value = "/login")
    public  String LoginData(@RequestParam("email") String email,
                             @RequestParam("password") String password,
                             HttpServletRequest request,
                             Model model){
        Object[] result=userService.findUser(email,password);
        if (result[0].equals(true)){
            HttpSession session= request.getSession();
            UserDataModel userDataModel= (UserDataModel) result[2];
            session.setAttribute("email",userDataModel.getEmail());
            session.setAttribute("userId",userDataModel.getId());
            return "redirect:/";
        }else {
            model.addAttribute("collectdata",new UserDataModel());
            model.addAttribute("loginStatus",result[1]);
            return "login-page";
        }
    }
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }

    @GetMapping("/account/{id}")
    public String Profile(@PathVariable long id,Model model){
        UserUpdateModel userUpdateModel = new UserUpdateModel();
        UserDataModel userDataModel= userService.getUserData(id);
        userUpdateModel.setAddress(userDataModel.getAddress());
        userUpdateModel.setCourse(userDataModel.getCourse());
        userUpdateModel.setDOB(userDataModel.getDOB());
        userUpdateModel.setName(userDataModel.getName());
        userUpdateModel.setGender(userDataModel.getGender());
        userUpdateModel.setPhoneNumber(userDataModel.getPhoneNumber());
        userUpdateModel.setQualification(userDataModel.getQualification());
        model.addAttribute("updateUser",userUpdateModel);
        model.addAttribute("user",userDataModel);
        return "profile-page";
    }

    @PostMapping("/updateuser/{id}")
    public String UpdateUserdata(@PathVariable long id,UserUpdateModel userUpdateModel,@RequestParam("file") MultipartFile file) throws IOException {
        UserDataModel userDataModel= userService.getUserData(id);
        if (file.isEmpty()){
            userUpdateModel.setAvaterPath(userDataModel.getAvaterPath());
        }else {
            System.out.println(file+"-->file name");
            String imgPath=imgController.AvatarImage(file,uploadPath);
            userUpdateModel.setAvaterPath(imgPath);
        }
        userService.updateUser(id,userUpdateModel,userDataModel);
        return ("redirect:/account/"+id);
    }

    @PostMapping("/account/delete/{id}")
    public  String DeleteAccount(@PathVariable long id,HttpSession session){
        userService.deleteUser(id);
        session.invalidate();
        return "redirect:/";
    }

    @GetMapping("/about")
    public String About(){
        return "/about-page";
    }
    @GetMapping("/course")
    public String Courses(){

        return "course-page";
    }
    @GetMapping("/reset-password-page")
    public String showResetPasswordPage(@RequestParam String email, Model model) {
        model.addAttribute("email", email);
        return "reset-password-page"; // name of your Thymeleaf template
    }
    @PostMapping("/reset-password")
    public String resetPassword(@RequestParam String email,
                                @RequestParam String password,
                                Model model) {
        Object[] result=userService.resetPassword(password,email);
        if (result[0].equals(false)){
            model.addAttribute("error", "User not found!");
            return "reset-password-page";
        }
        return "redirect:/register";
    }

}
