package com.archit.rideshare.dto;

import jakarta.validation.constraints.NotBlank;

public class RideReq {

    @NotBlank
    private String pickLoc;

    @NotBlank
    private String dropLoc;

    public String getPickLoc() {
        return pickLoc;
    }

    public void setPickLoc(String pickLoc) {
        this.pickLoc = pickLoc;
    }

    public String getDropLoc() {
        return dropLoc;
    }

    public void setDropLoc(String dropLoc) {
        this.dropLoc = dropLoc;
    }
}
