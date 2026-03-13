package com.klef.fsad.service;

import com.klef.fsad.model.Transport;

public interface TransportService 
{
    public String addTransport(Transport t);
    public String deleteTransport(int id);
}