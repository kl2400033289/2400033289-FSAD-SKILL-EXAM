package com.klef.fsad.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klef.fsad.model.Transport;
import com.klef.fsad.service.TransportService;

@RestController
@RequestMapping("/transport")
public class TransportController 
{
    @Autowired
    private TransportService transportService;

    @PostMapping("/add")
    public String addTransport(@RequestBody Transport t)
    {
        return transportService.addTransport(t);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteTransport(@PathVariable int id)
    {
        return transportService.deleteTransport(id);
    }
}