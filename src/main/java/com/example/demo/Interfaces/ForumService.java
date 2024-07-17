package com.example.demo.Interfaces;

import com.example.demo.entities.Forum;

import java.util.Date;
import java.util.List;

public interface ForumService {

    Forum createForum(Forum forum);
    Forum getForumById(Long id);
    List<Forum> getAllForums();
    Forum updateForum(Forum forum);
    void deleteForumById(Long id);
    List<Forum> findAllByLocalisation(String localisation);
    List<Forum> findAllByReciproque(Date reciproque);
    List<Forum> findAllByAnyechange (Date anyechange);
    List<Forum> findAllByGuestpoints (Date guestpoints);
}
