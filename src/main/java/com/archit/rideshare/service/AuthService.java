package com.archit.rideshare.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.archit.rideshare.dto.RegReq;
import com.archit.rideshare.model.User;
import com.archit.rideshare.repository.UserRepo;

@Service
public class AuthService {

    private final UserRepo usrRepo;
    private final PasswordEncoder pwdEnc;

    public AuthService(UserRepo usrRepo, PasswordEncoder pwdEnc) {
        this.usrRepo = usrRepo;
        this.pwdEnc = pwdEnc;
    }

    public void register(RegReq req) {
        if (usrRepo.existsByUname(req.getUname())) {
            throw new RuntimeException("username already exists");
        }

        User u = new User();
        u.setUname(req.getUname());
        u.setPwd(pwdEnc.encode(req.getPwd()));
        u.setRole(req.getRole());

        usrRepo.save(u);
    }
}
