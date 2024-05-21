package com.example.demo.services;

import com.example.demo.Interfaces.ForumService;
import com.example.demo.Repositories.ForumRepository;
import com.example.demo.entities.Forum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class ForumServiceImpl implements ForumService {

    @Autowired
    private ForumRepository forumRepository;

    @Override
    public Forum createForum(Forum forum) {
        return forumRepository.save(forum);
    }

    @Override
    public Forum getForumById(Long id) {
        return forumRepository.findById(id).orElse(null);
    }

    @Override
    public List<Forum> getAllForums() {
        return forumRepository.findAll();
    }

    @Override
    public Forum updateForum(Forum forum) {
        return forumRepository.save(forum);
    }

    @Override
    public void deleteForumById(Long id) {
        forumRepository.deleteById(id);
    }

    @Override
    public List<Forum> findAllByLocalisation(String localisation) {
        return forumRepository.findAllByLocalisation(localisation);
    }

    @Override
    public List<Forum> findAllByReciproque(Date reciproque) {
        return forumRepository.findAllByReciproque(reciproque);
    }

    @Override
    public List<Forum> findAllByAnyechange(Date anyechange) {
        return forumRepository.findAllByAnyechange(anyechange);
    }

    @Override
    public List<Forum> findAllByGuestpoints(Date guestpoints) {
        return forumRepository.findAllByGuestpoints(guestpoints);
    }




}
