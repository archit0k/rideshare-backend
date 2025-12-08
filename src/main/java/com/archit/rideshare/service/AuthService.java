package com.archit.rideshare.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.archit.rideshare.dto.AuthRes;
import com.archit.rideshare.dto.LoginReq;
import com.archit.rideshare.dto.RegReq;
import com.archit.rideshare.exception.BadRequestException;
import com.archit.rideshare.exception.NotFoundException;
import com.archit.rideshare.model.User;
import com.archit.rideshare.repository.UserRepo;
import com.archit.rideshare.util.JwtUtil;

@Service
public class AuthService {

    private final UserRepo usrRepo;
    private final PasswordEncoder pwdEnc;
    private final JwtUtil jwtUtil;

    public AuthService(UserRepo usrRepo, PasswordEncoder pwdEnc, JwtUtil jwtUtil) {
        this.usrRepo = usrRepo;
        this.pwdEnc = pwdEnc;
        this.jwtUtil = jwtUtil;
    }

    public void register(RegReq req) {
        if (usrRepo.existsByUname(req.getUname())) {
            throw new BadRequestException("username already exists");
        }

        String role = req.getRole();
        if (role == null || role.isBlank()) {
            throw new BadRequestException("role required");
        }

        role = role.trim().toUpperCase();
        if (!role.startsWith("ROLE_")) {
            role = "ROLE_" + role;
        }

        User u = new User();
        u.setUname(req.getUname());
        u.setPwd(pwdEnc.encode(req.getPwd()));
        u.setRole(role);

        usrRepo.save(u);
    }


    public AuthRes login(LoginReq req) {
        User u = usrRepo.findByUname(req.getUname())
                .orElseThrow(() -> new NotFoundException("invalid creds"));

        if (!pwdEnc.matches(req.getPwd(), u.getPwd())) {
            throw new BadRequestException("invalid creds");
        }

        String token = jwtUtil.genToken(u.getUname(), u.getRole());
        return new AuthRes(token, u.getRole());
    }
}
