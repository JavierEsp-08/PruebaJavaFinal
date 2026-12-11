package cl.duoc.goldenrichfinal.Repository;

import cl.duoc.goldenrichfinal.Model.Proveedor;
import cl.duoc.goldenrichfinal.Model.Vehiculo;

import java.sql.SQLException;
import java.util.List;

public interface IVehiculoDAO {
    List<Vehiculo> listarTodos() throws SQLException;
    Proveedor buscarProveedorPorRut(String rut) throws SQLException;
    boolean existeCodigo(String codigo) throws SQLException;
    int contarPorProveedor(String rutProveedor) throws SQLException;
    void guardarOActualizarProveedor(Proveedor proveedor) throws SQLException;
    boolean insertar(Vehiculo vehiculo) throws SQLException;
    boolean actualizar(Vehiculo vehiculo) throws SQLException;
    boolean eliminar(String codigo) throws SQLException;
}