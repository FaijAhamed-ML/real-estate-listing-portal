package org.uberapp.slitprojectspring.dto;

import org.springframework.web.multipart.MultipartFile;

public record CreatePropertyDto(



        Long  userId ,
        String description ,


        String contactNumber ,
        String location ,

        String details  ,


        double value ,
        MultipartFile image




) {
}
