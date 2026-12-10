package cl.duoc.goldenrichfinal.Repository;
import cl.duoc.goldenrichfinal.Model.*;
import cl.duoc.goldenrichfinal.utils.Conexion;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class VehiculoRepository {
    package cl.duoc.goldenrichfinal.Repository;


        public List<Vehiculo> obtenerTodos() throws SQLException {
            List<Vehiculo> lista = new ArrayList<>();
            String sql = "SELECT v.*, p.razon_social, p.correo_contacto, p.pais_origen " +
                    "FROM vehiculos v INNER JOIN proveedores p ON v.rut_proveedor = p.rut_empresa";

            try (Connection conn = Conexion.obtenerConexion();
                 PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    lista.add(mapearVehiculo(rs));
                }
            }
            return lista;
        }

        public Proveedor buscarProveedorPorRut(String rut) throws SQLException {
            String sql = "SELECT * FROM proveedores WHERE rut_empresa = ?";
            try (Connection conn = Conexion.obtenerConexion();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, rut);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return new Proveedor(
                                rs.getString("rut_empresa"),
                                rs.getString("razon_social"),
                                rs.getString("correo_contacto"),
                                rs.getString("pais_origen")
                        );
                    }
                }
            }
            return null;
        }

        public void registrarVehiculo(Vehiculo v) throws SQLException {
            if (existeCodigo(v.getCodigo())) {
                throw new SQLException("Ya existe un vehículo registrado con el código " + v.getCodigo());
            }
            if (contarVehiculosPorProveedor(v.getProveedor().getRutEmpresa()) >= 5) {
                throw new SQLException("El proveedor ya alcanzó el límite máximo de 5 vehículos registrados (R2).");
            }

            guardarOActualizarProveedor(v.getProveedor());

            String sql = "INSERT INTO vehiculos (codigo, tipo, marca, modelo, anio, fecha_ingreso, precio_base, es_nuevo, " +
                    "estado_comercial, rut_proveedor, tipo_carroceria, tipo_transmision, corridas_asientos, traccion, capacidad_carga, tipo_cabina) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

            try (Connection conn = Conexion.obtenerConexion();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                setParametrosVehiculo(ps, v);
                ps.executeUpdate();
            }
        }

        public void editarVehiculo(Vehiculo v) throws SQLException {
            guardarOActualizarProveedor(v.getProveedor());

            String sql = "UPDATE vehiculos SET marca = ?, modelo = ?, anio = ?, fecha_ingreso = ?, precio_base = ?, " +
                    "es_nuevo = ?, estado_comercial = ?, rut_proveedor = ?, tipo_carroceria = ?, tipo_transmision = ?, " +
                    "corridas_asientos = ?, traccion = ?, capacidad_carga = ?, tipo_cabina = ? WHERE codigo = ?";

            try (Connection conn = Conexion.obtenerConexion();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, v.getMarca());
                ps.setString(2, v.getModelo());
                ps.setInt(3, v.getAnio());
                ps.setDate(4, Date.valueOf(v.getFechaIngreso()));
                ps.setDouble(5, v.getPrecioBase());
                ps.setBoolean(6, v.isEsNuevo());
                ps.setString(7, v.getEstadoComercial());
                ps.setString(8, v.getProveedor().getRutEmpresa());

                if (v instanceof Automovil a) {
                    ps.setString(9, a.getTipoCarroceria());
                    ps.setString(10, a.getTipoTransmision());
                    ps.setNull(11, Types.INTEGER);
                    ps.setNull(12, Types.VARCHAR);
                    ps.setNull(13, Types.INTEGER);
                    ps.setNull(14, Types.VARCHAR);
                } else if (v instanceof Suv s) {
                    ps.setNull(9, Types.VARCHAR);
                    ps.setNull(10, Types.VARCHAR);
                    ps.setInt(11, s.getCorridasAsientos());
                    ps.setString(12, s.getTraccion());
                    ps.setNull(13, Types.INTEGER);
                    ps.setNull(14, Types.VARCHAR);
                } else if (v instanceof Camioneta c) {
                    ps.setNull(9, Types.VARCHAR);
                    ps.setNull(10, Types.VARCHAR);
                    ps.setNull(11, Types.INTEGER);
                    ps.setNull(12, Types.VARCHAR);
                    ps.setInt(13, c.getCapacidadCarga());
                    ps.setString(14, c.getTipoCabina());
                }
                ps.setString(15, v.getCodigo());
                ps.executeUpdate();
            }
        }

        public void eliminarVehiculo(String codigo) throws SQLException {
            String sql = "DELETE FROM vehiculos WHERE codigo = ?";
            try (Connection conn = Conexion.obtenerConexion();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, codigo);
                ps.executeUpdate();
            }
        }

        private boolean existeCodigo(String codigo) throws SQLException {
            String sql = "SELECT COUNT(*) FROM vehiculos WHERE codigo = ?";
            try (Connection conn = Conexion.obtenerConexion();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, codigo);
                try (ResultSet rs = ps.executeQuery()) {
                    return rs.next() && rs.getInt(1) > 0;
                }
            }
        }

        private int contarVehiculosPorProveedor(String rut) throws SQLException {
            String sql = "SELECT COUNT(*) FROM vehiculos WHERE rut_proveedor = ?";
            try (Connection conn = Conexion.obtenerConexion();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, rut);
                try (ResultSet rs = ps.executeQuery()) {
                    return rs.next() ? rs.getInt(1) : 0;
                }
            }
        }

        private void guardarOActualizarProveedor(Proveedor p) throws SQLException {
            String sql = "INSERT INTO proveedores (rut_empresa, razon_social, correo_contacto, pais_origen) " +
                    "VALUES (?, ?, ?, ?) ON DUPLICATE KEY UPDATE razon_social = ?, correo_contacto = ?, pais_origen = ?";
            try (Connection conn = Conexion.obtenerConexion();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, p.getRutEmpresa());
                ps.setString(2, p.getRazonSocial());
                ps.setString(3, p.getCorreoContacto());
                ps.setString(4, p.getPaisOrigen());
                ps.setString(5, p.getRazonSocial());
                ps.setString(6, p.getCorreoContacto());
                ps.setString(7, p.getPaisOrigen());
                ps.executeUpdate();
            }
        }

        private void setParametrosVehiculo(PreparedStatement ps, Vehiculo v) throws SQLException {
            ps.setString(1, v.getCodigo());
            ps.setString(2, v.getTipo());
            ps.setString(3, v.getMarca());
            ps.setString(4, v.getModelo());
            ps.setInt(5, v.getAnio());
            ps.setDate(6, Date.valueOf(v.getFechaIngreso()));
            ps.setDouble(7, v.getPrecioBase());
            ps.setBoolean(8, v.isEsNuevo());
            ps.setString(9, v.getEstadoComercial());
            ps.setString(10, v.getProveedor().getRutEmpresa());

            if (v instanceof Automovil a) {
                ps.setString(11, a.getTipoCarroceria());
                ps.setString(12, a.getTipoTransmision());
                ps.setNull(13, Types.INTEGER);
                ps.setNull(14, Types.VARCHAR);
                ps.setNull(15, Types.INTEGER);
                ps.setNull(16, Types.VARCHAR);
            } else if (v instanceof Suv s) {
                ps.setNull(11, Types.VARCHAR);
                ps.setNull(12, Types.VARCHAR);
                ps.setInt(13, s.getCorridasAsientos());
                ps.setString(14, s.getTraccion());
                ps.setNull(15, Types.INTEGER);
                ps.setNull(16, Types.VARCHAR);
            } else if (v instanceof Camioneta c) {
                ps.setNull(11, Types.VARCHAR);
                ps.setNull(12, Types.VARCHAR);
                ps.setNull(13, Types.INTEGER);
                ps.setNull(14, Types.VARCHAR);
                ps.setInt(15, c.getCapacidadCarga());
                ps.setString(16, c.getTipoCabina());
            }
        }

        private Vehiculo mapearVehiculo(ResultSet rs) throws SQLException {
            Proveedor proveedor = new Proveedor(
                    rs.getString("rut_proveedor"),
                    rs.getString("razon_social"),
                    rs.getString("correo_contacto"),
                    rs.getString("pais_origen")
            );

            String codigo = rs.getString("codigo");
            String tipo = rs.getString("tipo");
            String marca = rs.getString("marca");
            String modelo = rs.getString("modelo");
            int anio = rs.getInt("anio");
            LocalDate fecha = rs.getDate("fecha_ingreso").toLocalDate();
            double precioBase = rs.getDouble("precio_base");
            boolean esNuevo = rs.getBoolean("es_nuevo");
            String estado = rs.getString("estado_comercial");

            return switch (tipo) {
                case "Automóvil" -> new Automovil(codigo, marca, modelo, anio, fecha, precioBase, esNuevo, estado, proveedor,
                        rs.getString("tipo_carroceria"), rs.getString("tipo_transmision"));
                case "SUV" -> new Suv(codigo, marca, modelo, anio, fecha, precioBase, esNuevo, estado, proveedor,
                        rs.getInt("corridas_asientos"), rs.getString("traccion"));
                case "Camioneta" -> new Camioneta(codigo, marca, modelo, anio, fecha, precioBase, esNuevo, estado, proveedor,
                        rs.getInt("capacidad_carga"), rs.getString("tipo_cabina"));
                default -> throw new SQLException("Tipo de vehículo desconocido: " + tipo);
            };
        }
    }


}
