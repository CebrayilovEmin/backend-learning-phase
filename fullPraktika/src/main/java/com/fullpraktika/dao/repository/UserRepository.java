package com.fullpraktika.dao.repository;

import com.fullpraktika.dao.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import javax.swing.text.html.Option;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserEntity,Long> {
    @Query(value = "SELECT * FROM user_3 WHERE name = :name", nativeQuery = true)
    Optional<UserEntity> getUser(String name);

}
