package org.uberapp.slitprojectspring.service;


import org.springframework.stereotype.Service;
import org.uberapp.slitprojectspring.dto.UserCreatDto;
import org.uberapp.slitprojectspring.dto.UserResponseDto;
import org.uberapp.slitprojectspring.model.Property;
import org.uberapp.slitprojectspring.model.User;
import org.uberapp.slitprojectspring.repository.PropertyRepository;
import org.uberapp.slitprojectspring.repository.UserRepository;
import org.uberapp.slitprojectspring.utils.PasswordEncoder;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdminService {

    private final UserRepository userRepository;

    private final PropertyRepository propertyRepository;






    public AdminService( UserRepository userRepository, PropertyRepository propertyRepository   ) {
        this.userRepository
                =userRepository;

        this.propertyRepository = propertyRepository;


    }

     public  void deletePropertyById(  Long id) {


         Property property = propertyRepository.findById(id).orElseThrow(
                 () -> new RuntimeException("Property Not  found")
         );



                 propertyRepository.delete(property);
     }

    public List<UserResponseDto> getAllUser( ) {


        List<User> userList = userRepository.findAll();


        return  userList.stream().map(   user ->
                 new UserResponseDto( user.getId() , user.getName()   ,user.getRole(), user.getEmail() , user.getPhoneNumber())

        ).collect(Collectors.toList()) ;

    }




    public UserResponseDto createUser(UserCreatDto dto) {
         User user = new User();




         user.setEmail(dto.email());
         user.setName( dto.name());
         user.setRole(dto.role());
         user.setPhoneNumber( dto.phoneNumber());

         user.setUsername( dto.username());


         user.setPassword(  PasswordEncoder.hashPassword(dto.password()));




         User createdUser  = userRepository.save(user);


         return new UserResponseDto( createdUser.getId() , createdUser.getName(), createdUser
                 .getRole() ,createdUser.getEmail()  ,
                 createdUser.getPhoneNumber()

    );


    }


     public void removeUserById(Long  userId  ) {


         User user = userRepository.findById(userId)
                 .orElseThrow(() -> new RuntimeException("User not found"));

         userRepository.delete(user);





     }



}
