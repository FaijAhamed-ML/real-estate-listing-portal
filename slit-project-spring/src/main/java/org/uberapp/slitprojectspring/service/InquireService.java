package org.uberapp.slitprojectspring.service;


import org.springframework.stereotype.Service;
import org.uberapp.slitprojectspring.dto.InquireDto;
import org.uberapp.slitprojectspring.dto.InquireRequest;
import org.uberapp.slitprojectspring.exception.InquireException;
import org.uberapp.slitprojectspring.exception.UserNotFoundException;
import org.uberapp.slitprojectspring.model.Inquire;
import org.uberapp.slitprojectspring.model.Property;
import org.uberapp.slitprojectspring.model.User;
import org.uberapp.slitprojectspring.repository.InquireRepository;
import org.uberapp.slitprojectspring.repository.PropertyRepository;
import org.uberapp.slitprojectspring.repository.UserRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class InquireService {

    private  final InquireRepository  inquireRepository;
    private  final UserRepository userRepository ;
    private final PropertyRepository propertyRepository;


    public InquireService(InquireRepository repository , UserRepository userRepository,
                          PropertyRepository propertyRepository) {
        this.inquireRepository= repository  ;
        this.userRepository = userRepository;
        this.propertyRepository = propertyRepository;
    }


    public void deleteInquireById( Long id){


        inquireRepository.deleteById(
                id
        );
    }

    public List<InquireDto> getAllInquires() {
        return inquireRepository.findAll().stream()
                .map(inquire -> new InquireDto(
                        inquire.getUser().getId(),
                        inquire.getPropertyId(),
                        inquire.getDescription() ,
                        inquire.getName() ,
                        inquire.getContactNumber()
                ))
                .collect(Collectors.toList());
    }

    public   boolean deleteInquire(Long inquireId)

     {
         inquireRepository.findById(inquireId).orElseThrow(

                 () -> new RuntimeException("inquire Id not gound ")

         );

          inquireRepository.deleteById(inquireId);
          return true;







     }
     public List<InquireDto> getInquiresByUserId( Long id ) {


         User user = userRepository.findById( id ).orElseThrow(


                 () ->  new UserNotFoundException(" user not found   with  the id")
         )
                 ;

          List<Inquire> inquires = inquireRepository.getInquiresByUserId( id );

            return inquires.stream().map(
                    inquire ->  new InquireDto(
                            inquire.getUser().getId(),
                            inquire.getPropertyId(),
                            inquire.getDescription(),
                            inquire.getName() ,
                            inquire.getContactNumber()
                    )
            ).collect(Collectors.toList());




     }
     public List<InquireDto> getInquiresByOwnerId(  Long id) {


         List<Inquire> inquires  =    inquireRepository.getInquiresByOwnerId(id);



           return   inquires.stream().map(
                    inquire ->
                            new InquireDto(
                                    inquire.getUser().getId(),
                                    inquire.getPropertyId(),
                                    inquire.getDescription(),
                                    inquire.getName(),
                                     inquire.getContactNumber()


                            )

           ).collect(Collectors.toList());
     }

     public InquireDto editInquirePosted( Long userId , Long propertyId, InquireDto dto) {


        propertyRepository.findById( propertyId).orElseThrow(

                ()  -> new RuntimeException("property not found ")
        );

       Inquire inquire = inquireRepository.getInquireByPropertyIdAndUserId(
               userId, propertyId
       ).orElseThrow(
               () -> new RuntimeException(" inquire not  found ")
       );

       inquire.setDescription(dto.description());
       inquireRepository.save(inquire);
       return new InquireDto( inquire.getUser().getId(), inquire.getPropertyId() , inquire.getDescription() , inquire.getName() ,   inquire.getContactNumber());



     }

     public List<InquireDto> getAllInquiresByPropertyId(  Long propertyId )
     {

         return  inquireRepository.getInquireByPropertyId( propertyId).stream()
                 .map(
                         inquires ->
                             new InquireDto(
                                     inquires.getUser().getId(),
                                     inquires.getPropertyId(),
                                     inquires.getDescription(),
                                     inquires.getName() ,
                                     inquires.getContactNumber()

                             )


                 ).collect(Collectors.toList());
     }
     public InquireDto makeAnInquire(  InquireRequest dto ) {



        User  user = userRepository.findById( dto.userId()).orElseThrow
                (

                        () -> new UserNotFoundException(" user is not  found ")
                )

                ;

      User owner =  userRepository.findById( dto.ownerId()).orElseThrow(

              () ->  new UserNotFoundException(" owner is not found")
      )
;

         List<Property> properties = propertyRepository.getPropertiesByUserId(dto.ownerId());

         boolean isOwner = properties.stream()
                 .anyMatch(property -> property.getUser().getId().equals(dto.userId()));

         if (isOwner) {
             throw new RuntimeException("You are not allowed to inquire on your own property");
         }


 propertyRepository.findById(dto.propertyId()).orElseThrow(
                 () -> new InquireException("Property  not  found ")

         );
         Inquire inquire = new Inquire();

         inquire.setUser( user);
         inquire.setDescription(dto.description());
         inquire.setCreatedAt(LocalDateTime.now());
         inquire.setName(dto.name());
         inquire.setContactNumber( dto.contactNumber());

         inquire.setOwner( owner);



          inquire.setPropertyId( dto.propertyId());
         inquireRepository.save(inquire);



          return new InquireDto( inquire.getUser().getId() , inquire.getPropertyId() , inquire.getDescription() , inquire.getName()
           , inquire.getContactNumber())
;







     }

}
