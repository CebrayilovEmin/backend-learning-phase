package com.chatgpt.dao.repository;

import com.chatgpt.dao.entity.UserEntity;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository {
    @Query(value = "SELECT * FROM chatGpt ",nativeQuery = true)
    List<UserEntity> getUser();

    @Query(value ="SELECT * FROM chatGpt WHERE firstName = :firstName" ,nativeQuery = true)
    UserEntity getByFirstName(@Param("firstName") String firstName);
}
