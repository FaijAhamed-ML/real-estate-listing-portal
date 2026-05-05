package org.uberapp.slitprojectspring.controller;


import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.uberapp.slitprojectspring.dto.CreatePropertyDto;
import org.uberapp.slitprojectspring.dto.InquireDto;
import org.uberapp.slitprojectspring.dto.PropertyResponceDto;
import org.uberapp.slitprojectspring.model.Inquire;
import org.uberapp.slitprojectspring.service.InquireService;
import org.uberapp.slitprojectspring.service.PropertyService;

import java.awt.*;
import java.io.IOException;
import java.util.List;
import java.util.Properties;

@RestController
@RequestMapping("/property")
@CrossOrigin("*")

public class PropertyController {


    private final PropertyService propertyService ;

    private final InquireService inquireService ;


    public PropertyController( PropertyService propertyService, InquireService inquireService) {
        this.inquireService  = inquireService;
        this.propertyService = propertyService ;
    }


    @PostMapping( consumes = MediaType.MULTIPART_FORM_DATA_VALUE)

    public PropertyResponceDto createProperty(@ModelAttribute CreatePropertyDto dto  )  throws IOException {



        return propertyService.createProperty(dto);




    }

    @GetMapping("/{propertyId}/inquires")

    public List<InquireDto> getInquiersByPropertyId(@PathVariable Long propertyId) {


        return inquireService.getAllInquiresByPropertyId(propertyId);

    }

    @GetMapping("/filterProperties")


    public List<PropertyResponceDto>   sortProperties( @RequestParam  double minPrice ,@RequestParam double maxPrice ){


                return propertyService.sortProperties(minPrice , maxPrice);





    }

    @GetMapping("/{userId}")

    public List<PropertyResponceDto> getPropertiesByUserId(@PathVariable Long  userId) {

        return propertyService.getPropertiesByUserId(  userId);

    }

}
