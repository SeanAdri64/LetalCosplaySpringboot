package com.example.letalCosplay.service;

import java.util.List;

import com.example.letalCosplay.model.Proveedor;

public interface IProveedorService {

    List<Proveedor> listar();

    Proveedor guardar(Proveedor proveedor);
}
