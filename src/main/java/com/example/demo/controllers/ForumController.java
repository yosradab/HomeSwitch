package com.example.demo.controllers;

import com.example.demo.Interfaces.ForumService;

import com.example.demo.entities.Forum;
import com.example.demo.entities.User;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/HomeForum")
public class ForumController {

    @Autowired
    private ForumService forumService;


    @PostMapping
    public Forum createForum(@RequestBody Forum forum) {
        return forumService.createForum(forum);
    }


    @GetMapping("/{id}")
    public Forum getForumById(@PathVariable Long id) {
        return forumService.getForumById(id);
    }

    @GetMapping
    public List<Forum> getAllForums() {
        return forumService.getAllForums();
    }


    @PutMapping("/{id}")
    public Forum updateForum(@PathVariable Long id, @RequestBody Forum forum) {
        forum.setId(id); // Set ID to ensure update for the intended forum
        return forumService.updateForum(forum);
    }


    @DeleteMapping("/{id}")
    public void deleteForumById(@PathVariable Long id) {
        forumService.deleteForumById(id);
    }


    @GetMapping("/byLocalisation/{localisation}")
    public List<Forum> findAllByLocalisation(@PathVariable String localisation) {
        return forumService.findAllByLocalisation(localisation);
    }

    // get by date dispo_echange_Reciproque

    @GetMapping("/byReciproque")
    public List<Forum> findAllByReciproque(@RequestParam("reciproque") @DateTimeFormat(pattern = "yyyy-MM-dd") Date reciproque) {
        return forumService.findAllByReciproque(reciproque);
    }

    @GetMapping("/byAnyechange")
    public List<Forum> findAllByAnyechange(@RequestParam("anyechange") @DateTimeFormat(pattern = "yyyy-MM-dd") Date anyechange) {
        return forumService.findAllByReciproque(anyechange);
    }

    @GetMapping("/byGuestpoints")
    public List<Forum> findAllByGuestpoints(@RequestParam("guestpoints") @DateTimeFormat(pattern = "yyyy-MM-dd") Date guestpoints) {
        return forumService.findAllByGuestpoints(guestpoints);
    }
   
}
