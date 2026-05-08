package com.applexzs.sprinboot.app.models.dao;

import com.applexzs.sprinboot.app.models.entity.Cliente;

import java.util.List;

public interface IClienteDao {

    public List<Cliente> findAll();

    public void save(Cliente cliente);
}
