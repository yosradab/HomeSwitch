package com.example.demo.controllers;

import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.Interfaces.IUserService;
import com.example.demo.Repositories.UserRepository;
import com.example.demo.entities.User;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/HomeForum")
@Slf4j
@SecurityRequirement(name = "javainuseapi")
@Validated
@CrossOrigin(origins = "http://localhost:4200")
public class HomeRestController {
	 @Autowired
	    IUserService userService;
	    @Autowired
	    private UserRepository userRepository;
///////////////////////update Home description//////////////////////


@PostMapping("/uploadPhotos")
public ResponseEntity<String> uploadPhotosHome(@RequestParam("file") MultipartFile file, @RequestParam("email") String email) {
try {
User user = userRepository.findByEmail(email).orElseThrow(() -> new NoSuchElementException("No user found with email: " + email));
user.setPhotos(file.getBytes());
userRepository.save(user);
return ResponseEntity.ok("File uploaded successfully");
} catch (Exception e) {
e.printStackTrace();
return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("File upload failed: " + e.getMessage());
}
}

@GetMapping("/get/{email}")
public ResponseEntity<byte[]> getUserPhotos(@PathVariable String email) {
    User user = userRepository.findByEmail(email).orElse(null);
    if (user == null || user.getPhotos() == null) {
        return ResponseEntity.notFound().build();
    }
    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(MediaType.IMAGE_JPEG);
    headers.setContentLength(user.getPhotos().length);
    return new ResponseEntity<>(user.getPhotos(), headers, HttpStatus.OK);
}


}
