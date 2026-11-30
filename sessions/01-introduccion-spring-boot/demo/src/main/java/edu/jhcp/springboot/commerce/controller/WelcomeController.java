package edu.jhcp.springboot.commerce.controller;

import edu.jhcp.springboot.commerce.DemoApplication;
import org.slf4j.ILoggerFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

// @RestController: indica que esta clase atenderá solicitudes web y devolverá datos.
@RestController
public class WelcomeController {
    private final static Logger logger = LoggerFactory.getLogger(WelcomeController.class) ;
    // @GetMapping: relaciona una dirección HTTP GET con un método Java.
    @GetMapping("/api/welcome")
    public Map<String,String> welcome() {
        // Map<String, String>: representa los datos que Spring convertirá automáticamente en JSON
        // mediante su infraestructura web.
        System.out.println( "WelcomeController.welcome()");
        return Map.of("message", "Bienvenido a nuestra tienda",
            "application", "Commerce API",
            "status", "running");
    }
    @GetMapping("/api/contact")
    public Map<String, String > contact (){
        logger.info("API preparada");
        return Map.of("name" , "jesus", "description" , "Vendo productos tecnologicos" , "city" , "cucuta");
    }
    @GetMapping("/api/storage")
    public Map<String, String > storage (){
        logger.info("API preparada");
        return Map.of("email" , "jesus@gmail.com", "phone" , "3125796207" , "address" , "sevilla 3n 871");
    }
    @GetMapping("/api/schedule")
    public Map<String , String> schudule(){
        logger.info("Api lista");
        return Map.of("days", "lunes, martes , miercoles", "openingTime", "8:00 am" , "closingTime", "5:00 pm");
    }
    @GetMapping("api/producto")
    public Map<String, Object> producto(){
        logger.info("Api intermedia lista");
        Integer numero = 4;
        Double precio = 8000.321;
        Boolean activo = true;
        return Map.of("id" , numero , "name" , "Coca-Cola 1.5L", "price" , precio , "available", activo);
    }
    @GetMapping("api/catalog")
    public Map<String , Map<String, Object>> catalogo(){
        logger.info("Api intermedia lista");

        return  Map.of(  "01", Map.of("id" , 1 , "name" , "Coca-Cola 1.5L", "price" , 8000.321 , "available", true),
                "02" , Map.of("id" , 2 , "name" , "Pan Integral", "price" , 3000.122 , "available", false),
                "03",  Map.of("id" , 3 , "name" , "oreo", "price" , 2000.2020 , "available", true));
    }


}
