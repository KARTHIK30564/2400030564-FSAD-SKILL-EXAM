package com.klef.fsad.exam.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.Date;

@Entity
@Table(name="restaurant")
public class Restaurant 
{
    @Id
    private int restaurantId; 

    private String name;
    private String status;
    private Date date;

    public Restaurant() {}

    public Restaurant(int restaurantId, String name, String status, Date date) {
        this.restaurantId = restaurantId;
        this.name = name;
        this.status = status;
        this.date = date;
    }

    public int getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(int restaurantId) {
        this.restaurantId = restaurantId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

}