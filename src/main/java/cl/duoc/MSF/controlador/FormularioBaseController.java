package cl.duoc.MSF.controlador;

import cl.duoc.MSF.model.*;
import cl.duoc.MSF.repository.BaseRepository;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class FormularioBaseController {
    @FXML private Label labelTituloFormulario;
    @FXML private Label labelMensajeForm;
    @FXML private TextField textFieldCodigo;
    @FXML private TextField textFieldNombreBase;
    @FXML private TextField textFieldCantidadSoldados;
    @FXML private TextField textFieldFechaConstruccion;
    @FXML private TextField textFieldCantidadArmamento;
    @FXML private TextField textFieldPrecioBase;
    @FXML private ComboBox<String> comboBoxEstadoConstruccion;
    @FXML private ComboBox<Proveedor> comboBoxProveedor;
    @FXML private ComboBox<String> comboBoxTipo;

    @FXML private VBox vboxNuevoProveedor;
    @FXML private TextField textFieldRutProveedor;
    @FXML private TextField textFieldNombreProveedor;
    @FXML private TextField textFieldCorreoProveedor;
    @FXML private TextField textFieldTelefonoProveedor;
    @FXML private TextField textFieldRubroProveedor;

    @FXML private VBox vboxCombate;
    @FXML private TextField textFieldAntiBalas;
    @FXML private TextField textFieldCascos;
    @FXML private TextField textFieldVisionNocturna;

    @FXML private VBox vboxMedico;
    @FXML private TextField textFieldMedicamentos;
    @FXML private TextField textFieldCapacidadAtencion;
    @FXML private TextField textFieldMaquinasOxigeno;

    @FXML private VBox vboxAdministrativo;
    @FXML private TextField textFieldCapacidadComedor;
    @FXML private TextField textFieldMaterialesConstruccion;

    @FXML private VBox vboxInteligencia;
    @FXML private TextField textFieldComputadores;
    @FXML private TextField textFieldEspias;
    @FXML private TextField textFieldRadios;
    @FXML private TextField textFieldAntenas;

    private BaseRepository repository;
    private Base baseAEditar;
    private boolean guardadoExitoso = false;

    @FXML
    public void initialize() {
        comboBoxTipo.getItems().addAll("Combate", "Médica", "Administrativo", "Inteligencia");
        comboBoxEstadoConstruccion.getItems().addAll("Planos listos", "En construcción", "Base construida");
        deshabilitarSubpaneles();

        comboBoxTipo.setOnAction(event -> {
            deshabilitarSubpaneles();
            limpiarCamposEspecificos();
            String tipo = comboBoxTipo.getValue();
            if ("Combate".equals(tipo)) vboxCombate.setDisable(false);
            else if ("Médica".equals(tipo)) vboxMedico.setDisable(false);
            else if ("Administrativo".equals(tipo)) vboxAdministrativo.setDisable(false);
            else if ("Inteligencia".equals(tipo)) vboxInteligencia.setDisable(false);
        });
    }

    public void inicializarDatos(BaseRepository repository, Base baseAEditar) {
        this.repository = repository;
        this.baseAEditar = baseAEditar;
        cargarProveedores();

        if (baseAEditar != null) {
            labelTituloFormulario.setText("Editar Base: " + baseAEditar.getCodigo());
            textFieldCodigo.setText(baseAEditar.getCodigo());
            textFieldCodigo.setDisable(true);
            comboBoxTipo.setDisable(true);

            textFieldNombreBase.setText(baseAEditar.getNombreBase());
            textFieldCantidadSoldados.setText(String.valueOf(baseAEditar.getCantidadNucleos()));
            textFieldFechaConstruccion.setText(String.valueOf(baseAEditar.getFechaConstruccion()));
            textFieldCantidadArmamento.setText(String.valueOf(baseAEditar.getCantidadArmamento()));
            textFieldPrecioBase.setText(String.valueOf(baseAEditar.getPrecioBase()));
            comboBoxEstadoConstruccion.setValue(baseAEditar.getEstadoConstruccion());
            comboBoxProveedor.setValue(baseAEditar.getProveedor());

            if (baseAEditar instanceof BaseCombate bc) {
                comboBoxTipo.setValue("Combate");
                vboxCombate.setDisable(false);
                textFieldAntiBalas.setText(String.valueOf(bc.getCantidadAntiBalas()));
                textFieldCascos.setText(String.valueOf(bc.getCantidadCascos()));
                textFieldVisionNocturna.setText(String.valueOf(bc.getCantidadVisionNocturna()));
            } else if (baseAEditar instanceof BaseMedico bm) {
                comboBoxTipo.setValue("Médica");
                vboxMedico.setDisable(false);
                textFieldMedicamentos.setText(String.valueOf(bm.getCantidadMedicamentos()));
                textFieldCapacidadAtencion.setText(String.valueOf(bm.getCapacidadAtencion()));
                textFieldMaquinasOxigeno.setText(String.valueOf(bm.getCantidadMaquinasOxigeno()));
            } else if (baseAEditar instanceof BaseAdministrativo ba) {
                comboBoxTipo.setValue("Administrativo");
                vboxAdministrativo.setDisable(false);
                textFieldCapacidadComedor.setText(String.valueOf(ba.getCapacidadComedor()));
                textFieldMaterialesConstruccion.setText(ba.getMaterialesConstruccion());
            } else if (baseAEditar instanceof BaseInteligencia bi) {
                comboBoxTipo.setValue("Inteligencia");
                vboxInteligencia.setDisable(false);
                textFieldComputadores.setText(String.valueOf(bi.getCantidadComputadores()));
                textFieldEspias.setText(String.valueOf(bi.getCantidadEspias()));
                textFieldRadios.setText(String.valueOf(bi.getCantidadRadios()));
                textFieldAntenas.setText(String.valueOf(bi.getCantidadAntenas()));
            }
        } else {
            comboBoxEstadoConstruccion.setValue("Planos listos");
        }
    }

    private void cargarProveedores() {
        try {
            comboBoxProveedor.getItems().setAll(repository.obtenerProveedores());
        } catch (SQLException ex) {
            labelMensajeForm.setText("Error al cargar proveedores: " + ex.getMessage());
        }
    }

    @FXML
    protected void togglePanelProveedor() {
        boolean visible = !vboxNuevoProveedor.isVisible();
        vboxNuevoProveedor.setVisible(visible);
        vboxNuevoProveedor.setManaged(visible);
    }

    @FXML
    protected void guardarNuevoProveedor() {
        try {
            String rut = textFieldRutProveedor.getText().trim().toUpperCase();
            String nombre = textFieldNombreProveedor.getText().trim();
            String correo = textFieldCorreoProveedor.getText().trim();
            String telefono = textFieldTelefonoProveedor.getText().trim();
            String rubro = textFieldRubroProveedor.getText().trim();

            if (rut.isBlank() || nombre.isBlank() || correo.isBlank() || telefono.isBlank() || rubro.isBlank()) {
                labelMensajeForm.setText("Complete todos los datos del nuevo proveedor.");
                return;
            }
            if (!rut.matches("^\\d{7,8}[0-9K]$")) {
                labelMensajeForm.setText("RUT inválido: ingrese 8 o 9 caracteres sin puntos ni guion (ej. 76123451K).");
                return;
            }
            if (!correo.matches("^.+@.+\\..+$")) {
                labelMensajeForm.setText("Correo electrónico del proveedor no válido.");
                return;
            }
            if (!telefono.matches("^\\d{9}$")) {
                labelMensajeForm.setText("El teléfono debe tener exactamente 9 dígitos numéricos.");
                return;
            }

            Proveedor nuevo = new Proveedor(rut, nombre, correo, telefono, rubro);
            if (repository.agregarProveedor(nuevo)) {
                cargarProveedores();
                comboBoxProveedor.setValue(nuevo);
                togglePanelProveedor();
                labelMensajeForm.setText("");
            }
        } catch (SQLException ex) {
            labelMensajeForm.setText("Error al guardar proveedor (verifique que el RUT no esté duplicado): " + ex.getMessage());
        }
    }

    @FXML
    protected void guardarBase() {
        try {
            if (textFieldCodigo.getText().isBlank() || textFieldNombreBase.getText().isBlank() ||
                    textFieldCantidadSoldados.getText().isBlank() || textFieldFechaConstruccion.getText().isBlank() ||
                    textFieldCantidadArmamento.getText().isBlank() || textFieldPrecioBase.getText().isBlank() ||
                    comboBoxEstadoConstruccion.getValue() == null || comboBoxProveedor.getValue() == null ||
                    comboBoxTipo.getValue() == null) {
                labelMensajeForm.setText("Complete todos los campos obligatorios.");
                return;
            }

            String codigo = textFieldCodigo.getText().trim().toUpperCase();
            if (!codigo.matches("^[A-Z]{3}-\\d{3}$")) {
                labelMensajeForm.setText("Formato de código inválido. Use 3 letras, guion y 3 números (Ej. CMB-150).");
                return;
            }

            String nombreBase = textFieldNombreBase.getText().trim();
            int cantidadSoldados = Integer.parseInt(textFieldCantidadSoldados.getText().trim());
            LocalDate fechaConstruccion = LocalDate.parse(textFieldFechaConstruccion.getText().trim());
            int cantidadArmamento = Integer.parseInt(textFieldCantidadArmamento.getText().trim());
            int precioBase = Integer.parseInt(textFieldPrecioBase.getText().trim());
            String estadoConstruccion = comboBoxEstadoConstruccion.getValue();
            Proveedor proveedor = comboBoxProveedor.getValue();
            String tipo = comboBoxTipo.getValue();

            if (cantidadSoldados <= 0 || precioBase <= 0 || cantidadArmamento < 0) {
                labelMensajeForm.setText("Soldados y precio base deben ser mayores a 0; armamento no puede ser negativo.");
                return;
            }

            Base base = construirObjetoBase(codigo, precioBase, nombreBase, estadoConstruccion, cantidadSoldados, cantidadArmamento, fechaConstruccion, proveedor, tipo);
            if (base == null) return;

            boolean ok = (baseAEditar == null)
                    ? repository.agregarBase(base)
                    : repository.modificarBase(base);

            if (ok) {
                guardadoExitoso = true;
                cerrarVentana();
            } else {
                labelMensajeForm.setText("No se pudo guardar la base en la base de datos.");
            }
        } catch (NumberFormatException ex) {
            labelMensajeForm.setText("Ingrese solo números enteros válidos en los campos numéricos.");
        } catch (DateTimeParseException ex) {
            labelMensajeForm.setText("Formato de fecha inválido. Use AAAA-MM-DD (Ej. 2026-12-11).");
        } catch (IllegalArgumentException ex) {
            labelMensajeForm.setText(ex.getMessage());
        } catch (SQLException ex) {
            labelMensajeForm.setText("Error de base de datos (verifique que el código no exista): " + ex.getMessage());
        }
    }

    private Base construirObjetoBase(String codigo, int precioBase, String nombreBase, String estado, int soldados, int armamento, LocalDate fecha, Proveedor proveedor, String tipo) {
        switch (tipo) {
            case "Combate" -> {
                if (textFieldAntiBalas.getText().isBlank() || textFieldCascos.getText().isBlank() || textFieldVisionNocturna.getText().isBlank()) {
                    labelMensajeForm.setText("Complete todos los campos de Base de Combate.");
                    return null;
                }
                int chalecos = Integer.parseInt(textFieldAntiBalas.getText().trim());
                int cascos = Integer.parseInt(textFieldCascos.getText().trim());
                int vision = Integer.parseInt(textFieldVisionNocturna.getText().trim());
                if (chalecos < 0 || cascos < 0 || vision < 0) {
                    labelMensajeForm.setText("Los equipos de combate no pueden ser negativos.");
                    return null;
                }
                return new BaseCombate(codigo, precioBase, nombreBase, estado, soldados, armamento, fecha, proveedor, chalecos, cascos, vision);
            }
            case "Médica" -> {
                if (textFieldMedicamentos.getText().isBlank() || textFieldCapacidadAtencion.getText().isBlank() || textFieldMaquinasOxigeno.getText().isBlank()) {
                    labelMensajeForm.setText("Complete todos los campos de Base Médica.");
                    return null;
                }
                int meds = Integer.parseInt(textFieldMedicamentos.getText().trim());
                int capacidad = Integer.parseInt(textFieldCapacidadAtencion.getText().trim());
                int oxigeno = Integer.parseInt(textFieldMaquinasOxigeno.getText().trim());
                if (meds < 0 || capacidad <= 0 || oxigeno < 0) {
                    labelMensajeForm.setText("La capacidad de atención debe ser mayor a 0 y los insumos no negativos.");
                    return null;
                }
                return new BaseMedico(codigo, precioBase, nombreBase, estado, soldados, armamento, fecha, proveedor, meds, capacidad, oxigeno);
            }
            case "Administrativo" -> {
                if (textFieldCapacidadComedor.getText().isBlank() || textFieldMaterialesConstruccion.getText().isBlank()) {
                    labelMensajeForm.setText("Complete todos los campos de Base Administrativa.");
                    return null;
                }
                int comedor = Integer.parseInt(textFieldCapacidadComedor.getText().trim());
                String materiales = textFieldMaterialesConstruccion.getText().trim();
                if (comedor <= 0) {
                    labelMensajeForm.setText("La capacidad del comedor debe ser mayor a 0.");
                    return null;
                }
                return new BaseAdministrativo(codigo, precioBase, nombreBase, estado, soldados, armamento, fecha, proveedor, comedor, materiales);
            }
            case "Inteligencia" -> {
                if (textFieldComputadores.getText().isBlank() || textFieldEspias.getText().isBlank() || textFieldRadios.getText().isBlank() || textFieldAntenas.getText().isBlank()) {
                    labelMensajeForm.setText("Complete todos los campos de Base de Inteligencia.");
                    return null;
                }
                int pc = Integer.parseInt(textFieldComputadores.getText().trim());
                int espias = Integer.parseInt(textFieldEspias.getText().trim());
                int radios = Integer.parseInt(textFieldRadios.getText().trim());
                int antenas = Integer.parseInt(textFieldAntenas.getText().trim());
                if (pc < 0 || espias < 0 || radios < 0 || antenas < 0) {
                    labelMensajeForm.setText("Los valores de inteligencia no pueden ser negativos.");
                    return null;
                }
                return new BaseInteligencia(codigo, precioBase, nombreBase, estado, soldados, armamento, fecha, proveedor, pc, espias, radios, antenas);
            }
            default -> {
                labelMensajeForm.setText("Tipo de base no válido.");
                return null;
            }
        }
    }

    private void deshabilitarSubpaneles() {
        vboxCombate.setDisable(true);
        vboxMedico.setDisable(true);
        vboxAdministrativo.setDisable(true);
        vboxInteligencia.setDisable(true);
    }

    private void limpiarCamposEspecificos() {
        textFieldAntiBalas.clear();
        textFieldCascos.clear();
        textFieldVisionNocturna.clear();
        textFieldMedicamentos.clear();
        textFieldCapacidadAtencion.clear();
        textFieldMaquinasOxigeno.clear();
        textFieldCapacidadComedor.clear();
        textFieldMaterialesConstruccion.clear();
        textFieldComputadores.clear();
        textFieldEspias.clear();
        textFieldRadios.clear();
        textFieldAntenas.clear();
    }

    @FXML
    protected void cancelar() {
        cerrarVentana();
    }

    private void cerrarVentana() {
        Stage stage = (Stage) textFieldCodigo.getScene().getWindow();
        stage.close();
    }

    public boolean isGuardadoExitoso() {
        return guardadoExitoso;
    }
}