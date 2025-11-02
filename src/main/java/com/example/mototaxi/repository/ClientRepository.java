package com.example.mototaxi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.mototaxi.model.Client;

public interface ClientRepository extends JpaRepository<Client, Long> {}
