package com.example.demo.authentication;


import com.example.demo.Repositories.AdminRepository;

import com.example.demo.Repositories.ClientRepository;
import com.example.demo.Repositories.UserRepository;
import com.example.demo.configuration.JwtService;

import com.example.demo.entities.Admin;
import com.example.demo.entities.Client;
import com.example.demo.entities.RoleType;
import com.example.demo.entities.User;

import lombok.RequiredArgsConstructor;
import lombok.RequiredArgsConstructor;




import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import static com.example.demo.entities.RoleType.ADMIN;
import static com.example.demo.entities.RoleType.CLIENT;


@Service
@RequiredArgsConstructor
public class AuthenticationService {
    private final UserRepository repository;
    private final ClientRepository repositoryC;
    private final AdminRepository repositoryAd;

    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthenticationResponse register(RegisterRequest request) {
        User user = null;
        if (request.getRole()==CLIENT){
            Client client = null;

            user = User.builder()
                    .firstname(request.getFirstname())
                    .lastname(request.getLastname())
                    .email(request.getEmail())
                    .password(passwordEncoder.encode(request.getPassword()))
                    .role(CLIENT)
                    .build();
            client = Client.builder()
                    .FirstName(request.getFirstname())
                    .Lastname(request.getLastname())
                    .email(request.getEmail())
                    .CIN(request.getCin())
                    .build();
            repository.save(user);
            repositoryC.save(client);

            System.out.print("A new CLIENT is registred");
        }
       
        else if (request.getRole()== ADMIN){
            user = User.builder()
                    .firstname(request.getFirstname())
                    .lastname(request.getLastname())
                    .email(request.getEmail())
                    .password(passwordEncoder.encode(request.getPassword()))
                    .role(ADMIN)
                    .build();
            repository.save(user);
            
        }
        
       
        var jwtToken = jwtService.generateToken(user);
        return AuthenticationResponse.builder()
                .token(jwtToken)
                .build();
    }
    public AuthenticationResponse authenticate(AuthenticationRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );
        var user = repository.findByEmail(request.getEmail());
        var jwtToken = jwtService.generateToken(user.get());
        System.out.print("Connected Successfully !!!  Welcome To H-S");
        return AuthenticationResponse.builder()
                .token(jwtToken)
                .user(user.get())
                .build();
    }
//    public AuthenticationResponse authenticate(AuthenticationRequest request) {
//
//        var user = repository.findByEmail(request.getEmail());
//        System.out.println(request.getPassword() );
//        System.out.println(user.get().getPassword());
//        if(passwordEncoder.matches(request.getPassword(),user.get().getPassword()) ){
//            authenticationManager.authenticate(
//                new UsernamePasswordAuthenticationToken(
//                        request.getEmail(),
//                        request.getPassword()
//                )
//        );
//        var jwtToken = jwtService.generateToken(user.get());
//        System.out.print("Connected Successfully !!!  Welcome To COCOMARKET");
//        return AuthenticationResponse.builder()
//                .token(jwtToken)
//                .build();
//        }
//        else return null;
//
//    }



}
