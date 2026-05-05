package org.uberapp.slitprojectspring.controller;


import org.springframework.web.bind.annotation.*;
import org.uberapp.slitprojectspring.dto.InquireDto;
import org.uberapp.slitprojectspring.dto.InquireRequest;
import org.uberapp.slitprojectspring.model.Inquire;
import org.uberapp.slitprojectspring.service.InquireService;

import java.util.List;

@RestController
@RequestMapping("/api/inquire")

@CrossOrigin("*")
public class InquireController {

    private  final InquireService inquireService;


    public InquireController( InquireService inquireService) {
        this.inquireService  = inquireService;
    }



    @PostMapping()
    public InquireDto makeAnInquire (@RequestBody InquireRequest dto) {


        return inquireService.makeAnInquire(dto);
    }

    @GetMapping("/all")

    public List<InquireDto> getAllInquire( ) {
         return  inquireService.getAllInquires();
    }


    @PutMapping("/{userId}/{propertyId}")

    public InquireDto  editInquire( @PathVariable Long userId , @PathVariable Long propertyId , @RequestBody InquireDto dto){

        return inquireService.editInquirePosted(userId , propertyId ,dto);

    }

    @GetMapping("/{userId}")

     public List<InquireDto>  getInquiresByUserId( Long  userId){


         return inquireService.getInquiresByUserId(userId);
    }




}
