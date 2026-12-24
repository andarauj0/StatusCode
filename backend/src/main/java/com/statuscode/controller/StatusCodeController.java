package com.statuscode.controller;


import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("api/v1/statuscode")
public class StatusCodeController {

    @GetMapping("/200")
    public ResponseEntity<String> response200(){

        return ResponseEntity.ok("Retorno 200");
    }
    @GetMapping("/404")
    public ResponseEntity<String> response404(){

        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Retorno 404");
    }
    @GetMapping("204")
    public ResponseEntity<String> response204(){

        throw new ResponseStatusException(HttpStatus.NO_CONTENT, "Retorno 204");
    }
}
