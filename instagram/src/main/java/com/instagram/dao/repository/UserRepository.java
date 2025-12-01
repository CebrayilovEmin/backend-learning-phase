package com.instagram.dao.repository;

import com.instagram.dao.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<UserEntity,Long> {
    @Query(value = "SELECT * FROM user_2 where surname = :surname", nativeQuery = true)
    List<UserEntity> getAllUser(String surname);

}
