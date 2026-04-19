//package com.example.keyclockswihhcsv.api;
//
//
//import com.example.keyclockswihhcsv.dto.UserDTO;
//import com.example.keyclockswihhcsv.service.ExcelService;
//import com.example.keyclockswihhcsv.service.UserService;
//
//
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.multipart.MultipartFile;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/users")
//public class UserController {
//
//
//    private final UserService userService;
//    private final ExcelService excelService;
//
//    public UserController(
//            UserService userService, ExcelService excelService) {
//
//        this.userService = userService;
//        this.excelService = excelService;
//    }
//
//    // create single user (for Postman testing)
//    @PostMapping("/create")
//    public String createUser(@RequestBody UserDTO user,){
//
//        try{
//
//            userService.createUser(user,"master",);
//
//            return "User created successfully";
//
//        }catch(Exception e){
//
//            return "Error creating user: "+e.getMessage();
//        }
//    }
//
//    @PostMapping("/import")
//    public String importUsers(@RequestParam("file") MultipartFile file){
//
//        try{
//
//            List<UserDTO> users =
//                    excelService.readUsers(file.getInputStream());
//
//            for(UserDTO user : users){
//
//                userService.createUser(user,"master");
//
//            }
//
//            return "Users imported successfully";
//
//        }catch(Exception e){
//
//            return "Error importing users: "+e.getMessage();
//        }
//
//
//    }
//}