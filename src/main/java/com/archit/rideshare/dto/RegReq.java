package com.archit.rideshare.dto;

import jakarta.validation.constraints.NotBlank;

public class RegReq {

    @NotBlank
    private String uname;

    @NotBlank
    private String pwd;

    @NotBlank
    private String role;

    public String getUname() {
        return uname;
    }

    public void setUname(String uname) {
        this.uname = uname;
    }

    public String getPwd() {
        return pwd;
    }

    public void setPwd(String pwd) {
        this.pwd = pwd;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
