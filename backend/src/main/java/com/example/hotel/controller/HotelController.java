package com.example.hotel.controller;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/hotels")
public class HotelController{
 @GetMapping
 public String home(){return "Hotel API running";}
}