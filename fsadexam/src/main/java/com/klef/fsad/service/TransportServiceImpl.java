package com.klef.fsad.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.model.Transport;
import com.klef.fsad.repository.TransportRepository;

@Service
public class TransportServiceImpl implements TransportService
{

    @Autowired
    private TransportRepository transportRepository;

    @Override
    public String addTransport(Transport t)
    {
        transportRepository.save(t);
        return "Transport Added Successfully";
    }

    @Override
    public String deleteTransport(int id)
    {
        transportRepository.deleteById(id);
        return "Transport Deleted Successfully";
    }
}
