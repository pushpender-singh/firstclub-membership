package com.firstclub.controller;
import org.springframework.web.bind.annotation.*;import java.util.*;
@RestController @RequestMapping("/membership")
public class MembershipController{
@GetMapping("/plans") public List<String> plans(){return List.of("MONTHLY","QUARTERLY","YEARLY");}
@GetMapping("/tiers") public List<String> tiers(){return List.of("SILVER","GOLD","PLATINUM");}
@PostMapping("/subscribe") public String subscribe(){return "Subscribed";}
@PutMapping("/upgrade") public String upgrade(){return "Upgraded";}
@PutMapping("/downgrade") public String downgrade(){return "Downgraded";}
@DeleteMapping("/cancel/{id}") public String cancel(@PathVariable String id){return "Cancelled "+id;}
}