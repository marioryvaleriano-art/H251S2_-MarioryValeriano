package vallegrande.edu.pe.database;

import vallegrande.edu.pe.model.Computer;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ComputerDao {

    public boolean registrar(Computer c) {
        String sql = "INSERT INTO computer (tipoEquipo, marca, modelo, sistemaOperativo, ram, almacenamiento, fechaMantenimiento, fechaRegistro, estado) VALUES (?,?,?,?,?,?,?,?,?)";
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, c.getTipoEquipo());
            ps.setString(2, c.getMarca());
            ps.setString(3, c.getModelo());
            ps.setString(4, c.getSistemaOperativo());
            ps.setInt(5, c.getRam());
            ps.setInt(6, c.getAlmacenamiento());
            ps.setString(7, c.getFechaMantenimiento());
            ps.setString(8, c.getFechaRegistro());
            ps.setString(9, c.getEstado());

            int filas = ps.executeUpdate();
            if(filas > 0) {
                ResultSet rs = ps.getGeneratedKeys();
                if(rs.next()) {
                    c.setCodigo(rs.getInt(1));
                }
                return true;
            }
            return false;
        } catch (SQLException e) {
            System.out.println("Error al registrar: " + e.getMessage());
            return false;
        }
    }

    public boolean modificar(Computer c) {
        String sql = "UPDATE computer SET tipoEquipo=?, marca=?, modelo=?, sistemaOperativo=?, ram=?, almacenamiento=?, fechaMantenimiento=?, fechaRegistro=?, estado=? WHERE codigo=?";
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, c.getTipoEquipo());
            ps.setString(2, c.getMarca());
            ps.setString(3, c.getModelo());
            ps.setString(4, c.getSistemaOperativo());
            ps.setInt(5, c.getRam());
            ps.setInt(6, c.getAlmacenamiento());
            ps.setString(7, c.getFechaMantenimiento());
            ps.setString(8, c.getFechaRegistro());
            ps.setString(9, c.getEstado());
            ps.setInt(10, c.getCodigo());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al modificar: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int codigo) {
        String sql = "DELETE FROM computer WHERE codigo=?";
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, codigo);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar: " + e.getMessage());
            return false;
        }
    }

    public Computer buscarPorCodigo(int codigo) {
        String sql = "SELECT * FROM computer WHERE codigo=?";
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, codigo);
            ResultSet rs = ps.executeQuery();
            if(rs.next()) {
                return new Computer(
                        rs.getInt("codigo"),
                        rs.getString("tipoEquipo"),
                        rs.getString("marca"),
                        rs.getString("modelo"),
                        rs.getString("sistemaOperativo"),
                        rs.getInt("ram"),
                        rs.getInt("almacenamiento"),
                        rs.getString("fechaMantenimiento"),
                        rs.getString("fechaRegistro"),
                        rs.getString("estado")
                );
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar: " + e.getMessage());
        }
        return null;
    }

    public List<Computer> listar() {
        List<Computer> lista = new ArrayList<>();
        String sql = "SELECT * FROM computer";
        try (Connection con = ConexionBD.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while(rs.next()) {
                lista.add(new Computer(
                        rs.getInt("codigo"),
                        rs.getString("tipoEquipo"),
                        rs.getString("marca"),
                        rs.getString("modelo"),
                        rs.getString("sistemaOperativo"),
                        rs.getInt("ram"),
                        rs.getInt("almacenamiento"),
                        rs.getString("fechaMantenimiento"),
                        rs.getString("fechaRegistro"),
                        rs.getString("estado")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar: " + e.getMessage());
        }
        return lista;
    }
}
