package cl.duoc.evaluacion_final_transversal_dsy1102.evaluacion_final_transversal_dsy1102.repository;

import cl.duoc.evaluacion_final_transversal_dsy1102.evaluacion_final_transversal_dsy1102.model.*;
import cl.duoc.evaluacion_final_transversal_dsy1102.evaluacion_final_transversal_dsy1102.utils.Conexion;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

public class BaseRepository {
    private Connection coneLocal;

    public BaseRepository() {
    }


    public ArrayList<Proveedor> obtenerProveedores() throws SQLException {
        ArrayList<Proveedor> proveedores = new ArrayList<>();
        try {
            coneLocal = new Conexion().getCone();
            String sql = "SELECT rut_empresa, nombre_proveedor, correo_proveedor, telefono, rubro FROM proveedores";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Proveedor p = new Proveedor(
                        rs.getString("rut_empresa"),
                        rs.getString("nombre_proveedor"),
                        rs.getString("correo_proveedor"),
                        rs.getString("telefono"),
                        rs.getString("rubro")
                );
                proveedores.add(p);
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            if (coneLocal != null) {
                coneLocal.close();
            }
        }
        return proveedores;
    }

    private Proveedor buscarProveedorInterno(String rutEmpresa) throws SQLException {
        Proveedor p = null;
        String sql = "SELECT rut_empresa, nombre_proveedor, correo_proveedor, telefono, rubro FROM proveedores WHERE rut_empresa = ?";
        PreparedStatement ps = coneLocal.prepareStatement(sql);
        ps.setString(1, rutEmpresa);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            p = new Proveedor(
                    rs.getString("rut_empresa"),
                    rs.getString("nombre_proveedor"),
                    rs.getString("correo_proveedor"),
                    rs.getString("telefono"),
                    rs.getString("rubro")
            );
        }
        return p;
    }

    public boolean agregarBase(Base b) throws SQLException {
        boolean resp = false;
        try {
            coneLocal = new Conexion().getCone();
            String tipoBase = obtenerNombreTipo(b);
            String sqlBase = "INSERT INTO base(codigo, tipo_base, nombre_base, cantidad_soldados, fecha_construccion, cantidad_armamento, precio_base, estado_construccion, rut_empresa) VALUES(?,?,?,?,?,?,?,?,?)";
            PreparedStatement ps = coneLocal.prepareStatement(sqlBase);
            ps.setString(1, b.getCodigo());
            ps.setString(2, tipoBase);
            ps.setString(3, b.getNombreBase());
            ps.setInt(4, b.getCantidadNucleos());
            ps.setDate(5, Date.valueOf(b.getFechaConstruccion()));
            ps.setInt(6, b.getCantidadArmamento());
            ps.setInt(7, b.getPrecioBase());
            ps.setString(8, b.getEstadoConstruccion());
            ps.setString(9, b.getProveedor().getRutEmpresa());

            int i = ps.executeUpdate();
            if (i == 1) {
                int j = 0;
                if (b instanceof BaseCombate bc) {
                    String sqlHija = "INSERT INTO base_combate(codigo, cantidad_chalecos_antibalas, cantidad_cascos, cantidad_vision_nocturna) VALUES(?,?,?,?)";
                    PreparedStatement psHija = coneLocal.prepareStatement(sqlHija);
                    psHija.setString(1, bc.getCodigo());
                    psHija.setInt(2, bc.getCantidadAntiBalas());
                    psHija.setInt(3, bc.getCantidadCascos());
                    psHija.setInt(4, bc.getCantidadVisionNocturna());
                    j = psHija.executeUpdate();
                } else if (b instanceof BaseMedico bm) {
                    String sqlHija = "INSERT INTO base_medica(codigo, cantidad_paquetes_medicamentos, capacidad_atencion, cantidad_maquinas_oxigeno) VALUES(?,?,?,?)";
                    PreparedStatement psHija = coneLocal.prepareStatement(sqlHija);
                    psHija.setString(1, bm.getCodigo());
                    psHija.setInt(2, bm.getCantidadMedicamentos());
                    psHija.setInt(3, bm.getCapacidadAtencion());
                    psHija.setInt(4, bm.getCantidadMaquinasOxigeno());
                    j = psHija.executeUpdate();
                } else if (b instanceof BaseAdministrativo ba) {
                    String sqlHija = "INSERT INTO base_desarrollo(codigo, capacidad_comedor, material_construccion) VALUES(?,?,?)";
                    PreparedStatement psHija = coneLocal.prepareStatement(sqlHija);
                    psHija.setString(1, ba.getCodigo());
                    psHija.setInt(2, ba.getCapacidadComedor());
                    psHija.setString(3, ba.getMaterialesConstruccion());
                    j = psHija.executeUpdate();
                } else if (b instanceof BaseInteligencia bi) {
                    String sqlHija = "INSERT INTO base_inteligencia(codigo, cantidad_computadores, cantidad_espias, cantidad_radios, cantidad_antenas) VALUES(?,?,?,?,?)";
                    PreparedStatement psHija = coneLocal.prepareStatement(sqlHija);
                    psHija.setString(1, bi.getCodigo());
                    psHija.setInt(2, bi.getCantidadComputadores());
                    psHija.setInt(3, bi.getCantidadEspias());
                    psHija.setInt(4, bi.getCantidadRadios());
                    psHija.setInt(5, bi.getCantidadAntenas());
                    j = psHija.executeUpdate();
                }

                if (j == 1) {
                    resp = true;
                }
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            if (coneLocal != null) {
                coneLocal.close();
            }
        }
        return resp;
    }

    public boolean modificarBase(Base b) throws SQLException {
        boolean resp = false;
        try {
            coneLocal = new Conexion().getCone();
            String tipoBase = obtenerNombreTipo(b);


            String sqlBase = "UPDATE base SET tipo_base=?, nombre_base=?, cantidad_soldados=?, fecha_construccion=?, cantidad_armamento=?, precio_base=?, estado_construccion=?, rut_empresa=? WHERE codigo=?";
            PreparedStatement ps = coneLocal.prepareStatement(sqlBase);
            ps.setString(1, tipoBase);
            ps.setString(2, b.getNombreBase());
            ps.setInt(3, b.getCantidadNucleos());
            ps.setDate(4, Date.valueOf(b.getFechaConstruccion()));
            ps.setInt(5, b.getCantidadArmamento());
            ps.setInt(6, b.getPrecioBase());
            ps.setString(7, b.getEstadoConstruccion());
            ps.setString(8, b.getProveedor().getRutEmpresa());
            ps.setString(9, b.getCodigo());

            int i = ps.executeUpdate();
            if (i == 1) {
                int j = 0;
                if (b instanceof BaseCombate bc) {
                    String sqlHija = "UPDATE base_combate SET cantidad_chalecos_antibalas=?, cantidad_cascos=?, cantidad_vision_nocturna=? WHERE codigo=?";
                    PreparedStatement psHija = coneLocal.prepareStatement(sqlHija);
                    psHija.setInt(1, bc.getCantidadAntiBalas());
                    psHija.setInt(2, bc.getCantidadCascos());
                    psHija.setInt(3, bc.getCantidadVisionNocturna());
                    psHija.setString(4, bc.getCodigo());
                    j = psHija.executeUpdate();
                } else if (b instanceof BaseMedico bm) {
                    String sqlHija = "UPDATE base_medica SET cantidad_paquetes_medicamentos=?, capacidad_atencion=?, cantidad_maquinas_oxigeno=? WHERE codigo=?";
                    PreparedStatement psHija = coneLocal.prepareStatement(sqlHija);
                    psHija.setInt(1, bm.getCantidadMedicamentos());
                    psHija.setInt(2, bm.getCapacidadAtencion());
                    psHija.setInt(3, bm.getCantidadMaquinasOxigeno());
                    psHija.setString(4, bm.getCodigo());
                    j = psHija.executeUpdate();
                } else if (b instanceof BaseAdministrativo ba) {
                    String sqlHija = "UPDATE base_desarrollo SET capacidad_comedor=?, material_construccion=? WHERE codigo=?";
                    PreparedStatement psHija = coneLocal.prepareStatement(sqlHija);
                    psHija.setInt(1, ba.getCapacidadComedor());
                    psHija.setString(2, ba.getMaterialesConstruccion());
                    psHija.setString(3, ba.getCodigo());
                    j = psHija.executeUpdate();
                } else if (b instanceof BaseInteligencia bi) {
                    String sqlHija = "UPDATE base_inteligencia SET cantidad_computadores=?, cantidad_espias=?, cantidad_radios=?, cantidad_antenas=? WHERE codigo=?";
                    PreparedStatement psHija = coneLocal.prepareStatement(sqlHija);
                    psHija.setInt(1, bi.getCantidadComputadores());
                    psHija.setInt(2, bi.getCantidadEspias());
                    psHija.setInt(3, bi.getCantidadRadios());
                    psHija.setInt(4, bi.getCantidadAntenas());
                    psHija.setString(5, bi.getCodigo());
                    j = psHija.executeUpdate();
                }

                if (j == 1) {
                    resp = true;
                }
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            if (coneLocal != null) {
                coneLocal.close();
            }
        }
        return resp;
    }

    public boolean eliminarBase(String codigo) throws SQLException {
        boolean resp = false;
        try {
            coneLocal = new Conexion().getCone();
            String sql = "DELETE FROM base WHERE codigo=?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, codigo);
            int i = ps.executeUpdate();
            if (i == 1) {
                resp = true;
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            if (coneLocal != null) {
                coneLocal.close();
            }
        }
        return resp;
    }

    public ArrayList<Base> obtenerBases() throws SQLException {
        ArrayList<Base> bases = new ArrayList<>();
        try {
            coneLocal = new Conexion().getCone();
            String sql = "SELECT * FROM base";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Base b = construir(rs);
                if (b != null) {
                    bases.add(b);
                }
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            if (coneLocal != null) {
                coneLocal.close();
            }
        }
        return bases;
    }

    public Base obtenerBase(String codigo) throws SQLException {
        Base b = null;
        try {
            coneLocal = new Conexion().getCone();
            String sql = "SELECT * FROM base WHERE codigo=?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, codigo);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                b = construir(rs);
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            if (coneLocal != null) {
                coneLocal.close();
            }
        }
        return b;
    }
    
    private Base construir(ResultSet rs) throws SQLException {
        String codigo = rs.getString("codigo");
        String tipo = rs.getString("tipo_base");
        String nombreBase = rs.getString("nombre_base");
        int cantidadSoldados = rs.getInt("cantidad_soldados");
        LocalDate fechaConstruccion = rs.getDate("fecha_construccion").toLocalDate();
        int cantidadArmamento = rs.getInt("cantidad_armamento");
        int precioBase = rs.getInt("precio_base");
        String estadoConstruccion = rs.getString("estado_construccion");
        String rutEmpresa = rs.getString("rut_empresa");

        Proveedor proveedor = buscarProveedorInterno(rutEmpresa);

        if ("Combate".equalsIgnoreCase(tipo)) {
            String sql = "SELECT * FROM base_combate WHERE codigo=?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, codigo);
            ResultSet rsHija = ps.executeQuery();
            if (rsHija.next()) {
                int antiBalas = rsHija.getInt("cantidad_chalecos_antibalas");
                int cascos = rsHija.getInt("cantidad_cascos");
                int visionNocturna = rsHija.getInt("cantidad_vision_nocturna");
                return new BaseCombate(codigo, precioBase, nombreBase, estadoConstruccion, cantidadSoldados, cantidadArmamento, fechaConstruccion, proveedor, antiBalas, cascos, visionNocturna);
            }
        } else if ("Médica".equalsIgnoreCase(tipo)) {
            String sql = "SELECT * FROM base_medica WHERE codigo=?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, codigo);
            ResultSet rsHija = ps.executeQuery();
            if (rsHija.next()) {
                int medicamentos = rsHija.getInt("cantidad_paquetes_medicamentos");
                int capacidadAtencion = rsHija.getInt("capacidad_atencion");
                int maquinasOxigeno = rsHija.getInt("cantidad_maquinas_oxigeno");
                return new BaseMedico(codigo, precioBase, nombreBase, estadoConstruccion, cantidadSoldados, cantidadArmamento, fechaConstruccion, proveedor, medicamentos, capacidadAtencion, maquinasOxigeno);
            }
        } else if ("Administrativo".equalsIgnoreCase(tipo)) {
            String sql = "SELECT * FROM base_desarrollo WHERE codigo=?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, codigo);
            ResultSet rsHija = ps.executeQuery();
            if (rsHija.next()) {
                int capacidadComedor = rsHija.getInt("capacidad_comedor");
                String materiales = rsHija.getString("material_construccion");
                return new BaseAdministrativo(codigo, precioBase, nombreBase, estadoConstruccion, cantidadSoldados, cantidadArmamento, fechaConstruccion, proveedor, capacidadComedor, materiales);
            }
        } else if ("Inteligencia".equalsIgnoreCase(tipo)) {
            String sql = "SELECT * FROM base_inteligencia WHERE codigo=?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, codigo);
            ResultSet rsHija = ps.executeQuery();
            if (rsHija.next()) {
                int computadores = rsHija.getInt("cantidad_computadores");
                int espias = rsHija.getInt("cantidad_espias");
                int radios = rsHija.getInt("cantidad_radios");
                int antenas = rsHija.getInt("cantidad_antenas");
                return new BaseInteligencia(codigo, precioBase, nombreBase, estadoConstruccion, cantidadSoldados, cantidadArmamento, fechaConstruccion, proveedor, computadores, espias, radios, antenas);
            }
        }
        return null;
    }

    private String obtenerNombreTipo(Base b) {
        if (b instanceof BaseCombate) return "Combate";
        if (b instanceof BaseMedico) return "Médica";
        if (b instanceof BaseAdministrativo) return "Administrativo";
        if (b instanceof BaseInteligencia) return "Inteligencia";
        return "";
    }

}
