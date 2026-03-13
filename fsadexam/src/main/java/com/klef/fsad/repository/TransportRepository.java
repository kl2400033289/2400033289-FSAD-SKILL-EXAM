package com.klef.fsad.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klef.fsad.model.Transport;

public interface TransportRepository extends JpaRepository<Transport, Integer>
{

}