package org.uberapp.slitprojectspring.controller;


import org.springframework.web.bind.annotation.*;
import org.uberapp.slitprojectspring.dto.AuthDto;
import org.uberapp.slitprojectspring.dto.PropertyResponceDto;
import org.uberapp.slitprojectspring.dto.UserResponseDto;
import org.uberapp.slitprojectspring.model.Inquire;
import org.uberapp.slitprojectspring.service.InquireService;
import org.uberapp.slitprojectspring.service.PropertyService;
import org.uberapp.slitprojectspring.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")

public class UserController {




     private final UserService userService ;
     private final InquireService inquireService;

     private final PropertyService propertyService;


     public UserController ( UserService userService  , InquireService inquireService, PropertyService propertyService ) {
         this.userService = userService
                 ;

         this.inquireService = inquireService;

         this.propertyService= propertyService;
     }



     @PostMapping("/login")
     public UserResponseDto login(@RequestBody AuthDto authDto) {

         return userService.login( authDto.username() , authDto.password());


     }



     @DeleteMapping("/{inquireId}")
    public boolean deleteAnInquire( @PathVariable   Long inquireId ){

         return inquireService.deleteInquire(inquireId);
     }



     @GetMapping("/property/{userId}")

    public List<PropertyResponceDto> getAllPropertiesByUserId( @PathVariable  Long userId) {


         return propertyService.getPropertiesByUserId(userId);



     }







}
