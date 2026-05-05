package org.uberapp.slitprojectspring.service;

import org.springframework.stereotype.Service;
import org.uberapp.slitprojectspring.dto.CreatePropertyDto;
import org.uberapp.slitprojectspring.dto.PropertyResponceDto;
import org.uberapp.slitprojectspring.exception.UserNotFoundException;
import org.uberapp.slitprojectspring.model.Property;
import org.uberapp.slitprojectspring.model.User;
import org.uberapp.slitprojectspring.repository.InquireRepository;
import org.uberapp.slitprojectspring.repository.PropertyRepository;
import org.uberapp.slitprojectspring.repository.UserRepository;
import org.uberapp.slitprojectspring.utils.SortHelper;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;


@Service
public class PropertyService {


    private final PropertyRepository propertyRepository ;

    private final FileStorageService fileStorageService ;
    private final UserRepository userRepository;

    private final SortHelper sortHelper ;
    private final InquireRepository inquireRepository;

    public PropertyService( PropertyRepository propertyRepository , FileStorageService fileStorageService, UserRepository userRepository ,SortHelper sortHelper,
                            InquireRepository inquireRepository)
    {
        this.fileStorageService = fileStorageService;
        this.sortHelper = sortHelper;
         this.propertyRepository = propertyRepository;

         this.userRepository =  userRepository;
        this.inquireRepository = inquireRepository;
    }

    public List<PropertyResponceDto> getPropertiesByUserId( Long  userId){


         userRepository.findById( userId).orElseThrow(

                 () -> new UserNotFoundException(" use is not  found ")
         );


         return propertyRepository.getPropertiesByUserId(userId)
                 .stream().map(
                         properties ->
                                  new PropertyResponceDto(
                                          properties.getUser().getId(),
                                          properties.getDescription(),
                                          properties.getId(),
                                          properties.getDetails(),
                                          properties.getLocation(),
                                          properties.getContactNumber(),
                                          properties.getValue(),
                                          properties.getImagePath()




                                  )
                 ).collect(Collectors.toList());


    }


     public PropertyResponceDto createProperty( CreatePropertyDto dto )  throws IOException {

         User user = userRepository.findById(dto.userId())
                 .orElseThrow(() -> new RuntimeException("User not found"));

         String imagePath = fileStorageService.saveImage(dto.image());

         Property property = new Property() ;
         property.setCreatedAt(LocalDateTime.now());
         property.setDescription( dto.description());
         property.setDetails( dto.details());
         property.setContactNumber(dto.location());
         property.setLocation( dto.location());


         property.setUser( user);

         property.setImagePath( imagePath);
         property.setValue( dto.value() );


         propertyRepository.save( property);

          return new PropertyResponceDto( property.getId() , property.getDescription()   ,
                  property.getId() ,property.getDetails() , property.getLocation() , property.getContactNumber() , property.getValue()  , property.getImagePath()) ;


     }

     public List<PropertyResponceDto> getAllProperties() {

        return  propertyRepository.findAll().stream().map( property ->  new PropertyResponceDto(
                property.getUser().getId(),
                property.getDescription(),
                property.getId(),
                property.getDetails(),
                property.getLocation(),
                property.getContactNumber(),
                property.getValue(),
                property.getImagePath()


        )).collect(Collectors.toList());
     }
     public List<PropertyResponceDto> sortProperties( double minPrice , double maxPrice ){


        List<Property> properties= propertyRepository.getPropertiesByValueBetween(minPrice , maxPrice);



        var sortedProperties = sortHelper.sortProperties(properties);


         return sortedProperties.stream().map(


                 property ->
                         new PropertyResponceDto(
                                 property.getUser().getId(),
                                 property.getDescription(),
                                 property.getId(),
                                 property.getDetails(),
                                 property.getLocation(),
                                 property.getContactNumber(),
                                 property.getValue(),
                                 property.getImagePath()

                         )
         ).collect(Collectors.toList());






     }

}
