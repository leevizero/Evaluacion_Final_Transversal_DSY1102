package cl.duoc.MSF.repository;

import cl.duoc.MSF.model.*;
import cl.duoc.MSF.utils.Conexion;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class BaseRepository {
    private final Conexion conexion;

    private static final int MAX_COMBATE = 5;
    private static final int MAX_MEDICA = 5;
    private static final int MAX_ADMINISTRATIVO = 5;
    private static final int MAX_INTELIGENCIA = 5;

    public BaseRepository() {
        this.conexion = new Conexion();
    }

    public ArrayList<Proveedor> obtenerProveedores() throws SQLException {
        ArrayList<Proveedor> proveedores = new ArrayList<>();
        String sql = "SELECT rut_empresa, nombre_proveedor, correo_proveedor, telefono, rubro FROM proveedores ORDER BY nombre_proveedor";

        try (Connection cone = conexion.getCone();
             PreparedStatement ps = cone.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                proveedores.add(new Proveedor(
                        rs.getString("rut_empresa"),
                        rs.getString("nombre_proveedor"),
                        rs.getString("correo_proveedor"),
                        rs.getString("telefono"),
                        rs.getString("rubro")
                ));
            }
        }
        return proveedores;
    }

    public boolean agregarProveedor(Proveedor p) throws SQLException {
        String sql = "INSERT INTO proveedores(rut_empresa, nombre_proveedor, correo_proveedor, telefono, rubro) VALUES(?,?,?,?,?)";
        try (Connection cone = conexion.getCone();
             PreparedStatement ps = cone.prepareStatement(sql)) {

            ps.setString(1, p.getRutEmpresa());
            ps.setString(2, p.getNombreProveedor());
            ps.setString(3, p.getCorreoProveedor());
            ps.setString(4, p.getTelefono());
            ps.setString(5, p.getRubro());

            return ps.executeUpdate() == 1;
        }
    }
    public boolean modificarProveedor(Proveedor p) throws SQLException {
        String sql = "UPDATE proveedores SET nombre_proveedor=?, correo_proveedor=?, telefono=?, rubro=? WHERE rut_empresa=?";
        try (Connection cone = conexion.getCone();
             PreparedStatement ps = cone.prepareStatement(sql)) {

            ps.setString(1, p.getNombreProveedor());
            ps.setString(2, p.getCorreoProveedor());
            ps.setString(3, p.getTelefono());
            ps.setString(4, p.getRubro());
            ps.setString(5, p.getRutEmpresa());

            return ps.executeUpdate() == 1;
        }
    }
    public boolean eliminarProveedor(String rutEmpresa) throws SQLException {
        String sql = "DELETE FROM proveedores WHERE rut_empresa = ?";
        try (Connection cone = conexion.getCone();
             PreparedStatement ps = cone.prepareStatement(sql)) {

            ps.setString(1, rutEmpresa);
            return ps.executeUpdate() == 1;
        }
    }


    private int contarBasesActivasPorTipo(Connection cone, String tipoBase, String codigoExcluir) throws SQLException {
        // Variante R3: cuenta las bases del tipo que NO están en el último estado ("Base construida")
        String sql = (codigoExcluir == null)
                ? "SELECT COUNT(*) FROM base WHERE tipo_base = ? AND estado_construccion <> 'Base construida'"
                : "SELECT COUNT(*) FROM base WHERE tipo_base = ? AND estado_construccion <> 'Base construida' AND codigo <> ?";

        try (PreparedStatement ps = cone.prepareStatement(sql)) {
            ps.setString(1, tipoBase);
            if (codigoExcluir != null) {
                ps.setString(2, codigoExcluir);
            }
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        return 0;
    }

    private void validarCapacidadPorTipo(Connection cone, String tipo, String codigoExcluir) throws SQLException {
        int activas = contarBasesActivasPorTipo(cone, tipo, codigoExcluir);
        int maximo = switch (tipo) {
            case "Combate" -> MAX_COMBATE;
            case "Médica" -> MAX_MEDICA;
            case "Administrativo" -> MAX_ADMINISTRATIVO;
            case "Inteligencia" -> MAX_INTELIGENCIA;
            default -> throw new IllegalArgumentException("Tipo de base no reconocido: " + tipo);
        };

        if (activas >= maximo) {
            throw new IllegalArgumentException("Capacidad máxima alcanzada para bases de tipo " + tipo +
                    " (máximo " + maximo + " bases activas sin construir).");
        }
    }

    public boolean agregarBase(Base b) throws SQLException {
        String sqlBase = "INSERT INTO base(codigo, tipo_base, nombre_base, cantidad_soldados, fecha_construccion, cantidad_armamento, precio_base, estado_construccion, rut_empresa) VALUES(?,?,?,?,?,?,?,?,?)";
        Connection cone = null;

        try {
            cone = conexion.getCone();
            validarCapacidadPorTipo(cone, b.getTipo(),null);

            cone.setAutoCommit(false);

            try (PreparedStatement ps = cone.prepareStatement(sqlBase)) {
                ps.setString(1, b.getCodigo());
                ps.setString(2, b.getTipo());
                ps.setString(3, b.getNombreBase());
                ps.setInt(4, b.getCantidadNucleos());
                ps.setDate(5, Date.valueOf(b.getFechaConstruccion()));
                ps.setInt(6, b.getCantidadArmamento());
                ps.setInt(7, b.getPrecioBase());
                ps.setString(8, b.getEstadoConstruccion());
                ps.setString(9, b.getProveedor().getRutEmpresa());

                if (ps.executeUpdate() != 1) {
                    cone.rollback();
                    return false;
                }
            }

            if (insertarTablaHija(cone, b)) {
                cone.commit();
                return true;
            } else {
                cone.rollback();
                return false;
            }
        } catch (SQLException ex) {
            if (cone != null) {
                cone.rollback();
            }
            throw ex;
        } finally {
            if (cone != null) {
                cone.setAutoCommit(true);
                Conexion.cerrarConexion(cone);
            }
        }
    }

    public boolean modificarBase(Base b) throws SQLException {
        String sqlBase = "UPDATE base SET tipo_base=?, nombre_base=?, cantidad_soldados=?, fecha_construccion=?, cantidad_armamento=?, precio_base=?, estado_construccion=?, rut_empresa=? WHERE codigo=?";
        Connection cone = null;

        try {
            cone = conexion.getCone();
            cone.setAutoCommit(false);

            try (PreparedStatement ps = cone.prepareStatement(sqlBase)) {
                ps.setString(1, b.getTipo());
                ps.setString(2, b.getNombreBase());
                ps.setInt(3, b.getCantidadNucleos());
                ps.setDate(4, Date.valueOf(b.getFechaConstruccion()));
                ps.setInt(5, b.getCantidadArmamento());
                ps.setInt(6, b.getPrecioBase());
                ps.setString(7, b.getEstadoConstruccion());
                ps.setString(8, b.getProveedor().getRutEmpresa());
                ps.setString(9, b.getCodigo());

                if (ps.executeUpdate() != 1) {
                    cone.rollback();
                    return false;
                }
            }
            if (!"Base construida".equals(b.getEstadoConstruccion())) {
                validarCapacidadPorTipo(cone, b.getTipo(), b.getCodigo());
            }
            if (actualizarTablaHija(cone, b)) {
                cone.commit();
                return true;
            } else {
                cone.rollback();
                return false;
            }
        } catch (SQLException ex) {
            if (cone != null) {
                cone.rollback();
            }
            throw ex;
        } finally {
            if (cone != null) {
                cone.setAutoCommit(true);
                Conexion.cerrarConexion(cone);
            }
        }
    }

    public boolean eliminarBase(String codigo) throws SQLException {
        String sql = "DELETE FROM base WHERE codigo = ?";
        try (Connection cone = conexion.getCone();
             PreparedStatement ps = cone.prepareStatement(sql)) {

            ps.setString(1, codigo);
            return ps.executeUpdate() == 1;
        }
    }

    public ArrayList<Base> obtenerBases() throws SQLException {
        ArrayList<Base> bases = new ArrayList<>();
        String sql = "SELECT * FROM base";

        try (Connection cone = conexion.getCone();
             PreparedStatement ps = cone.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Base b = construir(cone, rs);
                if (b != null) {
                    bases.add(b);
                }
            }
        }
        return bases;
    }

    public Base obtenerBase(String codigo) throws SQLException {
        String sql = "SELECT * FROM base WHERE codigo = ?";
        try (Connection cone = conexion.getCone();
             PreparedStatement ps = cone.prepareStatement(sql)) {

            ps.setString(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return construir(cone, rs);
                }
            }
        }
        return null;
    }

    private boolean insertarTablaHija(Connection cone, Base b) throws SQLException {
        if (b instanceof BaseCombate bc) {
            String sql = "INSERT INTO base_combate(codigo, cantidad_chalecos_antibalas, cantidad_cascos, cantidad_vision_nocturna) VALUES(?,?,?,?)";
            try (PreparedStatement ps = cone.prepareStatement(sql)) {
                ps.setString(1, bc.getCodigo());
                ps.setInt(2, bc.getCantidadAntiBalas());
                ps.setInt(3, bc.getCantidadCascos());
                ps.setInt(4, bc.getCantidadVisionNocturna());
                return ps.executeUpdate() == 1;
            }
        } else if (b instanceof BaseMedico bm) {
            String sql = "INSERT INTO base_medica(codigo, cantidad_paquetes_medicamentos, capacidad_atencion, cantidad_maquinas_oxigeno) VALUES(?,?,?,?)";
            try (PreparedStatement ps = cone.prepareStatement(sql)) {
                ps.setString(1, bm.getCodigo());
                ps.setInt(2, bm.getCantidadMedicamentos());
                ps.setInt(3, bm.getCapacidadAtencion());
                ps.setInt(4, bm.getCantidadMaquinasOxigeno());
                return ps.executeUpdate() == 1;
            }
        } else if (b instanceof BaseAdministrativo ba) {
            String sql = "INSERT INTO base_desarrollo(codigo, capacidad_comedor, material_construccion) VALUES(?,?,?)";
            try (PreparedStatement ps = cone.prepareStatement(sql)) {
                ps.setString(1, ba.getCodigo());
                ps.setInt(2, ba.getCapacidadComedor());
                ps.setString(3, ba.getMaterialesConstruccion());
                return ps.executeUpdate() == 1;
            }
        } else if (b instanceof BaseInteligencia bi) {
            String sql = "INSERT INTO base_inteligencia(codigo, cantidad_computadores, cantidad_espias, cantidad_radios, cantidad_antenas) VALUES(?,?,?,?,?)";
            try (PreparedStatement ps = cone.prepareStatement(sql)) {
                ps.setString(1, bi.getCodigo());
                ps.setInt(2, bi.getCantidadComputadores());
                ps.setInt(3, bi.getCantidadEspias());
                ps.setInt(4, bi.getCantidadRadios());
                ps.setInt(5, bi.getCantidadAntenas());
                return ps.executeUpdate() == 1;
            }
        }
        return false;
    }

    private boolean actualizarTablaHija(Connection cone, Base b) throws SQLException {
        if (b instanceof BaseCombate bc) {
            String sql = "UPDATE base_combate SET cantidad_chalecos_antibalas=?, cantidad_cascos=?, cantidad_vision_nocturna=? WHERE codigo=?";
            try (PreparedStatement ps = cone.prepareStatement(sql)) {
                ps.setInt(1, bc.getCantidadAntiBalas());
                ps.setInt(2, bc.getCantidadCascos());
                ps.setInt(3, bc.getCantidadVisionNocturna());
                ps.setString(4, bc.getCodigo());
                return ps.executeUpdate() == 1;
            }
        } else if (b instanceof BaseMedico bm) {
            String sql = "UPDATE base_medica SET cantidad_paquetes_medicamentos=?, capacidad_atencion=?, cantidad_maquinas_oxigeno=? WHERE codigo=?";
            try (PreparedStatement ps = cone.prepareStatement(sql)) {
                ps.setInt(1, bm.getCantidadMedicamentos());
                ps.setInt(2, bm.getCapacidadAtencion());
                ps.setInt(3, bm.getCantidadMaquinasOxigeno());
                ps.setString(4, bm.getCodigo());
                return ps.executeUpdate() == 1;
            }
        } else if (b instanceof BaseAdministrativo ba) {
            String sql = "UPDATE base_desarrollo SET capacidad_comedor=?, material_construccion=? WHERE codigo=?";
            try (PreparedStatement ps = cone.prepareStatement(sql)) {
                ps.setInt(1, ba.getCapacidadComedor());
                ps.setString(2, ba.getMaterialesConstruccion());
                ps.setString(3, ba.getCodigo());
                return ps.executeUpdate() == 1;
            }
        } else if (b instanceof BaseInteligencia bi) {
            String sql = "UPDATE base_inteligencia SET cantidad_computadores=?, cantidad_espias=?, cantidad_radios=?, cantidad_antenas=? WHERE codigo=?";
            try (PreparedStatement ps = cone.prepareStatement(sql)) {
                ps.setInt(1, bi.getCantidadComputadores());
                ps.setInt(2, bi.getCantidadEspias());
                ps.setInt(3, bi.getCantidadRadios());
                ps.setInt(4, bi.getCantidadAntenas());
                ps.setString(5, bi.getCodigo());
                return ps.executeUpdate() == 1;
            }
        }
        return false;
    }

    private Proveedor buscarProveedorInterno(Connection cone, String rutEmpresa) throws SQLException {
        String sql = "SELECT rut_empresa, nombre_proveedor, correo_proveedor, telefono, rubro FROM proveedores WHERE rut_empresa = ?";
        try (PreparedStatement ps = cone.prepareStatement(sql)) {
            ps.setString(1, rutEmpresa);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Proveedor(
                            rs.getString("rut_empresa"),
                            rs.getString("nombre_proveedor"),
                            rs.getString("correo_proveedor"),
                            rs.getString("telefono"),
                            rs.getString("rubro")
                    );
                }
            }
        }
        return null;
    }

    private Base construir(Connection cone, ResultSet rs) throws SQLException {
        String codigo = rs.getString("codigo");
        String tipo = rs.getString("tipo_base");
        String nombreBase = rs.getString("nombre_base");
        int cantidadSoldados = rs.getInt("cantidad_soldados");
        LocalDate fechaConstruccion = rs.getDate("fecha_construccion").toLocalDate();
        int cantidadArmamento = rs.getInt("cantidad_armamento");
        int precioBase = rs.getInt("precio_base");
        String estadoConstruccion = rs.getString("estado_construccion");
        String rutEmpresa = rs.getString("rut_empresa");

        Proveedor proveedor = buscarProveedorInterno(cone, rutEmpresa);

        if ("Combate".equalsIgnoreCase(tipo)) {
            String sql = "SELECT * FROM base_combate WHERE codigo = ?";
            try (PreparedStatement ps = cone.prepareStatement(sql)) {
                ps.setString(1, codigo);
                try (ResultSet rsHija = ps.executeQuery()) {
                    if (rsHija.next()) {
                        return new BaseCombate(codigo, precioBase, nombreBase, estadoConstruccion, cantidadSoldados, cantidadArmamento, fechaConstruccion, proveedor,
                                rsHija.getInt("cantidad_chalecos_antibalas"),
                                rsHija.getInt("cantidad_cascos"),
                                rsHija.getInt("cantidad_vision_nocturna"));
                    }
                }
            }
        } else if ("Médica".equalsIgnoreCase(tipo)) {
            String sql = "SELECT * FROM base_medica WHERE codigo = ?";
            try (PreparedStatement ps = cone.prepareStatement(sql)) {
                ps.setString(1, codigo);
                try (ResultSet rsHija = ps.executeQuery()) {
                    if (rsHija.next()) {
                        return new BaseMedico(codigo, precioBase, nombreBase, estadoConstruccion, cantidadSoldados, cantidadArmamento, fechaConstruccion, proveedor,
                                rsHija.getInt("cantidad_paquetes_medicamentos"),
                                rsHija.getInt("capacidad_atencion"),
                                rsHija.getInt("cantidad_maquinas_oxigeno"));
                    }
                }
            }
        } else if ("Administrativo".equalsIgnoreCase(tipo)) {
            String sql = "SELECT * FROM base_desarrollo WHERE codigo = ?";
            try (PreparedStatement ps = cone.prepareStatement(sql)) {
                ps.setString(1, codigo);
                try (ResultSet rsHija = ps.executeQuery()) {
                    if (rsHija.next()) {
                        return new BaseAdministrativo(codigo, precioBase, nombreBase, estadoConstruccion, cantidadSoldados, cantidadArmamento, fechaConstruccion, proveedor,
                                rsHija.getInt("capacidad_comedor"),
                                rsHija.getString("material_construccion"));
                    }
                }
            }
        } else if ("Inteligencia".equalsIgnoreCase(tipo)) {
            String sql = "SELECT * FROM base_inteligencia WHERE codigo = ?";
            try (PreparedStatement ps = cone.prepareStatement(sql)) {
                ps.setString(1, codigo);
                try (ResultSet rsHija = ps.executeQuery()) {
                    if (rsHija.next()) {
                        return new BaseInteligencia(codigo, precioBase, nombreBase, estadoConstruccion, cantidadSoldados, cantidadArmamento, fechaConstruccion, proveedor,
                                rsHija.getInt("cantidad_computadores"),
                                rsHija.getInt("cantidad_espias"),
                                rsHija.getInt("cantidad_radios"),
                                rsHija.getInt("cantidad_antenas"));
                    }
                }
            }
        }
        return null;
    }
}
