package com.archit.rideshare.model;

import java.util.Date;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "rides")
public class Ride {

    @Id
    private String id;
    private String userId;
    private String driverId;
    private String pickLoc;
    private String dropLoc;
    private String sts;
    private Date createdAt;

    public Ride() {
    }

    public Ride(String id, String userId, String driverId,
                String pickLoc, String dropLoc,
                String sts, Date createdAt) {
        this.id = id;
        this.userId = userId;
        this.driverId = driverId;
        this.pickLoc = pickLoc;
        this.dropLoc = dropLoc;
        this.sts = sts;
        this.createdAt = createdAt;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getDriverId() {
        return driverId;
    }

    public void setDriverId(String driverId) {
        this.driverId = driverId;
    }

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

    public String getSts() {
        return sts;
    }

    public void setSts(String sts) {
        this.sts = sts;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }
}
