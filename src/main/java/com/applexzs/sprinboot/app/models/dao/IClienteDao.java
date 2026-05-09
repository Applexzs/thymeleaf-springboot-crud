package com.applexzs.sprinboot.app.models.dao;

import com.applexzs.sprinboot.app.models.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;


public interface IClienteDao extends JpaRepository<Cliente, Long> {


}
