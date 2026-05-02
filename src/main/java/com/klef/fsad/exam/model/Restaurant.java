package com.klef.fsad.exam.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "restaurant_table")
public class Restaurant 
{
    @Id
    private int restaurantId;   // Manual ID

    private String name;
    private String date;
    private String status;
    private String location;
    private String cuisineType;
    private double rating;

    // Default Constructor
    public Restaurant() 
    {
        
    }

    // Parameterized Constructor
    public Restaurant(int restaurantId, String name, String date, String status,
                      String location, String cuisineType, double rating) 
    {
        this.restaurantId = restaurantId;
        this.name = name;
        this.date = date;
        this.status = status;
        this.location = location;
        this.cuisineType = cuisineType;
        this.rating = rating;
    }

    // Getter and Setter for restaurantId
    public int getRestaurantId() 
    {
        return restaurantId;
    }

    public void setRestaurantId(int restaurantId) 
    {
        this.restaurantId = restaurantId;
    }

    // Getter and Setter for name
    public String getName() 
    {
        return name;
    }

    public void setName(String name) 
    {
        this.name = name;
    }

    // Getter and Setter for date
    public String getDate() 
    {
        return date;
    }

    public void setDate(String date) 
    {
        this.date = date;
    }

    public String getStatus() 
    {
        return status;
    }

    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getLocation() 
    {
        return location;
    }

    public void setLocation(String location) 
    {
        this.location = location;
    }

    public String getCuisineType() 
    {
        return cuisineType;
    }

    public void setCuisineType(String cuisineType) 
    {
        this.cuisineType = cuisineType;
    }

    public double getRating() 
    {
        return rating;
    }

    public void setRating(double rating) 
    {
        this.rating = rating;
    }
}