package com.applexzs.sprinboot.app.models.dao;

import com.applexzs.sprinboot.app.models.entity.Cliente;
import org.springframework.data.repository.CrudRepository;



public interface IClienteDao extends CrudRepository<Cliente, Long> {


}
