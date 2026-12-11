package cl.duoc.goldenrichfinal.Repository;

import cl.duoc.goldenrichfinal.Model.Proveedor;
import cl.duoc.goldenrichfinal.Model.Vehiculo;

import java.sql.SQLException;
import java.util.List;

public class VehiculoRepository {

    private static final int MAX_VEHICULOS_POR_PROVEEDOR = 5;
    private final IVehiculoDAO vehiculoDAO;

    public VehiculoRepository() {
        this.vehiculoDAO = new VehiculoDAOImpl();
    }

    public VehiculoRepository(IVehiculoDAO vehiculoDAO) {
        this.vehiculoDAO = vehiculoDAO;
    }

    public List<Vehiculo> obtenerTodos() throws SQLException {
        return vehiculoDAO.listarTodos();
    }

    public Proveedor buscarProveedorPorRut(String rut) throws SQLException {
        return vehiculoDAO.buscarProveedorPorRut(rut);
    }

    public boolean registrarVehiculo(Vehiculo vehiculo) throws SQLException {
        if (vehiculoDAO.existeCodigo(vehiculo.getCodigo())) {
            throw new IllegalArgumentException("Ya existe un vehículo registrado con el código: " + vehiculo.getCodigo());
        }

        String rutProveedor = vehiculo.getProveedor().getRutEmpresa();
        if (vehiculoDAO.contarPorProveedor(rutProveedor) >= MAX_VEHICULOS_POR_PROVEEDOR) {
            throw new IllegalArgumentException(
                    "Regla R2: El proveedor " + rutProveedor + " ya alcanzó el límite máximo de " +
                            MAX_VEHICULOS_POR_PROVEEDOR + " vehículos registrados."
            );
        }

        vehiculoDAO.guardarOActualizarProveedor(vehiculo.getProveedor());
        return vehiculoDAO.insertar(vehiculo);
    }

    public boolean editarVehiculo(Vehiculo vehiculo) throws SQLException {
        vehiculoDAO.guardarOActualizarProveedor(vehiculo.getProveedor());
        return vehiculoDAO.actualizar(vehiculo);
    }

    public boolean eliminarVehiculo(String codigo) throws SQLException {
        return vehiculoDAO.eliminar(codigo);
    }
}