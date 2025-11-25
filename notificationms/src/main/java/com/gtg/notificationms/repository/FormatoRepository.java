package com.gtg.notificationms.repository;

import com.gtg.notificationms.entity.Formato;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface FormatoRepository extends JpaRepository<Formato, UUID> {
}
