package org.uberapp.slitprojectspring.controller;


import org.springframework.web.bind.annotation.*;
import org.uberapp.slitprojectspring.dto.InquireDto;
import org.uberapp.slitprojectspring.service.InquireService;
import org.uberapp.slitprojectspring.service.UserService;

import javax.management.Notification;
import java.util.List;

@RestController
@RequestMapping("/api")

@CrossOrigin("*")
public class NotificationController {

    private final UserService userService ;
    private final InquireService inquireService;

    public NotificationController( UserService userService , InquireService inquireService) {
        this.userService = userService ;
        this.inquireService   = inquireService;



    }

    @GetMapping("/getInquires/{userId}")

    public List<InquireDto> getAllInquiresByUserId(@PathVariable  Long  userId) {


        return  inquireService.getInquiresByOwnerId(userId);

    }






}
