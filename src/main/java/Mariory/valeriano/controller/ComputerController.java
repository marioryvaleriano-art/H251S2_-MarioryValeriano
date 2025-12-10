package Mariory.valeriano.controller;

import Mariory.valeriano.model.Computer;
import Mariory.valeriano.service.ComputerService;

import java.util.List;

public class ComputerController {
    private final ComputerService service = new ComputerService();

    public boolean registrar(Computer c) { return service.registrar(c); }
    public boolean modificar(Computer c) { return service.modificar(c); }
    public boolean eliminar(int codigo) { return service.eliminar(codigo); }
    public List<Computer> listar() { return service.listar(); }
}
