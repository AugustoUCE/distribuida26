package com.programacion.ditribuida.customers.rest;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/ping", produces = MediaType.APPLICATION_JSON_VALUE)
@AllArgsConstructor
public class PingRest {

    @GetMapping
    public String ping() {
        return "Pong from Customers Service";
    }


}
