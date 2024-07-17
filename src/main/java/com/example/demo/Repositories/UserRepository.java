package com.example.demo.Repositories;

import java.util.List;



import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.demo.entities.Client;
import com.example.demo.entities.RoleType;
import com.example.demo.entities.StatusUser;
import com.example.demo.entities.User;




@Repository
public interface UserRepository extends JpaRepository<User,Integer>, PagingAndSortingRepository<User,Integer>{

	Page<User> findAll(Specification<User> spec, Pageable pageable);
    List<User> findAll(Specification<User> spec, Sort sort);
    Optional<User> findByEmail(String email);
    List<User> findByRole(RoleType role);
    List<User>findByStatusUser(StatusUser statusUser);
       List<User> findAllByIsSubscribed(boolean b);
       

       @Modifying
       @Query("UPDATE User u SET u.description = :description WHERE u.email = :email")
       int updateDescription(@Param("description") String description, @Param("email") String email);

}
