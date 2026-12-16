package com.shoplens;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@SpringBootApplication
@RestController
public class Application {
 public static void main(String[] args){SpringApplication.run(Application.class,args);}
 record Product(String title,String merchant,int price,double rating){}
 @GetMapping("/api/search")
 public Map<String,Object> search(@RequestParam(defaultValue="headphones") String q,@RequestParam(defaultValue="5000") int budget){
 if(q.length()>120 || budget<0) throw new org.springframework.web.server.ResponseStatusException(org.springframework.http.HttpStatus.BAD_REQUEST);
 var products=List.of(new Product(q+" Essential","Demo Store A",1499,4.1),new Product(q+" Plus","Demo Store B",2499,4.5),new Product(q+" Pro","Demo Store C",3999,4.7)).stream().filter(p->p.price()<=budget).toList();
 return Map.of("mode","demo","products",products,"recommendation",products.isEmpty()?"No sample offers within budget.":"Lowest sample price: "+products.getFirst().title());
 }
}