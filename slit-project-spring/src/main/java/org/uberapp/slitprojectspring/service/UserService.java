package org.uberapp.slitprojectspring.service;


import org.springframework.stereotype.Service;
import org.uberapp.slitprojectspring.dto.UserResponseDto;
import org.uberapp.slitprojectspring.model.User;
import org.uberapp.slitprojectspring.repository.UserRepository;
import org.uberapp.slitprojectspring.utils.PasswordEncoder;

@Service
public class UserService {



    private final UserRepository userRepository;




    public UserService( UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponseDto login(String username ,  String password) {


        User user = userRepository.findByUsername( username)
                .orElseThrow(
                        () -> new RuntimeException("user name is invalid ")

                ) ;


        if( user  != null &&  PasswordEncoder.checkPassword(password , user.getPassword())){



            return new UserResponseDto(user.getId() , user.getName() ,
                    user.getRole(),
                    user.getEmail() ,
                    user.getPhoneNumber());




        }

        return   null;

















    }






}
