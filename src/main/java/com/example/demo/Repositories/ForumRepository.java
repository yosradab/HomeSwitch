package com.example.demo.Repositories;

import com.example.demo.entities.Forum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
@EnableJpaRepositories
public interface ForumRepository extends JpaRepository<Forum, Long> {

    List<Forum> findAllByLocalisation(String localisation);
    List<Forum> findAllByReciproque(Date reciproque);
    List<Forum> findAllByAnyechange (Date anyechange);
    List<Forum> findAllByGuestpoints (Date guestpoints);



}
