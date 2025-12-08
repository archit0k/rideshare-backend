package com.archit.rideshare.dto;

import jakarta.validation.constraints.NotBlank;

public class LoginReq {

    @NotBlank
    private String uname;

    @NotBlank
    private String pwd;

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
}
