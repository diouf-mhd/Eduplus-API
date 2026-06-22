package sn.ipd.eduplus.security;



import org.springframework.security.core.GrantedAuthority;

import org.springframework.security.core.authority.SimpleGrantedAuthority;

import org.springframework.security.core.userdetails.UserDetails;

import org.springframework.security.core.userdetails.UserDetailsService;

import org.springframework.security.core.userdetails.UsernameNotFoundException;

import org.springframework.stereotype.Service;

import sn.ipd.eduplus.entities.User;

import sn.ipd.eduplus.repositories.UserRepository;



import java.util.Collection;

import java.util.stream.Collectors;



@Service

public class UserDetailsServiceImpl implements UserDetailsService {



    private final UserRepository userRepository;



    public UserDetailsServiceImpl(UserRepository userRepository) {

        this.userRepository = userRepository;

    }



    @Override

    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        User user = userRepository.findByEmail(email)

                .orElseThrow(() -> new UsernameNotFoundException("Utilisateur introuvable : " + email));



        // On transforme les rôles (ex: "ADMIN") en autorités (ex: "ROLE_ADMIN")

        Collection<? extends GrantedAuthority> authorities = user.getRoles().stream()

                .map(role -> new SimpleGrantedAuthority("ROLE_" + role.getName()))

                .collect(Collectors.toList());



        return new org.springframework.security.core.userdetails.User(

                user.getEmail(),

                user.getPassword(),

                authorities

        );

    }

}