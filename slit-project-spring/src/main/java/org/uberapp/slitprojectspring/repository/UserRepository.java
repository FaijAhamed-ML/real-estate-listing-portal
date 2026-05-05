package org.uberapp.slitprojectspring.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.uberapp.slitprojectspring.model.User;

import java.util.Optional;


@Repository
public interface UserRepository extends JpaRepository<User , Long> {

    @Override
    Optional<User> findById(Long s);

    @Override
    void deleteById(Long s);


    Optional<User> findByUsername(String  username  ) ;














}
