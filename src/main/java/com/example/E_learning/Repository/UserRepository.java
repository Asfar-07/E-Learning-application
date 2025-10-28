package com.example.E_learning.Repository;

import com.example.E_learning.Model.UserDataModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserDataModel,Long> {

    Optional<UserDataModel> findByEmail(String email);

}
