package vallegrande.edu.pe.service;

import vallegrande.edu.pe.model.Computer;
import vallegrande.edu.pe.database.ComputerDao;

import java.util.List;

public class ComputerService {
    private final ComputerDao dao = new ComputerDao();

    public boolean registrar(Computer c) {
        return dao.registrar(c);
    }

    public boolean modificar(Computer c) {
        return dao.modificar(c);
    }

    public boolean eliminar(int codigo) {
        return dao.eliminar(codigo);
    }

    public List<Computer> listar() {
        return dao.listar();
    }
}
